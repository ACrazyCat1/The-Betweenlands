package thebetweenlands.common.entity.mobs;

import java.util.ArrayDeque;
import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.MoveTowardsRestrictionGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.pathfinder.FlyNodeEvaluator;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.PathFinder;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.herblore.elixir.ElixirEffectRegistry;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.SoundRegistry;
import thebetweenlands.common.world.gen.biome.decorator.DecoratorPositionProvider;
import thebetweenlands.common.world.storage.location.LocationGuarded;

public class EntityStalker extends EntityClimberBase {
    private boolean canCallAllies = true;
    private int screechingTicks;
    private int scurryingCooldown;
    private boolean stalking = true;
    private boolean restrictToPitstone, fleeingFromView, canStalkerBeSeen;
    private int inViewTimer, checkSeenTimer = 20;

    public EntityStalker(EntityType<? extends EntityStalker> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.ATTACK_DAMAGE, 10)
                .add(Attributes.FOLLOW_RANGE, 40)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1);
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason, SpawnGroupData group) {
        restrictToPitstone = getY() < DecoratorPositionProvider.PITSTONE_HEIGHT + 3
                && level.getLevel().dimension().location().equals(BlockRegistry.id("betweenlands"));
        return super.finalizeSpawn(level, difficulty, reason, group);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        return new FlyingPathNavigation(this, level) {
            @Override
            protected PathFinder createPathFinder(int limit) {
                nodeEvaluator = new FlyNodeEvaluator() {
                    @Override
                    protected Node findAcceptedNode(int x, int y, int z) {
                        var pos = new BlockPos(x, y, z);
                        if (!isPathNodeAllowed(pos)) return null;
                        var node = super.findAcceptedNode(x, y, z);
                        if (node != null) node.costMalus = mob.getPathfindingMalus(node.type) + getPathingMalus(pos);
                        return node;
                    }
                };
                return new PathFinder(nodeEvaluator, limit);
            }

            @Override protected boolean canMoveDirectly(Vec3 start, Vec3 end) { return false; }
        };
    }

    private boolean isPathNodeAllowed(BlockPos pos) {
        if (restrictToPitstone && getY() <= DecoratorPositionProvider.PITSTONE_HEIGHT + 3
                && pos.getY() >= DecoratorPositionProvider.PITSTONE_HEIGHT + 2) return false;
        var target = getTarget();
        if (stalking && target != null && target.distanceToSqr(Vec3.atCenterOf(pos)) <= 16
                && (!fleeingFromView || target.distanceToSqr(Vec3.atCenterOf(pos)) <= distanceToSqr(target))) return false;
        for (var side : Direction.values()) {
            var support = pos.relative(side);
            if (level().getBlockState(support).isFaceSturdy(level(), support, side.getOpposite())) return true;
        }
        return false;
    }

    private float getPathingMalus(BlockPos pos) {
        if (!stalking) return 0;
        int height = 1;
        while (height < 6 && level().isEmptyBlock(pos.below(height))) height++;
        float penalty = (6 - height) * 0.1F;
        var target = getTarget();
        if (target != null) {
            var look = target.getLookAngle();
            var delta = Vec3.atCenterOf(pos).subtract(target.getEyePosition());
            double angle = Math.toDegrees(Math.acos(Math.clamp(look.dot(delta.add(look).normalize()), -1, 1)));
            penalty += Math.max(0, 65 - angle) / 65 * 2 + Math.max(0, 90 - angle) / 25;
            penalty += 8 - Math.clamp(delta.length(), 4, 8);
        }
        return penalty;
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new AIDropAttack());
        goalSelector.addGoal(2, new AIScurry());
        goalSelector.addGoal(3, new AIScreech());
        goalSelector.addGoal(4, new AIBreakLightSources());
        goalSelector.addGoal(5, new MeleeAttackGoal(this, 1.1, false));
        goalSelector.addGoal(6, new MoveTowardsRestrictionGoal(this, 1));
        goalSelector.addGoal(7, new RandomStrollGoal(this, 0.75));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, 1, false, false, null));
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        var target = getTarget();
        boolean wasFleeing = fleeingFromView;
        fleeingFromView = false;
        if (target == null) stalking = true;
        if (stalking && target != null) {
            Vec3 look = target.getLookAngle();
            Vec3 direction = position().subtract(target.getEyePosition().subtract(look)).normalize();
            if (look.dot(direction) > Math.cos(Math.toRadians(65))) {
                if (checkSeenTimer++ >= 20) {
                    checkSeenTimer = 0;
                    canStalkerBeSeen = target.hasLineOfSight(this);
                }
                fleeingFromView = canStalkerBeSeen;
                if (fleeingFromView && getNavigation().isDone() && tickCount % 10 == 0) {
                    Vec3 right = look.cross(new Vec3(0, 1, 0));
                    Vec3 up = right.cross(look);
                    double angle = random.nextFloat() * Math.PI * 2;
                    Vec3 escape = position().add(right.scale(Math.cos(angle) * 8)).add(up.scale(Math.sin(angle) * 8)).subtract(look.scale(4));
                    getNavigation().moveTo(escape.x, escape.y, escape.z, 1);
                }
            } else checkSeenTimer = 20;
        }
        if (wasFleeing && !fleeingFromView) getNavigation().stop();
        if (fleeingFromView && target != null && hasLineOfSight(target)) {
            if (++inViewTimer > 200) {
                stalking = false;
                if (distanceTo(target) < 16) useParalysisAttack(target);
            }
        } else inViewTimer = Math.max(0, inViewTimer - 3);

        var path = getNavigation().getPath();
        if (!dropping && path != null && !path.isDone() && !isInWater()) {
            Vec3 next = path.getNextEntityPos(this);
            var motion = next.subtract(position());
            if (attachedSide == Direction.UP && Math.abs(motion.y) < 0.5) motion = motion.multiply(1, 0, 1);
            if (attachedSide != Direction.DOWN || motion.y > 0.5 && isPathNodeAllowed(blockPosition().above())) {
                double speed = getAttributeValue(Attributes.MOVEMENT_SPEED) + (fleeingFromView ? 0.25 : 0);
                setDeltaMovement(motion.normalize().scale(Math.min(motion.length(), speed)));
                fallDistance = 0;
            }
        }
        if (scurryingCooldown > 0) scurryingCooldown--;
        setAnimationValue("ScreechTicks", screechingTicks);
    }

    @Override
    public boolean hurt(DamageSource source, float damage) {
        if (!super.hurt(source, damage)) return false;
        if (source.getEntity() == getTarget() && getTarget() != null) stalking = false;
        if (damage >= 5) screechingTicks = 0;
        return true;
    }

    @Override public boolean causeFallDamage(float distance, float multiplier, DamageSource source) { return false; }

    public void useParalysisAttack(LivingEntity target) {
        target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, 3));
        target.addEffect(new MobEffectInstance(BuiltInRegistries.MOB_EFFECT.getHolderOrThrow(ElixirEffectRegistry.ROOT_BOUND),
                80, 10, false, false, false));
        playSound(SoundRegistry.STALKER_SCREAM, 0.6F, 1);
    }

    private class AIDropAttack extends Goal {
        private int dropTimer, waitingTimer, lastCheck;
        private boolean attacked;

        AIDropAttack() { setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK)); }
        @Override public boolean canUse() {
            var target = getTarget();
            int elapsed = Math.clamp(tickCount - lastCheck, 1, 3);
            lastCheck = tickCount;
            if (target != null && hasLineOfSight(target) && target.getY() <= getY() - 3
                    && target.position().subtract(position()).horizontalDistanceSqr() <= 25) {
                dropTimer += elapsed;
                return dropTimer > 40;
            }
            dropTimer = Math.max(0, dropTimer - elapsed);
            return false;
        }
        @Override public boolean requiresUpdateEveryTick() { return true; }
        @Override public boolean canContinueToUse() { return getTarget() != null && waitingTimer < 80; }
        @Override public void tick() {
            getNavigation().stop();
            getMoveControl().setWantedPosition(getX(), getY(), getZ(), 1);
            dropping = true;
            stalking = false;
            setNoGravity(false);
            var target = getTarget();
            if (target != null) {
                getLookControl().setLookAt(target, 30, 30);
                if (waitingTimer > 30 && onGround() && !attacked) {
                    attacked = true;
                    useParalysisAttack(target);
                }
            }
            waitingTimer++;
        }
        @Override public void stop() {
            dropTimer = waitingTimer = 0;
            dropping = attacked = false;
        }
    }

    private class AIScurry extends Goal {
        private final ArrayDeque<BlockPos> pathMemory = new ArrayDeque<>();
        private Vec3 scurryingStart;
        private double lastDistance;

        AIScurry() { setFlags(EnumSet.of(Flag.MOVE)); }
        @Override public boolean canUse() {
            var path = getNavigation().getPath();
            if (path != null && !path.isDone()) {
                BlockPos point = path.getNextNodePos();
                if (!point.equals(pathMemory.peekLast())) {
                    if (pathMemory.size() >= 32) pathMemory.removeFirst();
                    pathMemory.addLast(point);
                }
            }
            var target = getTarget();
            return !stalking && scurryingCooldown == 0 && target != null
                    && target.getLookAngle().dot(getEyePosition().subtract(target.getEyePosition()).normalize()) > Math.cos(Math.toRadians(5));
        }
        @Override public void start() {
            scurryingStart = getTarget().position();
            scurryingCooldown = 40;
            var farthest = pathMemory.stream().max(java.util.Comparator.comparingDouble(p -> p.distToCenterSqr(scurryingStart))).orElse(null);
            var path = farthest == null ? null : getNavigation().createPath(farthest, 0);
            for (int i = 0; i < 3 && (path == null || path.getNodeCount() < 6
                    || path.getEndNode().asBlockPos().distToCenterSqr(scurryingStart) < 36); i++) {
                var away = position().subtract(scurryingStart).subtract(getLookAngle().scale(0.25)).normalize();
                var right = away.cross(new Vec3(0, 1, 0));
                var up = right.cross(away);
                var destination = position().add(away.scale(32)).add(right.scale((random.nextFloat() - 0.5) * 16))
                        .add(up.scale((random.nextFloat() - 0.5) * 16));
                path = getNavigation().createPath(BlockPos.containing(destination), 0);
            }
            if (path != null) getNavigation().moveTo(path, 1.75);
            playSound(SoundRegistry.STALKER_LIVING, 1, 1);
        }
        @Override public boolean canContinueToUse() {
            double distance = scurryingStart.distanceTo(position());
            if (distance < lastDistance - 1) return false;
            lastDistance = Math.max(lastDistance, distance);
            return !getNavigation().isDone();
        }
        @Override public void stop() {
            lastDistance = 0;
            pathMemory.clear();
            getNavigation().stop();
        }
    }

    private class AIScreech extends Goal {
        private int cooldown = 80 + random.nextInt(81);
        private int allies;
        AIScreech() { setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK)); }
        @Override public boolean canUse() {
            return --cooldown <= 0 && canCallAllies && !stalking && getHealth() <= getMaxHealth() / 2
                    && getTarget() != null && distanceToSqr(getTarget()) > 64;
        }
        @Override public void start() {
            allies = 1 + random.nextInt(3);
            screechingTicks = 1;
            getNavigation().stop();
        }
        @Override public boolean canContinueToUse() {
            return getTarget() != null && allies > 0 && screechingTicks > 0 && screechingTicks < 160;
        }
        @Override public boolean requiresUpdateEveryTick() { return true; }
        @Override public void tick() {
            if (++screechingTicks < 80) return;
            var pos = blockPosition().offset(random.nextInt(17) - 8, random.nextInt(7) - 3, random.nextInt(17) - 8);
            if (!level().hasChunkAt(pos) || !level().isEmptyBlock(pos) || level().isEmptyBlock(pos.below())) return;
            var ally = (EntityStalker) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("stalker")).create(level());
            ally.moveTo(pos, getYRot(), 0);
            if (!level().noCollision(ally)) return;
            ally.canCallAllies = false;
            ally.stalking = false;
            ally.setTarget(getTarget());
            if (level().addFreshEntity(ally)) allies--;
        }
        @Override public void stop() { screechingTicks = 0; cooldown = 80 + random.nextInt(81); }
    }

    private class AIBreakLightSources extends Goal {
        private BlockPos light;
        AIBreakLightSources() { setFlags(EnumSet.of(Flag.MOVE)); }
        private int failures;
        private int lastLightCheck;

        private boolean isTargetLightSource(BlockPos pos) {
            var target = getTarget();
            Vec3 center = Vec3.atCenterOf(pos);
            if (target != null) {
                Vec3 look = target.getLookAngle();
                if (target.distanceToSqr(center) < 64 || look.dot(center.subtract(target.getEyePosition().subtract(look)).normalize()) > 0)
                    return false;
            }
            var state = level().getBlockState(pos);
            String id = BuiltInRegistries.BLOCK.getKey(state.getBlock()).getPath();
            if (id.equals("octine_ore") || id.equals("life_crystal_stalactite") || id.equals("mob_spawner")) return false;
            float hardness = state.getDestroySpeed(level(), pos);
            return state.getLightEmission() > 0 && hardness >= 0 && hardness <= 2.5
                    && !LocationGuarded.isLocationGuarded(level(), pos);
        }

        private BlockPos findLightSource(BlockPos pos, int limit) {
            for (int i = 0; i < limit; i++) {
                if (level().getBlockState(pos).getLightEmission() > 0) return pos;
                int brightness = level().getBrightness(LightLayer.BLOCK, pos);
                BlockPos next = pos;
                for (Direction side : Direction.values()) {
                    BlockPos neighbor = pos.relative(side);
                    int value = level().getBrightness(LightLayer.BLOCK, neighbor);
                    if (value > brightness) {
                        next = neighbor;
                        brightness = value;
                    }
                }
                if (next.equals(pos)) break;
                pos = next;
            }
            return null;
        }

        @Override public boolean canUse() {
            if (!stalking || tickCount / 10 == lastLightCheck || !level().getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING)) return false;
            lastLightCheck = tickCount / 10;
            Vec3 ray = new Vec3(random.nextFloat() - 0.5, random.nextFloat() - 0.5, random.nextFloat() - 0.5).normalize();
            for (int step = 0; step <= 64; step++) {
                var pos = BlockPos.containing(getEyePosition().add(ray.scale(step * 0.5)));
                if (!level().hasChunkAt(pos)) break;
                if (level().getBrightness(LightLayer.BLOCK, pos) > 0) {
                    var source = findLightSource(pos, 32);
                    if (source == null || !isTargetLightSource(source) || getNavigation().createPath(source, 1) == null) return false;
                    light = source.immutable();
                    return true;
                }
                if (level().getBlockState(pos).isSolidRender(level(), pos)) break;
            }
            return false;
        }
        @Override public boolean canContinueToUse() {
            return stalking && light != null && failures <= 5 && isTargetLightSource(light)
                    && level().getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING);
        }
        @Override public void tick() {
            if (distanceToSqr(Vec3.atCenterOf(light)) < 4) {
                level().destroyBlock(light, true, EntityStalker.this);
                light = null;
            } else if (getNavigation().isDone()) {
                failures++;
                getNavigation().moveTo(light.getX() + 0.5, light.getY() + 0.5, light.getZ() + 0.5, 1);
            }
        }
        @Override public void stop() {
            failures = 0;
            light = null;
            getNavigation().stop();
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("restrictToPitstone", restrictToPitstone);
        tag.putBoolean("canCallAllies", canCallAllies);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        restrictToPitstone = tag.getBoolean("restrictToPitstone");
        if (tag.contains("canCallAllies")) canCallAllies = tag.getBoolean("canCallAllies");
    }
}

package thebetweenlands.common.entity.mobs;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LightLayer;
import thebetweenlands.common.herblore.elixir.ElixirEffectRegistry;
import thebetweenlands.common.registries.SoundRegistry;
import thebetweenlands.common.world.storage.location.LocationGuarded;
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
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.registries.BlockRegistry;

public class EntityStalker extends EntityClimberBase {
    private boolean canCallAllies = true;
    private int screechingTicks;
    private int scurryingCooldown;
    private boolean stalking;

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
        stalking = !dropping && target != null && distanceToSqr(target) > 16 && getLastHurtByMob() == null && getHealth() > getMaxHealth() / 2;
        if (scurryingCooldown > 0) scurryingCooldown--;
        setAnimationValue("ScreechTicks", screechingTicks);
    }

    @Override
    public boolean hurt(DamageSource source, float damage) {
        if (!super.hurt(source, damage)) return false;
        if (damage >= 5) screechingTicks = 0;
        return true;
    }

    public void useParalysisAttack(LivingEntity target) {
        target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, 3));
        target.addEffect(new MobEffectInstance(BuiltInRegistries.MOB_EFFECT.getHolderOrThrow(ElixirEffectRegistry.ROOT_BOUND),
                80, 10, false, false, false));
        playSound(SoundRegistry.STALKER_SCREAM, 0.6F, 1);
    }

    private class AIDropAttack extends Goal {
        private int dropTimer, waitingTimer;
        private boolean attacked;

        AIDropAttack() { setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK)); }
        @Override public boolean canUse() {
            var target = getTarget();
            if (target != null && hasLineOfSight(target) && target.getY() <= getY() - 3
                    && target.position().subtract(position()).horizontalDistanceSqr() <= 25) return dropTimer++ >= 40;
            dropTimer = Math.max(0, dropTimer - 1);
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
        private int waitingTimer;
        AIScurry() { setFlags(EnumSet.of(Flag.MOVE)); }
        @Override public boolean canUse() {
            var target = getTarget();
            return stalking && scurryingCooldown == 0 && target != null && target.hasLineOfSight(EntityStalker.this)
                    && target.getLookAngle().dot(position().subtract(target.position()).normalize()) > Math.cos(Math.toRadians(5));
        }
        @Override public void start() {
            waitingTimer = 0;
            Vec3 away = position().subtract(getTarget().position()).normalize().scale(8);
            getNavigation().moveTo(getX() + away.x, getY(), getZ() + away.z, 1.75);
        }
        @Override public boolean canContinueToUse() { return getTarget() != null && waitingTimer++ < 80 && !getNavigation().isDone(); }
        @Override public void stop() { scurryingCooldown = 40; }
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
            ally.setTarget(getTarget());
            if (level().addFreshEntity(ally)) allies--;
        }
        @Override public void stop() { screechingTicks = 0; cooldown = 80 + random.nextInt(81); }
    }

    private class AIBreakLightSources extends Goal {
        private BlockPos light;
        AIBreakLightSources() { setFlags(EnumSet.of(Flag.MOVE)); }
        private int failures;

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
            if (!stalking || tickCount % 10 != 0 || !level().getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING)) return false;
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
            return light != null && failures <= 5 && isTargetLightSource(light)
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
        tag.putBoolean("canCallAllies", canCallAllies);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("canCallAllies")) canCallAllies = tag.getBoolean("canCallAllies");
    }
}

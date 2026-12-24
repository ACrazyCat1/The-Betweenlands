package thebetweenlands.common.entity.mobs;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.EntityShockwaveBlock;
import thebetweenlands.common.entity.EntityVisuals;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.SoundRegistry;
import thebetweenlands.common.world.storage.location.LocationGuarded;

public class EntityBarrishee extends EntityModelMob {
    private int actionCooldown;
    private int screamTimer;
    private boolean slamming, screamingBeam;
    private float standingAngle;

    public EntityBarrishee(EntityType<? extends EntityBarrishee> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.24)
                .add(Attributes.ATTACK_DAMAGE, 7)
                .add(Attributes.FOLLOW_RANGE, 24)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.75);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new FloatGoal(this));
        goalSelector.addGoal(2, new AIBlockBreakAttack());
        goalSelector.addGoal(3, new AISonicAttack());
        goalSelector.addGoal(4, new AISlamAttack());
        goalSelector.addGoal(5, new MeleeAttackGoal(this, 1, true));
        goalSelector.addGoal(6, new RandomStrollGoal(this, 0.8, 50));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(this, Player.class, 0, true, true, null).setUnseenMemoryTicks(1200));
        targetSelector.addGoal(3, new HurtByTargetGoal(this).setAlertOthers());
    }

    @Override
    public void tick() {
        super.tick();
        if (!isAlive()) return;
        if (level().isClientSide) {
            if (animation().getBoolean("ScreamingBeam")) EntityVisuals.tick("sonic_scream", this);
            return;
        }
        if (actionCooldown > 0) actionCooldown--;
        boolean ambush = animation().getBoolean("Ambush");
        if (slamming) {
            standingAngle = Math.max(0, standingAngle - 0.2F);
        } else {
            if (standingAngle <= 0.1F) standingAngle += ambush ? 0.01F : 0.2F;
            if (standingAngle > 0.1F && standingAngle <= 1) standingAngle += ambush ? 0.1F : 0.2F;
            if (standingAngle > 1) {
                standingAngle = 1;
                setIsAmbushSpawn(false);
            }
        }
        setAnimationValue("Standing", standingAngle);
        setAnimationFlag("Screaming", screamTimer > 0 && !slamming);
        setAnimationFlag("Slamming", slamming);
        setAnimationFlag("ScreamingBeam", screamingBeam);
        setAnimationValue("ScreamTicks", screamTimer);
    }

    public void setIsAmbushSpawn(boolean value) {
        setAnimationFlag("Ambush", value);
        if (value) standingAngle = 0;
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    private boolean isLookingAtAttackTarget(LivingEntity target) {
        Vec3 diff = target.getEyePosition().subtract(getEyePosition());
        return getLookAngle().dot(diff.normalize()) > 1 - 0.025 / diff.length() && hasLineOfSight(target);
    }

    private void slam(Vec3 center) {
        BlockPos origin = BlockPos.containing(center).below();
        var state = level().getBlockState(origin);
        float hardness = state.getDestroySpeed(level(), origin);
        if (!state.isSolidRender(level(), origin) || state.hasBlockEntity() || hardness < 0 || hardness > 5) return;
        var block = (EntityShockwaveBlock) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("shockwave_block")).create(level());
        if (block == null) return;
        block.setOrigin(origin, 10, origin.getX() + 0.5, origin.getZ() + 0.5, this);
        level().addFreshEntity(block);
    }

    private class AIBlockBreakAttack extends Goal {
        private int cooldown;
        private final int min, max;

        AIBlockBreakAttack() { this(60, 100); }
        AIBlockBreakAttack(int min, int max) {
            this.min = min;
            this.max = max;
            cooldown = min + random.nextInt(max - min);
            setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        protected boolean inRange(LivingEntity victim) {
            return true;
        }

        @Override public boolean canUse() {
            return getTarget() != null && actionCooldown == 0 && inRange(getTarget()) && cooldown-- < 0;
        }

        @Override public void start() {
            screamTimer = 0;
            getNavigation().stop();
        }

        @Override public boolean requiresUpdateEveryTick() { return true; }
        @Override public boolean canContinueToUse() { return getTarget() != null && screamTimer < 50; }

        @Override public void tick() {
            if (getTarget() == null) return;
            lookAt(getTarget(), 100, 100);
            if (++screamTimer == 1 && !slamming) playSound(SoundRegistry.BARRISHEE_SCREAM, 0.75F, 0.5F);
            if (!slamming && screamTimer < 25) return;
            if (slamming || screamingBeam) {
                int tick = slamming ? screamTimer : screamTimer - 24;
                if (tick % 2 != 0) return;
                int step = tick / 2;
                Vec3 direction = getTarget().position().subtract(position()).multiply(1, 0, 1).normalize();
                if (slamming) {
                    if (step == 1) playSound(SoundRegistry.WALL_SLAM, 1, 1);
                    slam(position().add(direction.scale(step + 2.5)));
                } else {
                    BlockPos pos = BlockPos.containing(getEyePosition().add(direction.scale(step + 2)));
                    for (var victim : level().getEntitiesOfClass(LivingEntity.class, new AABB(pos).inflate(0, 0.25, 0))) {
                        if (victim != EntityBarrishee.this && doHurtTarget(victim)) victim.knockback(0.75, -direction.x, -direction.z);
                    }
                }
                if (step >= (int) distanceTo(getTarget()) || step >= (slamming ? 9 : 12)) screamTimer = 50;
            } else if (level().getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING)) {
                var bounds = getBoundingBox().inflate(0.0275 * screamTimer, 0, 0.0275 * screamTimer).expandTowards(0, 1, 0);
                breakBlocksForAOEScream(bounds);
            }
        }

        @Override public void stop() {
            screamTimer = 0;
            slamming = screamingBeam = false;
            actionCooldown = 60;
            cooldown = min + random.nextInt(max - min);
        }
    }

    private class AISonicAttack extends AIBlockBreakAttack {
        AISonicAttack() { super(32, 50); }
        @Override protected boolean inRange(LivingEntity victim) {
            return distanceToSqr(victim) >= 9 && distanceToSqr(victim) <= 144 && onGround() && isLookingAtAttackTarget(victim);
        }
        @Override public void start() { super.start(); screamingBeam = true; }
    }

    private class AISlamAttack extends AIBlockBreakAttack {
        AISlamAttack() { super(22, 40); }
        @Override protected boolean inRange(LivingEntity victim) {
            return distanceToSqr(victim) >= 9 && distanceToSqr(victim) <= 81 && onGround();
        }
        @Override public void start() { super.start(); slamming = true; }
        @Override public boolean canContinueToUse() {
            return super.canContinueToUse() && isLookingAtAttackTarget(getTarget());
        }
    }

    private void breakBlocksForAOEScream(AABB bounds) {
        for (BlockPos pos : BlockPos.betweenClosed(BlockPos.containing(bounds.minX, bounds.minY, bounds.minZ),
                BlockPos.containing(bounds.maxX, bounds.maxY, bounds.maxZ))) {
            var state = level().getBlockState(pos);
            if (state.isAir()) continue;
            var id = BuiltInRegistries.BLOCK.getKey(state.getBlock());
            if (id.equals(BlockRegistry.id("mud_brick_alcove"))) {
                for (var property : state.getProperties()) {
                    if (property instanceof BooleanProperty urn && urn.getName().equals("urn") && state.getValue(urn)) {
                        spawnAshSpriteMinion(pos.relative(state.getValue(BlockStateProperties.HORIZONTAL_FACING)));
                        level().levelEvent(2001, pos, net.minecraft.world.level.block.Block.getId(state));
                        level().setBlock(pos, state.setValue(urn, false), 2);
                    }
                }
            }
            if (state.getDestroySpeed(level(), pos) < 0) continue;
            if (id.equals(BlockRegistry.id("loot_urn"))) spawnAshSpriteMinion(pos);
            else if (LocationGuarded.isLocationGuarded(level(), pos)) continue;
            level().destroyBlock(pos, true, this);
        }
    }

    private void spawnAshSpriteMinion(BlockPos pos) {
        var sprite = BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("ash_sprite")).create(level());
        if (sprite instanceof EntityAshSprite ash) {
            ash.setPos(Vec3.atBottomCenterOf(pos));
            ash.setBoundOrigin(pos);
            level().addFreshEntity(ash);
        }
    }
}

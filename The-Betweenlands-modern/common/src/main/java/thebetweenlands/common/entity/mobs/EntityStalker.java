package thebetweenlands.common.entity.mobs;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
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
        stalking = target != null && distanceToSqr(target) > 16 && getLastHurtByMob() == null && getHealth() > getMaxHealth() / 2;
        if (scurryingCooldown > 0) scurryingCooldown--;
        setAnimationValue("ScreechTicks", screechingTicks);
    }

    @Override
    public boolean hurt(DamageSource source, float damage) {
        if (!super.hurt(source, damage)) return false;
        if (damage >= 5) screechingTicks = 0;
        return true;
    }

    private class AIDropAttack extends Goal {
        AIDropAttack() { setFlags(EnumSet.of(Flag.MOVE)); }
        @Override public boolean canUse() {
            var target = getTarget();
            return target != null && attachedSide == Direction.UP && target.getY() < getY()
                    && target.position().subtract(position()).horizontalDistanceSqr() < 4;
        }
        @Override public void start() {
            setNoGravity(false);
            setDeltaMovement(0, -0.8, 0);
            move(MoverType.SELF, getDeltaMovement());
        }
        @Override public boolean canContinueToUse() { return !onGround() && getTarget() != null; }
        @Override public void tick() {
            if (getTarget() != null && getBoundingBox().inflate(0.3).intersects(getTarget().getBoundingBox())) doHurtTarget(getTarget());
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
        @Override public boolean canUse() {
            if (!level().getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING) || tickCount % 20 != 0) return false;
            for (var pos : BlockPos.withinManhattan(blockPosition(), 4, 3, 4)) {
                var state = level().getBlockState(pos);
                float hardness = state.getDestroySpeed(level(), pos);
                if (state.getLightEmission() > 0 && hardness >= 0 && hardness <= 2.5 && !state.hasBlockEntity()) {
                    light = pos.immutable();
                    return true;
                }
            }
            return false;
        }
        @Override public void start() {
            if (distanceToSqr(Vec3.atCenterOf(light)) < 4) level().destroyBlock(light, true, EntityStalker.this);
            else getNavigation().moveTo(light.getX(), light.getY(), light.getZ(), 1);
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

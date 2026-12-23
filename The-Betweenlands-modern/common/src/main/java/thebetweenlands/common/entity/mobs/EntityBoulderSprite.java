package thebetweenlands.common.entity.mobs;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;

public class EntityBoulderSprite extends EntityModelMob {
    private int rollingDuration, rollingTicks, acceleration, deceleration;
    private float roll;
    private double rollingSpeed;
    private Vec3 rollDir = Vec3.ZERO;
    private BlockPos hideout;
    private boolean hidden;

    public EntityBoulderSprite(EntityType<? extends EntityBoulderSprite> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.ATTACK_DAMAGE, 4)
                .add(Attributes.FOLLOW_RANGE, 28);
    }

    @Override
    protected void registerGoals() {
        targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(this, Player.class, false));
        targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers());
        goalSelector.addGoal(0, new AIRollTowardsTargetFromHideout());
        goalSelector.addGoal(1, new AIMoveToHideout());
        goalSelector.addGoal(2, new AIHide());
        goalSelector.addGoal(3, new AIFindRandomHideoutFlee());
        goalSelector.addGoal(4, new AIRollTowardsTarget());
        goalSelector.addGoal(5, new MeleeAttackGoal(this, 1, true));
        goalSelector.addGoal(6, new RandomStrollGoal(this, 0.9));
        goalSelector.addGoal(7, new AIFindRandomHideout());
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (hidden && (hideout == null || level().isEmptyBlock(hideout))) hidden = false;
        if (hidden) getNavigation().stop();
        setAnimationFlag("Hidden", hidden);
        if (rollingTicks > 0) {
            int elapsed = rollingDuration - rollingTicks;
            double progress = Math.min(1, Math.min(elapsed / (double) acceleration, rollingTicks / (double) deceleration));
            double speed = (0.5 + (rollingSpeed - 0.5) * progress) * getAttributeValue(Attributes.MOVEMENT_SPEED);
            setDeltaMovement(rollDir.scale(speed).add(0, getDeltaMovement().y, 0));
            setAnimationValue("Roll", roll += (float) speed);
            setAnimationValue("RollWeight", (float) progress);
            setAnimationValue("AirWeight", onGround() ? 0 : 1);
            for (var other : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(0.1))) {
                if (other == this || !canAttack(other) || other.invulnerableTime > 0) continue;
                if (doHurtTarget(other)) other.push(rollDir.x, 0.3, rollDir.z);
            }
            if (horizontalCollision) rollingTicks = Math.min(rollingTicks, deceleration);
            if (--rollingTicks == 0) setAnimationValue("RollWeight", 0);
        }
    }

    public void startRolling(int duration, int accelerate, int decelerate, Vec3 direction, double speed) {
        hidden = false;
        hideout = null;
        rollingDuration = rollingTicks = duration;
        acceleration = accelerate;
        deceleration = decelerate;
        rollDir = direction.multiply(1, 0, 1).normalize();
        rollingSpeed = speed + 1.5;
        getNavigation().stop();
    }

    private class AIRollTowardsTarget extends Goal {
        private int cooldown = 18;
        AIRollTowardsTarget() { setFlags(EnumSet.of(Flag.MOVE)); }
        @Override public boolean canUse() {
            return !hidden && getTarget() != null && onGround() && --cooldown <= 0 && hasLineOfSight(getTarget());
        }
        @Override public void start() {
            startRolling(160, 35, 15, getTarget().position().subtract(position()), 1.8);
        }
        @Override public boolean canContinueToUse() { return rollingTicks > 0; }
        @Override public void stop() { cooldown = 20 + random.nextInt(26); }
    }

    private class AIRollTowardsTargetFromHideout extends AIRollTowardsTarget {
        @Override public boolean canUse() { return hidden && getTarget() != null && random.nextInt(8) == 0; }
        @Override public void start() {
            startRolling(80, 10, 10, getTarget().position().subtract(position()), 1.2);
        }
    }

    private class AIFindRandomHideout extends Goal {
        @Override public boolean canUse() {
            return hideout == null && getTarget() == null && onGround() && random.nextInt(10) == 0;
        }
        @Override public void start() {
            for (int i = 0; i < 8; i++) {
                var pos = blockPosition().offset(random.nextInt(16) - 8, random.nextInt(5) - 3, random.nextInt(16) - 8);
                if (level().getBlockState(pos).is(BlockTags.MINEABLE_WITH_PICKAXE) && level().isEmptyBlock(pos.above())) {
                    hideout = pos;
                    break;
                }
            }
        }
    }

    private class AIFindRandomHideoutFlee extends AIFindRandomHideout {
        @Override public boolean canUse() {
            return hideout == null && getLastHurtByMob() != null && random.nextInt(8) == 0 && rollingTicks == 0;
        }
    }

    private class AIMoveToHideout extends Goal {
        AIMoveToHideout() { setFlags(EnumSet.of(Flag.MOVE)); }
        @Override public boolean canUse() {
            return !hidden && hideout != null && distanceToSqr(Vec3.atBottomCenterOf(hideout.above())) > 0.64;
        }
        @Override public void start() {
            if (!getNavigation().moveTo(hideout.getX() + 0.5, hideout.getY() + 1, hideout.getZ() + 0.5, 1.5)) hideout = null;
        }
        @Override public boolean canContinueToUse() { return canUse() && !getNavigation().isDone(); }
    }

    private class AIHide extends Goal {
        AIHide() { setFlags(EnumSet.of(Flag.MOVE)); }
        @Override public boolean canUse() {
            return hideout != null && distanceToSqr(Vec3.atBottomCenterOf(hideout.above())) <= 0.64;
        }
        @Override public void start() { hidden = true; }
        @Override public boolean canContinueToUse() { return hidden; }
    }
}

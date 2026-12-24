package thebetweenlands.common.entity.mobs;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;

public class EntityAshSprite extends EntityModelMob {
    private BlockPos boundOrigin;

    public BlockPos getBoundOrigin() {
        return boundOrigin;
    }

    public void setBoundOrigin(BlockPos pos) {
        boundOrigin = pos == null ? null : pos.immutable();
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (boundOrigin != null) {
            tag.putInt("BoundX", boundOrigin.getX());
            tag.putInt("BoundY", boundOrigin.getY());
            tag.putInt("BoundZ", boundOrigin.getZ());
        }
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        boundOrigin = tag.contains("BoundX") ? new BlockPos(tag.getInt("BoundX"), tag.getInt("BoundY"), tag.getInt("BoundZ")) : null;
    }

    private int noClipTimeout;

    public EntityAshSprite(EntityType<? extends EntityAshSprite> type, Level level) {
        super(type, level);
        setNoGravity(true);
        moveControl = new AIMoveControl();
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.ATTACK_DAMAGE, 4);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(4, new AIChargeAttack());
        goalSelector.addGoal(8, new AIMoveRandom());
        goalSelector.addGoal(9, new LookAtPlayerGoal(this, Player.class, 3, 1));
        goalSelector.addGoal(10, new LookAtPlayerGoal(this, Mob.class, 8));
        targetSelector.addGoal(1, new HurtByTargetGoal(this, EntityAshSprite.class).setAlertOthers());
        targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Player.class, false));
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (noClipTimeout > 0) noClipTimeout--;
        noPhysics = noClipTimeout == 0;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypes.IN_WALL)) return false;
        if (!super.hurt(source, amount)) return false;
        noClipTimeout = 60;
        noPhysics = false;
        return true;
    }

    private class AIMoveControl extends MoveControl {
        AIMoveControl() {
            super(EntityAshSprite.this);
        }

        @Override
        public void tick() {
            if (!hasWanted()) return;
            Vec3 delta = new Vec3(wantedX, wantedY, wantedZ).subtract(position());
            if (delta.length() < getBoundingBox().getSize()) {
                operation = Operation.WAIT;
                setDeltaMovement(getDeltaMovement().scale(0.5));
            } else {
                setDeltaMovement(getDeltaMovement().add(delta.normalize().scale(0.05 * speedModifier)));
                setYRot((float) Math.toDegrees(Math.atan2(delta.z, delta.x)) - 90);
                yBodyRot = getYRot();
            }
        }
    }

    private class AIChargeAttack extends Goal {
        AIChargeAttack() {
            setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override public boolean canUse() {
            return getTarget() != null && !moveControl.hasWanted() && random.nextInt(7) == 0 && distanceToSqr(getTarget()) > 4;
        }

        @Override public void start() {
            var pos = getTarget().getEyePosition();
            moveControl.setWantedPosition(pos.x, pos.y, pos.z, 1);
            setAnimationFlag("Charging", true);
        }

        @Override public boolean canContinueToUse() {
            return getTarget() != null && moveControl.hasWanted() && animation().getBoolean("Charging");
        }

        @Override public void tick() {
            var target = getTarget();
            if (target == null) return;
            if (getBoundingBox().intersects(target.getBoundingBox())) {
                doHurtTarget(target);
                stop();
            } else if (distanceToSqr(target) < 9) start();
        }

        @Override public void stop() { setAnimationFlag("Charging", false); }
    }

    private class AIMoveRandom extends Goal {
        @Override public boolean canUse() {
            return !moveControl.hasWanted() && random.nextInt(7) == 0;
        }

        @Override public void start() {
            for (int i = 0; i < 3; i++) {
                BlockPos pos = (boundOrigin == null ? blockPosition() : boundOrigin).offset(random.nextInt(15) - 7, random.nextInt(11) - 5, random.nextInt(15) - 7);
                if (level().isEmptyBlock(pos)) {
                    moveControl.setWantedPosition(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 0.25);
                    break;
                }
            }
        }
    }
}

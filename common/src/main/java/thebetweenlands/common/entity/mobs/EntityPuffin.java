package thebetweenlands.common.entity.mobs;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityModelMob;

public class EntityPuffin extends EntityModelMob {
    private int fishingTime, flightTime;

    public EntityPuffin(EntityType<? extends EntityPuffin> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.ATTACK_DAMAGE, 1)
                .add(Attributes.FOLLOW_RANGE, 20);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new PickUpFish());
        goalSelector.addGoal(1, new PuffinLandRandomly());
        goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, 1, 0.1F));
        goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, EntityAnadia.class, true).setUnseenMemoryTicks(160));
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (isVehicle() && --fishingTime <= 0) {
            if (getFirstPassenger() instanceof EntityAnadia fish) fish.hurt(damageSources().mobAttack(this), fish.getMaxHealth());
            ejectPassengers();
        }
        if (onGround() && random.nextInt(200) == 0) {
            setNoGravity(true);
            setDeltaMovement(getDeltaMovement().add(0, 0.5, 0));
        }
        if (isNoGravity()) {
            flightTime++;
            if (getTarget() != null) setDeltaMovement(getTarget().position().subtract(position()).normalize().scale(0.5));
            else if (flightTime % 10 == 0) setDeltaMovement(getLookAngle().scale(0.5));
        }
    }

    private class PickUpFish extends MeleeAttackGoal {
        PickUpFish() {
            super(EntityPuffin.this, 1, true);
        }

        @Override
        public void tick() {
            super.tick();
            if (getTarget() instanceof EntityAnadia fish && distanceToSqr(fish) < 2 && !isVehicle()) {
                fish.startRiding(EntityPuffin.this, true);
                setTarget(null);
                fishingTime = 100;
            }
        }
    }

    private class PuffinLandRandomly extends Goal {
        @Override
        public boolean canUse() {
            return flightTime > 80 && random.nextInt(10) == 0;
        }

        @Override
        public void start() {
            setNoGravity(false);
            flightTime = 0;
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("fishingTime", fishingTime);
        tag.putInt("flightTime", flightTime);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("fishingTime")) fishingTime = tag.getInt("fishingTime");
        if (tag.contains("flightTime")) flightTime = tag.getInt("flightTime");
    }
}

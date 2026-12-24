package thebetweenlands.common.entity.mobs;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.entity.ai.goal.MoveTowardsRestrictionGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;

public class EntityJellyfish extends EntityModelMob {
    public EntityJellyfish(EntityType<? extends EntityJellyfish> type, Level level) {
        super(type, level);
        navigation = new WaterBoundPathNavigation(this, level);
        moveControl = new SmoothSwimmingMoveControl(this, 85, 10, 0.1F, 0.5F, false);
        setPathfindingMalus(PathType.WATER, 0);

        if (!level.isClientSide) {
            entityData.set(VARIANT, random.nextInt(5));
            setAnimationValue("Size", 0.5F + random.nextFloat() * 0.75F);
            setAnimationValue("Length", 0.5F + random.nextFloat() * 0.5F);
        }
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.FOLLOW_RANGE, 12);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new MoveTowardsRestrictionGoal(this, 0.4));
        goalSelector.addGoal(2, new RandomSwimmingGoal(this, 0.5, 20));
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (isInWater()) setAirSupply(300);
        else if (onGround() && level().getGameTime() % 20 == 0) hurt(damageSources().drown(), 0.5F);
        if (level().getDifficulty() != Difficulty.PEACEFUL) {
            for (LivingEntity victim : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(0.25))) {
                if (victim.tickCount % 10 == 0 && !BuiltInRegistries.ENTITY_TYPE
                        .getKey(victim.getType()).getNamespace().equals("thebetweenlands")) {
                    victim.hurt(damageSources().mobAttack(this), (float) getAttributeValue(Attributes.ATTACK_DAMAGE));
                }
            }
        }
    }

    @Override
    public boolean isPushedByFluid() {
        return false;
    }

    @Override
    public void travel(Vec3 input) {
        if (isEffectiveAi() && isInWater()) {
            moveRelative(0.1F, input);
            move(MoverType.SELF, getDeltaMovement());
            setDeltaMovement(getDeltaMovement().scale(0.75).add(0, getTarget() == null ? -0.003 : 0, 0));
        } else {
            super.travel(input);
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        return !(source.getEntity() instanceof EntityJellyfish) && super.hurt(source, amount);
    }

    @Override
    public EntityDimensions getDefaultDimensions(Pose pose) {
        float size = animation().getFloat("Size");
        return size > 0 ? EntityDimensions.scalable(size * 0.5F, size) : super.getDefaultDimensions(pose);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (ANIMATION.equals(key)) refreshDimensions();
    }
}

package thebetweenlands.common.entity.mobs;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;

public abstract class EntityFlyingCreature extends EntityModelMob {
    protected EntityFlyingCreature(EntityType<? extends EntityFlyingCreature> type, Level level) {
        super(type, level);
        navigation = new FlyingPathNavigation(this, level);
    }

    @Override
    public boolean onClimbable() {
        return false;
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source) {
        return false;
    }

    @Override
    public void travel(Vec3 input) {
        if (!isControlledByLocalInstance() && !isEffectiveAi()) return;
        float friction = isInWater() ? 0.8F : isInLava() ? 0.5F : onGround()
                ? level().getBlockState(getBlockPosBelowThatAffectsMyMovement()).getBlock().getFriction() * 0.91F : 0.91F;
        float factor = onGround() && !isInWater() && !isInLava()
                ? 0.016277136F / (friction * friction * friction) : 0.02F;
        moveRelative(factor, input);
        move(MoverType.SELF, getDeltaMovement());
        setDeltaMovement(getDeltaMovement().scale(friction));
        calculateEntityAnimation(true);
    }
}

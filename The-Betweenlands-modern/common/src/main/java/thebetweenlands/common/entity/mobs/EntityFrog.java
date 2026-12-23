package thebetweenlands.common.entity.mobs;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityModelMob;

public class EntityFrog extends EntityModelMob {
    private int jumpTicks;
    private int previousJumpTicks;

    public EntityFrog(EntityType<? extends EntityFrog> type, Level level) {
        super(type, level);
        if (!level.isClientSide) entityData.set(VARIANT, random.nextInt(5));
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health);
    }

    @Override
    public void tick() {
        super.tick();
        previousJumpTicks = jumpTicks;
        jumpTicks = onGround() || (isInWater() && getDeltaMovement().lengthSqr() < 1.0E-6) ? 0 : jumpTicks + 1;
    }

    public float jumpFrame(float partial) {
        return Mth.lerp(partial, previousJumpTicks, jumpTicks);
    }
}

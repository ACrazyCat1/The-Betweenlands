package thebetweenlands.common.entity.mobs;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.ai.EntityAIHurtByTargetImproved;

public class EntitySpiritTreeFaceSmall extends EntityModelMob {
    public EntitySpiritTreeFaceSmall(EntityType<? extends EntitySpiritTreeFaceSmall> type, Level level) {
        super(type, level);
        setNoGravity(true);
        if (!level.isClientSide) entityData.set(VARIANT, random.nextInt(2));
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health);
    }

    @Override
    protected void registerGoals() {
        targetSelector.addGoal(0, new EntityAIHurtByTargetImproved(this, true));
    }
}

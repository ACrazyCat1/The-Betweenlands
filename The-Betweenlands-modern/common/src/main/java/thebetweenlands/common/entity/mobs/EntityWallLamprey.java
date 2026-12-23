package thebetweenlands.common.entity.mobs;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.ai.EntityAIHurtByTargetImproved;

public class EntityWallLamprey extends EntityModelMob {
    public EntityWallLamprey(EntityType<? extends EntityWallLamprey> type, Level level) {
        super(type, level);
        setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health);
    }

    @Override
    protected void registerGoals() {
        targetSelector.addGoal(0, new EntityAIHurtByTargetImproved(this, false));
    }
}

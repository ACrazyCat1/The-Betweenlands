package thebetweenlands.common.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;

public class EntityTriggeredFallingBlock extends EntityModelMob {
    public EntityTriggeredFallingBlock(EntityType<? extends EntityTriggeredFallingBlock> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health);
    }

    @Override
    public void tick() {
        super.tick();
        EntityVisuals.tick("triggered_falling_block", this);
    }
}

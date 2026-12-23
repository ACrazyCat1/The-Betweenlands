package thebetweenlands.common.entity.draeton;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.mobs.EntityFirefly;

public class EntityPullerFirefly extends EntityFirefly {
    public EntityPullerFirefly(EntityType<? extends EntityPullerFirefly> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health);
    }

    @Override
    protected void registerGoals() {
        // Pullers must not wander or seek shelter on their own.
    }
}

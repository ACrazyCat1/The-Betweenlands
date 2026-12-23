package thebetweenlands.common.entity.mobs;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.EntityVisuals;

public class EntityFlameJet extends EntityModelMob {
    public EntityFlameJet(EntityType<? extends EntityFlameJet> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health);
    }

    @Override
    public void tick() {
        super.tick();
        EntityVisuals.tick("flame_jet", this);
    }
}

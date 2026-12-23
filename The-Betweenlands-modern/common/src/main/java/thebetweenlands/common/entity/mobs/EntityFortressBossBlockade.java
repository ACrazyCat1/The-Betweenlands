package thebetweenlands.common.entity.mobs;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityModelMob;

public class EntityFortressBossBlockade extends EntityModelMob {
    public EntityFortressBossBlockade(EntityType<? extends EntityFortressBossBlockade> type, Level level) {
        super(type, level);
        setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health);
    }
}

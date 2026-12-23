package thebetweenlands.common.entity.mobs;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityModelMob;

public class EntityMireSnailEgg extends EntityModelMob {
    private float pulsePhase;
    private float pulseSpeed = 1;

    public EntityMireSnailEgg(EntityType<? extends EntityMireSnailEgg> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health);
    }

    @Override
    public void tick() {
        super.tick();
        pulseSpeed = Math.max(0.3F, pulseSpeed) * 0.8F;
        pulsePhase += pulseSpeed * 0.5F;
    }

    public float eggPulse() {
        return (Mth.sin(pulsePhase) + 0.5F) * 0.3F * 0.2F;
    }
}

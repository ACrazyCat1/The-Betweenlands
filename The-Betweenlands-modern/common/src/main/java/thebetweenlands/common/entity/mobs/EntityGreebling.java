package thebetweenlands.common.entity.mobs;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityModelMob;

public class EntityGreebling extends EntityModelMob {
    private int disappearTimer;

    public EntityGreebling(EntityType<? extends EntityGreebling> type, Level level) {
        super(type, level);
        if (!level.isClientSide) entityData.set(VARIANT, random.nextInt(2));
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health);
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (disappearTimer > 0) {
            setAnimationValue("DisappearTicks", ++disappearTimer);
            if (disappearTimer == 5 && level() instanceof ServerLevel server) {
                server.sendParticles(ParticleTypes.COMPOSTER, getX(), getY() + 0.5, getZ(), 24, 0.35, 0.5, 0.35, 0.1);
            }
            if (disappearTimer >= 8) discard();
        } else if (!level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(4.5, 5, 4.5),
                player -> !player.isCreative() && !player.isInvisible()).isEmpty()) {
            disappearTimer = 1;
        }
    }

    @Override
    public boolean isPushable() {
        return false;
    }
}

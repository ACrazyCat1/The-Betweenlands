package thebetweenlands.common.entity.mobs;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityModelObject;

public class EntityGreeblingVolarpadFloater extends EntityModelObject {
    private int disappearTimer;

    public EntityGreeblingVolarpadFloater(EntityType<? extends EntityGreeblingVolarpadFloater> type, Level level) {
        super(type, level, "greebling_volarpad_floater");
    }

    @Override
    public void tick() {
        super.tick();
        setDeltaMovement(getDeltaMovement().add(0, -0.09, 0));
        if (getDeltaMovement().y < 0) setDeltaMovement(getDeltaMovement().multiply(1, 0.5, 1));
        move(MoverType.SELF, getDeltaMovement());
        if (level().isClientSide) return;

        if (disappearTimer > 0) {
            disappearTimer++;
            if (disappearTimer == 5 && level() instanceof ServerLevel server) {
                server.sendParticles(ParticleTypes.COMPOSTER, getX(), getY() + 0.5, getZ(), 24, 0.35, 0.5, 0.35, 0.1);
            }
            if (disappearTimer >= 8) discard();
        } else if (tickCount > 80 || !level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(4.5, 5, 4.5),
                Player::isAlive).isEmpty()) {
            disappearTimer = 1;
        }
    }
}

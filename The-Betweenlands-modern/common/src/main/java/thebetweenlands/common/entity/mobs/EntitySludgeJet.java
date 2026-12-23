package thebetweenlands.common.entity.mobs;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityModelObject;

public class EntitySludgeJet extends EntityModelObject {
    public EntitySludgeJet(EntityType<? extends EntitySludgeJet> type, Level level) {
        super(type, level, "sludge_jet");
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (tickCount > 20) {
            discard();
            return;
        }
        for (var player : level().getEntitiesOfClass(Player.class, getBoundingBox())) {
            if (!player.isSpectator()) {
                player.push(0, 0.2, 0);
                player.hurtMarked = true;
            }
        }
    }
}

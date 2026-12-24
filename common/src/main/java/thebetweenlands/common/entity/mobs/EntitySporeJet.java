package thebetweenlands.common.entity.mobs;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityModelObject;
import thebetweenlands.common.registries.ItemRegistry;

public class EntitySporeJet extends EntityModelObject {
    public EntitySporeJet(EntityType<? extends EntitySporeJet> type, Level level) {
        super(type, level, "spore_jet");
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (tickCount > 15) {
            discard();
            return;
        }
        for (var player : level().getEntitiesOfClass(ServerPlayer.class, getBoundingBox())) {
            if (!player.isSpectator() && !player.getItemBySlot(EquipmentSlot.HEAD).is(ItemRegistry.SILK_MASK.get())
                    && !player.getMainHandItem().isEmpty()) player.drop(true);
        }
    }
}

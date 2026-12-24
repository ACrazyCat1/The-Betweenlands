package thebetweenlands.common.inventory.container;

import net.minecraft.world.Container;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public interface DraetonStorage {
    Entity entity();
    Container upgrades();
    Container pullers();
    boolean isPuller(ItemStack stack);
    void onPullerSlotChanged(int index);
    boolean storageInUse(int index);
    void openStorage(Player player, int index);
    void closeStorage(Player player, int index);

    default boolean inReach(Player player) {
        return entity().isAlive() && player.level() == entity().level() && player.distanceToSqr(entity()) <= 64;
    }
}

package thebetweenlands.common.inventory.container;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import thebetweenlands.common.inventory.InventoryPouch;

public final class ContainerDraetonPouch extends ContainerPouch {
    private final DraetonStorage draeton;
    private final int index;

    public ContainerDraetonPouch(int id, Inventory player, InventoryPouch pouch,
                                    DraetonStorage draeton, int index) {
        super(id, player, pouch.getInventoryItemStack(), pouch, pouch.getContainerSize() / 9);
        this.draeton = draeton;
        this.index = index;
        draeton.openStorage(player.player, index);
    }

    @Override
    public boolean stillValid(Player player) {
        return draeton.inReach(player) && index >= 0 && index < draeton.upgrades().getContainerSize()
                && draeton.upgrades().getItem(index) == ((InventoryPouch) getContainer()).getInventoryItemStack();
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        draeton.closeStorage(player, index);
    }
}

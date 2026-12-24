package thebetweenlands.common.inventory.container;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.inventory.InventoryItem;

abstract class ItemInventoryMenu extends BetweenlandsMenu {
    private final ItemStack owner;
    private final int locked;

    protected ItemInventoryMenu(MenuType<?> type, int id, Inventory player, InventoryItem inventory) {
        super(type, id, inventory, inventory.getContainerSize());
        owner = inventory.getInventoryItemStack();
        locked = player.player.getOffhandItem() == owner ? Inventory.SLOT_OFFHAND : player.selected;
    }

    @Override
    protected Slot addSlot(Slot slot) {
        if (slot.container instanceof Inventory && slot.getContainerSlot() == locked) {
            return super.addSlot(new Slot(slot.container, locked, slot.x, slot.y) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    return false;
                }

                @Override
                public boolean mayPickup(Player player) {
                    return false;
                }
            });
        }
        return super.addSlot(slot);
    }

    @Override
    public void clicked(int slot, int button, ClickType type, Player player) {
        if (type == ClickType.SWAP && button == locked) return;
        super.clicked(slot, button, type, player);
    }

    @Override
    public boolean stillValid(Player player) {
        return !owner.isEmpty() && player.getInventory().getItem(locked) == owner;
    }
}

package thebetweenlands.common.inventory.container;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.inventory.InventoryAmphibiousArmor;
import thebetweenlands.common.inventory.slot.SlotInvRestriction;

public final class ContainerAmphibiousArmor extends ItemInventoryMenu {
    public final InventoryAmphibiousArmor armor;

    public ContainerAmphibiousArmor(MenuType<?> type, int id, Inventory player, InventoryAmphibiousArmor armor) {
        super(type, id, player, armor);
        this.armor = armor;
        int[] x = {57, 93, 129, 75, 111};
        for (int i = 0; i < armor.getContainerSize(); i++) {
            addSlot(new SlotInvRestriction(armor, i, x[i], i < 3 ? 73 : 99));
        }
        playerSlots(player, 21, 139);
    }

    @Override
    public void clicked(int slot, int button, ClickType type, Player player) {
        // Number-key swaps bypass Slot.remove and would discard stored damage.
        if (type == ClickType.SWAP && slot >= 0 && slot < playerStart && armor.damage(slot) > 0) return;
        super.clicked(slot, button, type, player);
    }

    @Override
    public boolean canTakeItemForPickAll(ItemStack stack, Slot slot) {
        return (slot.container != armor || armor.damage(slot.getContainerSlot()) == 0)
                && super.canTakeItemForPickAll(stack, slot);
    }

    @Override
    protected boolean toMenu(ItemStack stack, int index) {
        armor.setUseUpgradeFilter(true);
        try {
            return super.toMenu(stack, index);
        } finally {
            armor.setUseUpgradeFilter(false);
        }
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        if (index < 0 || index >= playerStart || armor.damage(index) == 0) return super.quickMoveStack(player, index);
        var original = armor.getItem(index).copy();
        if (original.isEmpty()) return ItemStack.EMPTY;
        var transfer = original.getCount() == 1 ? armor.damagedUpgrade(index) : original.copyWithCount(original.getCount() - 1);
        int count = transfer.getCount();
        if (!toPlayer(transfer, index)) return ItemStack.EMPTY;
        armor.removeItem(index, count - transfer.getCount());
        return original;
    }
}

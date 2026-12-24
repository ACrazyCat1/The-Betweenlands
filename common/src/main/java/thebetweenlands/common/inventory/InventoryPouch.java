package thebetweenlands.common.inventory;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.util.InventoryUtils;

public class InventoryPouch extends InventoryItem {
    public InventoryPouch(ItemStack pouch) {
        super(pouch, 9 * (Math.clamp(pouch.getDamageValue(), 0, 3) + 1),
                Component.translatable("container.bl.lurker_skin_pouch"));
    }

    protected InventoryPouch(ItemStack item, int size, Component name) {
        super(item, size, name);
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        return stack.getItem().canFitInsideContainerItems() && !InventoryUtils.isDisallowedInInventories(stack);
    }
}

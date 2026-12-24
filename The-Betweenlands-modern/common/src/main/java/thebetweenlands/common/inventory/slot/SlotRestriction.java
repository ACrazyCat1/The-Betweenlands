package thebetweenlands.common.inventory.slot;

import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.item.LegacyItem;

public class SlotRestriction extends SlotSizeRestriction {
    private final ItemStack item;

    public SlotRestriction(Container inventory, int slot, int x, int y, ItemStack item, int limit) {
        super(inventory, slot, x, y, limit);
        this.item = item;
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return stack.is(item.getItem()) && LegacyItem.metadata(stack) == LegacyItem.metadata(item);
    }
}

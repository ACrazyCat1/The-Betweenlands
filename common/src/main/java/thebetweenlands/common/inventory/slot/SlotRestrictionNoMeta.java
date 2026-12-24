package thebetweenlands.common.inventory.slot;

import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;

public class SlotRestrictionNoMeta extends SlotSizeRestriction {
    private final ItemStack item;

    public SlotRestrictionNoMeta(Container inventory, int slot, int x, int y, ItemStack item, int limit) {
        super(inventory, slot, x, y, limit);
        this.item = item;
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return stack.is(item.getItem());
    }
}

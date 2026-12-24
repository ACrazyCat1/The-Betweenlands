package thebetweenlands.common.inventory.slot;

import java.util.List;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.item.LegacyItem;

public class SlotRestrictionListWithMeta extends SlotSizeRestriction {
    private final List<ItemStack> items;

    public SlotRestrictionListWithMeta(Container inventory, int slot, int x, int y, List<ItemStack> items, int limit) {
        super(inventory, slot, x, y, limit);
        this.items = items;
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return items.stream().anyMatch(item -> stack.is(item.getItem())
                && (LegacyItem.metadata(item) == 32767 || LegacyItem.metadata(item) == LegacyItem.metadata(stack)));
    }
}

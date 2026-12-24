package thebetweenlands.common.inventory;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Nameable;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;

public class InventoryItem extends SimpleContainer implements Nameable {
    private final ItemStack item;
    private final Component name;

    public InventoryItem(ItemStack item, int size, Component name) {
        super(size);
        this.item = item;
        this.name = name;
        item.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY).copyInto(getItems());
    }

    public ItemStack getInventoryItemStack() {
        return item;
    }

    @Override
    public Component getName() {
        return item.getOrDefault(DataComponents.CUSTOM_NAME, name);
    }

    // SimpleContainer's bulk insertion bypasses canPlaceItem and can discard excess items.
    @Override
    public ItemStack addItem(ItemStack stack) {
        var remaining = stack.copy();
        for (int pass = 0; pass < 2 && !remaining.isEmpty(); pass++) {
            for (int slot = 0; slot < getContainerSize() && !remaining.isEmpty(); slot++) {
                var current = getItem(slot);
                if (current.isEmpty() != (pass == 1) || !canPlaceItem(slot, remaining)) continue;
                if (!current.isEmpty() && !ItemStack.isSameItemSameComponents(current, remaining)) continue;
                int count = Math.min(remaining.getCount(), getMaxStackSize(remaining) - current.getCount());
                if (count <= 0) continue;
                setItem(slot, remaining.copyWithCount(current.getCount() + count));
                remaining.shrink(count);
            }
        }
        return remaining;
    }

    @Override
    public void setChanged() {
        item.set(DataComponents.CONTAINER, ItemContainerContents.fromItems(getItems()));
        super.setChanged();
    }
}

package thebetweenlands.common.inventory.slot;

import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;

public class SlotBLFurnaceFuel extends Slot {
    public SlotBLFurnaceFuel(Container inventory, int slot, int x, int y) {
        super(inventory, slot, x, y);
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return stack.is(Items.BUCKET) || AbstractFurnaceBlockEntity.isFuel(stack)
                || (stack.is(thebetweenlands.common.registries.ItemRegistry.ITEMS_MISC.get())
                && thebetweenlands.common.item.LegacyItem.metadata(stack) == 18);
    }

    @Override
    public int getMaxStackSize(ItemStack stack) {
        return stack.is(Items.BUCKET) ? 1 : super.getMaxStackSize(stack);
    }
}

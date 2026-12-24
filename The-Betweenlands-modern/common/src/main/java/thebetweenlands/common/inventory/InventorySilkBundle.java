package thebetweenlands.common.inventory;

import net.minecraft.world.item.ItemStack;

public final class InventorySilkBundle extends InventoryPouch {
    public InventorySilkBundle(ItemStack bundle) {
        super(bundle, 4, bundle.getHoverName());
    }

    @Override
    public int getMaxStackSize() {
        return 1;
    }
}

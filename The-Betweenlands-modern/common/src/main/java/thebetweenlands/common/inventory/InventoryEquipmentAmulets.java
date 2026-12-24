package thebetweenlands.common.inventory;

import java.util.function.IntSupplier;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;

public final class InventoryEquipmentAmulets extends InventoryEquipment {
    private final IntSupplier unlocked;

    public InventoryEquipmentAmulets(NonNullList<ItemStack> items, Runnable publish, IntSupplier unlocked) {
        super(items, publish);
        this.unlocked = unlocked;
    }

    @Override
    public int getContainerSize() {
        return Math.min(unlocked.getAsInt(), super.getContainerSize());
    }
}

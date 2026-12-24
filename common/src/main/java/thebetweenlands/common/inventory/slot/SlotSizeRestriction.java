package thebetweenlands.common.inventory.slot;

import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;

public class SlotSizeRestriction extends Slot {
    private final int limit;

    public SlotSizeRestriction(Container inventory, int slot, int x, int y, int limit) {
        super(inventory, slot, x, y);
        this.limit = limit;
    }

    @Override
    public int getMaxStackSize() {
        return Math.min(limit, super.getMaxStackSize());
    }
}

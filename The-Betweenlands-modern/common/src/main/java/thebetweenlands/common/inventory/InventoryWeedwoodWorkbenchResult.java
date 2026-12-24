package thebetweenlands.common.inventory;

import net.minecraft.world.inventory.ResultContainer;
import net.minecraft.world.level.block.entity.BlockEntity;

public final class InventoryWeedwoodWorkbenchResult extends ResultContainer {
    private final BlockEntity workbench;

    public InventoryWeedwoodWorkbenchResult(BlockEntity workbench) {
        this.workbench = workbench;
    }

    @Override
    public void setChanged() {
        InventoryWeedwoodWorkbench.notifyWorkbench(workbench);
    }
}

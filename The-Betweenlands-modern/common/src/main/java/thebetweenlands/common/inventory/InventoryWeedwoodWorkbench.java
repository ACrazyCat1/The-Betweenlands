package thebetweenlands.common.inventory;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Nameable;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.level.block.entity.BlockEntity;

// One grid per block entity. Every viewer must refresh their own result when anyone crafts.
public final class InventoryWeedwoodWorkbench extends SimpleContainer implements CraftingContainer, Nameable {
    private final Set<AbstractContainerMenu> viewers = new HashSet<>();
    private final BlockEntity workbench;

    public InventoryWeedwoodWorkbench(BlockEntity workbench) {
        super(9);
        this.workbench = workbench;
    }

    public void openInventory(AbstractContainerMenu menu) {
        viewers.add(menu);
        menu.slotsChanged(this);
    }

    public void closeInventory(AbstractContainerMenu menu) {
        viewers.remove(menu);
    }

    @Override
    public Component getName() {
        return Component.translatable("container.bl.weedwood_workbench");
    }

    @Override
    public int getWidth() {
        return 3;
    }

    @Override
    public int getHeight() {
        return 3;
    }

    @Override
    public void setChanged() {
        super.setChanged();
        notifyWorkbench(workbench);
        for (var menu : List.copyOf(viewers)) menu.slotsChanged(this);
    }

    static void notifyWorkbench(BlockEntity workbench) {
        workbench.setChanged();
        var level = workbench.getLevel();
        if (level != null) {
            var state = workbench.getBlockState();
            level.sendBlockUpdated(workbench.getBlockPos(), state, state, 3);
        }
    }
}

package thebetweenlands.common.inventory.container;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import thebetweenlands.common.inventory.InventoryWeedwoodWorkbench;
import thebetweenlands.common.inventory.InventoryWeedwoodWorkbenchResult;

public final class ContainerWeedwoodWorkbench extends CraftingGridMenu {
    private final BlockEntity workbench;

    public ContainerWeedwoodWorkbench(int id, Inventory inventory, BlockEntity workbench, InventoryWeedwoodWorkbench grid) {
        super(MenuType.CRAFTING, id, inventory, grid, 9, new InventoryWeedwoodWorkbenchResult(workbench));
        this.workbench = workbench;
        addGrid(grid, 30, 17, 124, 35);
        playerSlots(inventory, 8, 84);
        grid.openInventory(this);
    }

    @Override
    public boolean stillValid(Player player) {
        return Container.stillValidBlockEntity(workbench, player, 8);
    }

    @Override
    protected boolean toPlayer(ItemStack stack, int index) {
        return moveItemStackTo(stack, playerStart, slots.size(), index == 0);
    }

    @Override
    protected boolean toMenu(ItemStack stack, int index) {
        return moveItemStackTo(stack, 1, playerStart, false) || switchRows(stack, index);
    }

    @Override
    public void removed(Player player) {
        ((InventoryWeedwoodWorkbench) grid).closeInventory(this);
        super.removed(player);
    }
}

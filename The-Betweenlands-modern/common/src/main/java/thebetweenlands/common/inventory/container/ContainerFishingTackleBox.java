package thebetweenlands.common.inventory.container;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.ResultContainer;
import net.minecraft.world.inventory.TransientCraftingContainer;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.inventory.slot.SlotInvRestriction;
import thebetweenlands.util.InventoryUtils;

public final class ContainerFishingTackleBox extends CraftingGridMenu {
    public ContainerFishingTackleBox(MenuType<?> type, int id, Inventory inventory, Container box) {
        super(type, id, inventory, box, 16, new ResultContainer());
        addGrid(new TransientCraftingContainer(this, 2, 2), 98, 36, 152, 46);
        for (int i = 0; i < 16; i++) {
            addSlot(new SlotInvRestriction(box, i, 8 + i % 4 * 18, 18 + i / 4 * 18) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    return !InventoryUtils.isDisallowedInInventories(stack) && super.mayPlace(stack);
                }
            });
        }
        playerSlots(inventory, 8, 104);
    }

    @Override
    protected boolean toMenu(ItemStack stack, int index) {
        return !InventoryUtils.isDisallowedInInventories(stack) && moveItemStackTo(stack, 5, playerStart, false);
    }

    @Override
    protected boolean toPlayer(ItemStack stack, int index) {
        return !InventoryUtils.isDisallowedInInventories(stack)
                && moveItemStackTo(stack, index < 5 ? 5 : playerStart, slots.size(), index == 0 || index >= 5);
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        result.clearContent();
        if (!player.level().isClientSide) clearContainer(player, grid);
    }
}

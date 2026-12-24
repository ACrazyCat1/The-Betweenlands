package thebetweenlands.common.inventory.container;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.inventory.slot.SlotInvRestriction;
import thebetweenlands.common.inventory.slot.SlotOutput;
import thebetweenlands.common.inventory.slot.SlotRestriction;

public final class ContainerCrabPotFilter extends BetweenlandsMenu {
    public ContainerCrabPotFilter(MenuType<?> type, int id, Inventory player, Container inventory) {
        super(type, id, inventory, 3);
        addSlot(new SlotRestriction(inventory, 0, 43, 61, misc(56), 64));
        addSlot(new SlotInvRestriction(inventory, 1, 43, 25));
        addSlot(new SlotOutput(inventory, 2, 112, 43));
        playerSlots(player, 7, 101);
    }

    @Override
    protected boolean toMenu(ItemStack stack, int index) {
        int target = slots.get(0).mayPlace(stack) ? 0 : 1;
        return moveItemStackTo(stack, target, target + 1, false);
    }
}

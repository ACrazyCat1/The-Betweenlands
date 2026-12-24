package thebetweenlands.common.inventory.container;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.inventory.slot.SlotOutput;
import thebetweenlands.common.inventory.slot.SlotRestriction;

public final class ContainerPurifier extends BetweenlandsMenu {
    public ContainerPurifier(MenuType<?> type, int id, Inventory player, Container inventory) {
        super(type, id, inventory, 3);
        addSlot(new SlotRestriction(inventory, 0, 61, 54, misc(18), 64));
        addSlot(new Slot(inventory, 1, 61, 14));
        addSlot(new SlotOutput(inventory, 2, 121, 34));
        playerSlots(player, 8, 84);
    }

    @Override
    protected boolean toMenu(ItemStack stack, int index) {
        int target = slots.get(0).mayPlace(stack) ? 0 : 1;
        return moveItemStackTo(stack, target, target + 1, false);
    }
}

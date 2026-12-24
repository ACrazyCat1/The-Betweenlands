package thebetweenlands.common.inventory.container;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.inventory.slot.SlotOutput;
import thebetweenlands.common.inventory.slot.SlotRestriction;

public final class ContainerCenser extends BetweenlandsMenu {
    public ContainerCenser(MenuType<?> type, int id, Inventory player, Container inventory) {
        super(type, id, inventory, 3);
        addSlot(new SlotRestriction(inventory, 0, 80, 139, misc(18), 64));
        addSlot(new Slot(inventory, 1, 44, 103));
        addSlot(new SlotOutput(inventory, 2, 80, 103) {
            @Override
            public boolean isActive() {
                return false;
            }

            @Override
            public boolean mayPickup(Player player) {
                return false;
            }
        });
        playerSlots(player, 8, 175);
    }

    @Override
    protected boolean toMenu(ItemStack stack, int index) {
        int target = slots.get(0).mayPlace(stack) ? 0 : 1;
        return moveItemStackTo(stack, target, target + 1, false);
    }
}

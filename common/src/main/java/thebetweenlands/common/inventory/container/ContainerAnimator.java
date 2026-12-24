package thebetweenlands.common.inventory.container;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.registries.ItemRegistry;
import thebetweenlands.common.inventory.slot.SlotRestriction;
import thebetweenlands.common.inventory.slot.SlotSizeRestriction;

public final class ContainerAnimator extends BetweenlandsMenu {
    public ContainerAnimator(MenuType<?> type, int id, Inventory player, Container inventory) {
        super(type, id, inventory, 3);
        addSlot(new SlotSizeRestriction(inventory, 0, 79, 23, 1));
        addSlot(new SlotLifeCrystal(inventory, 1, 34, 57));
        addSlot(new SlotRestriction(inventory, 2, 124, 57, misc(18), 64));
        playerSlots(player, 7, 83);
    }

    @Override
    protected boolean toMenu(ItemStack stack, int index) {
        if (slots.get(2).mayPlace(stack)) return moveItemStackTo(stack, 2, 3, false);
        if (slots.get(1).mayPlace(stack)) return moveItemStackTo(stack, 1, 2, false);
        return stack.getCount() == 1 && moveItemStackTo(stack, 0, 1, false);
    }

    static final class SlotLifeCrystal extends SlotSizeRestriction {
        SlotLifeCrystal(Container inventory, int index, int x, int y) {
            super(inventory, index, x, y, 1);
        }

        @Override
        public boolean mayPlace(ItemStack stack) {
            return stack.is(ItemRegistry.LIFE_CRYSTAL.get()) || stack.is(ItemRegistry.LIFE_CRYSTAL_FRAGMENT.get());
        }
    }
}

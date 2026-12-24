package thebetweenlands.common.inventory.container;

import java.util.function.Predicate;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.inventory.slot.SlotPestle;
import thebetweenlands.common.inventory.slot.SlotSizeRestriction;

public final class ContainerMortar extends BetweenlandsMenu {
    public ContainerMortar(MenuType<?> type, int id, Inventory player, Container inventory, Predicate<ItemStack> recipeOutput) {
        super(type, id, inventory, 4);
        addSlot(new Slot(inventory, 0, 35, 36));
        addSlot(new SlotPestle(inventory, 1, 79, 36));
        addSlot(new SlotSizeRestriction(inventory, 2, 123, 36, 1) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return !stack.isEmpty() && recipeOutput.test(stack);
            }
        });
        addSlot(new ContainerAnimator.SlotLifeCrystal(inventory, 3, 79, 8));
        playerSlots(player, 7, 83);
    }

    @Override
    protected boolean toMenu(ItemStack stack, int index) {
        if (slots.get(1).mayPlace(stack)) return moveItemStackTo(stack, 1, 2, false);
        if (slots.get(3).mayPlace(stack)) return moveItemStackTo(stack, 3, 4, false);
        return moveItemStackTo(stack, 2, 3, false) || moveItemStackTo(stack, 0, 1, false);
    }
}

package thebetweenlands.common.inventory.container;

import java.util.function.Predicate;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.inventory.slot.SlotDruidAltar;
import thebetweenlands.common.inventory.slot.SlotOutput;

public final class ContainerDruidAltar extends BetweenlandsMenu {
    public ContainerDruidAltar(MenuType<?> type, int id, Inventory player, Container inventory, Predicate<ItemStack> ingredient) {
        super(type, id, inventory, 5);
        addSlot(new SlotOutput(inventory, 0, 81, 35));
        addSlot(new SlotDruidAltar(inventory, 1, 53, 7, ingredient));
        addSlot(new SlotDruidAltar(inventory, 2, 109, 7, ingredient));
        addSlot(new SlotDruidAltar(inventory, 3, 53, 63, ingredient));
        addSlot(new SlotDruidAltar(inventory, 4, 109, 63, ingredient));
        playerSlots(player, 8, 84);
    }

    @Override
    protected boolean toMenu(ItemStack stack, int index) {
        return slots.get(1).mayPlace(stack) ? moveItemStackTo(stack, 1, 5, false) : switchRows(stack, index);
    }
}

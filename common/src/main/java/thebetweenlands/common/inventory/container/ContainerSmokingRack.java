package thebetweenlands.common.inventory.container;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.inventory.slot.SlotOutput;
import thebetweenlands.common.inventory.slot.SlotRestriction;
import thebetweenlands.common.inventory.slot.SlotSizeRestriction;

public final class ContainerSmokingRack extends BetweenlandsMenu {
    public ContainerSmokingRack(MenuType<?> type, int id, Inventory player, Container inventory) {
        super(type, id, inventory, 7);
        addSlot(new SlotRestriction(inventory, 0, 26, 70, new ItemStack(BuiltInRegistries.ITEM.get(BlockRegistry.id("fallen_leaves"))), 64));
        addSlot(new SlotSizeRestriction(inventory, 1, 62, 34, 1));
        addSlot(new SlotSizeRestriction(inventory, 2, 62, 52, 1));
        addSlot(new SlotSizeRestriction(inventory, 3, 62, 70, 1));
        addSlot(new SlotOutput(inventory, 4, 134, 34));
        addSlot(new SlotOutput(inventory, 5, 134, 52));
        addSlot(new SlotOutput(inventory, 6, 134, 70));
        playerSlots(player, 8, 102);
    }

    @Override
    protected boolean toMenu(ItemStack stack, int index) {
        return slots.get(0).mayPlace(stack) ? moveItemStackTo(stack, 0, 1, false)
                : moveItemStackTo(stack, 1, 4, false);
    }
}

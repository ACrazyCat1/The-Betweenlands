package thebetweenlands.common.inventory.container;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.FurnaceResultSlot;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import thebetweenlands.common.inventory.slot.SlotBLFurnaceFuel;
import thebetweenlands.common.inventory.slot.SlotRestriction;

public abstract class ContainerAbstractBLFurnace extends BetweenlandsMenu {
    private final Level level;
    public final ContainerData progress;

    protected ContainerAbstractBLFurnace(MenuType<?> type, int id, Inventory player, Container inventory,
                                         ContainerData progress, int chambers) {
        super(type, id, inventory, chambers * 4);
        level = player.player.level();
        this.progress = progress;
        checkContainerDataCount(progress, chambers * 3);
        if (progress != inventory) addDataSlots(progress);
        for (int i = 0; i < chambers; i++) {
            int y = chambers == 1 ? 17 : 21 + 71 * i;
            int first = i * 4;
            addSlot(new Slot(inventory, first, 56, y));
            addSlot(new SlotBLFurnaceFuel(inventory, first + 1, 56, y + 36));
            addSlot(new FurnaceResultSlot(player.player, inventory, first + 2, 116, y + 18));
            addSlot(new SlotRestriction(inventory, first + 3, 26, y + 18, misc(27), 64));
        }
        playerSlots(player, 8, chambers == 1 ? 84 : 163);
    }

    @Override
    protected boolean toPlayer(ItemStack stack, int index) {
        return moveItemStackTo(stack, playerStart, slots.size(), index % 4 == 2);
    }

    @Override
    protected boolean toMenu(ItemStack stack, int index) {
        int target;
        if (level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, new SingleRecipeInput(stack), level).isPresent()) target = 0;
        else if (slots.get(1).mayPlace(stack)) target = 1;
        else if (slots.get(3).mayPlace(stack)) target = 3;
        else return switchRows(stack, index);
        for (; target < playerStart; target += 4) {
            if (moveItemStackTo(stack, target, target + 1, false)) return true;
        }
        return false;
    }
}

package thebetweenlands.common.inventory.container;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;

public final class ContainerBarrel extends BetweenlandsMenu {
    public ContainerBarrel(MenuType<?> type, int id, Inventory player, Container inventory) {
        super(type, id, inventory, 0);
        playerSlots(player, 8, 84);
    }

    @Override
    protected boolean toMenu(ItemStack stack, int index) {
        return switchRows(stack, index);
    }
}

package thebetweenlands.common.inventory.container;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.MenuType;

public class ContainerBLDualFurnace extends ContainerAbstractBLFurnace {
    public ContainerBLDualFurnace(MenuType<?> type, int id, Inventory player, Container inventory, ContainerData progress) {
        super(type, id, player, inventory, progress, 2);
    }
}

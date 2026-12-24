package thebetweenlands.common.inventory.container;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.MenuType;

public final class ContainerDraetonFurnace extends ContainerBLFurnace {
    private final DraetonStorage draeton;
    private final int index;

    public ContainerDraetonFurnace(MenuType<?> type, int id, Inventory player, Container furnace, ContainerData progress,
                                    DraetonStorage draeton, int index) {
        super(type, id, player, furnace, progress);
        this.draeton = draeton;
        this.index = index;
        draeton.openStorage(player.player, index);
    }

    @Override
    public boolean stillValid(Player player) {
        return draeton.inReach(player) && index >= 0 && index < draeton.upgrades().getContainerSize()
                && draeton.upgrades().getItem(index).is(thebetweenlands.common.registries.ItemRegistry.DRAETON_UPGRADE_FURNACE.get());
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        draeton.closeStorage(player, index);
    }
}

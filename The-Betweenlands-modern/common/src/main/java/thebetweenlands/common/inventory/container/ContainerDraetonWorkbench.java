package thebetweenlands.common.inventory.container;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.CraftingMenu;
import thebetweenlands.common.registries.ItemRegistry;

public final class ContainerDraetonWorkbench extends CraftingMenu {
    private final DraetonStorage draeton;
    private final int index;

    public ContainerDraetonWorkbench(int id, Inventory player, DraetonStorage draeton, int index) {
        super(id, player, ContainerLevelAccess.create(draeton.entity().level(), draeton.entity().blockPosition()));
        this.draeton = draeton;
        this.index = index;
    }

    @Override
    public boolean stillValid(Player player) {
        return draeton.inReach(player) && index >= 0 && index < draeton.upgrades().getContainerSize()
                && draeton.upgrades().getItem(index).is(ItemRegistry.DRAETON_UPGRADE_CRAFTING.get());
    }
}

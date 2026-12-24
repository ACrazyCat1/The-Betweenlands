package thebetweenlands.common.inventory.container;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;

public final class ContainerDraetonBurner extends BetweenlandsMenu {
    private final DraetonStorage draeton;

    public ContainerDraetonBurner(MenuType<?> type, int id, Inventory player, Container burner, DraetonStorage draeton) {
        super(type, id, burner, 1);
        this.draeton = draeton;
        addSlot(new Slot(burner, 0, 83, 85));
        playerSlots(player, 11, 141);
    }

    @Override
    public boolean clickMenuButton(Player player, int button) {
        if (button != 0 || player.level().isClientSide || !stillValid(player)) return false;
        if (!(contents instanceof StationInventory burner)) return false;
        burner.set(0, 0);
        burner.set(1, 0);
        broadcastChanges();
        return true;
    }

    @Override
    public boolean stillValid(Player player) {
        return draeton.inReach(player);
    }
}

package thebetweenlands.client.gui.inventory;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;

public final class GuiFishingTackleBox extends BetweenlandsContainerScreen<AbstractContainerMenu> {
    public GuiFishingTackleBox(AbstractContainerMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title, "fishing_tackle_box", 176, 186, 6);
    }
}

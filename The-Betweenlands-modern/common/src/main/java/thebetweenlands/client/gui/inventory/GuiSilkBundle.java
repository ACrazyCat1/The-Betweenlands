package thebetweenlands.client.gui.inventory;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;

public final class GuiSilkBundle extends BetweenlandsContainerScreen<AbstractContainerMenu> {
    public GuiSilkBundle(AbstractContainerMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title, "silk_bundle", 174, 164, 4);
    }

    @Override
    public boolean mouseReleased(double x, double y, int button) {
        if (x < leftPos || x > leftPos + imageHeight || y < topPos || y > topPos + imageWidth) return false;
        return super.mouseReleased(x, y, button);
    }
}

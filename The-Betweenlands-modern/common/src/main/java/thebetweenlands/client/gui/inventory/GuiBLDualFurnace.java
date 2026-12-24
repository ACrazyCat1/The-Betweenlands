package thebetweenlands.client.gui.inventory;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;

public final class GuiBLDualFurnace<M extends AbstractContainerMenu> extends GuiBLFurnace<M> {
    public GuiBLDualFurnace(M menu, Inventory inventory, Component title, View view) {
        super(menu, inventory, title, view, "dual_furnace", 245);
    }

    @Override
    protected void renderChambers(GuiGraphics graphics) {
        chamber(graphics, 0, 38);
        chamber(graphics, 1, 109);
    }
}

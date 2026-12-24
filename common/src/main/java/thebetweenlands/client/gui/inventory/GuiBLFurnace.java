package thebetweenlands.client.gui.inventory;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;

public class GuiBLFurnace<M extends AbstractContainerMenu> extends BetweenlandsContainerScreen<M> {
    private final View view;

    public interface View {
        boolean burning(int chamber);
        int burnRemaining(int chamber, int scale);
        int cookProgress(int chamber, int scale);
    }

    public GuiBLFurnace(M menu, Inventory inventory, Component title, View view) {
        this(menu, inventory, title, view, "sulfur_furnace", 166);
    }

    protected GuiBLFurnace(M menu, Inventory inventory, Component title, View view, String texture, int height) {
        super(menu, inventory, title, texture, 176, height, 6);
        this.view = view;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        super.renderBg(graphics, partialTick, mouseX, mouseY);
        renderChambers(graphics);
    }

    protected void renderChambers(GuiGraphics graphics) {
        chamber(graphics, 0, 34);
    }

    protected void chamber(GuiGraphics graphics, int index, int y) {
        if (!view.burning(index)) return;
        int remaining = view.burnRemaining(index, 13);
        blit(graphics, 56, y + 14 - remaining, 176, 12 - remaining, 14, remaining + 1);
        blit(graphics, 79, y, 176, 14, view.cookProgress(index, 24) + 1, 16);
    }
}

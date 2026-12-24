package thebetweenlands.client.gui.inventory;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;

public final class GuiPurifier<M extends AbstractContainerMenu> extends BetweenlandsContainerScreen<M> {
    private final View view;

    public interface View {
        int waterPixels(int scale);
        boolean purifying();
        int purifyingProgress();
    }

    public GuiPurifier(M menu, Inventory inventory, Component title, View view) {
        super(menu, inventory, title, "purifier", 176, 166, -1);
        this.view = view;
        inventoryLabelY = -1;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        super.renderBg(graphics, partialTick, mouseX, mouseY);
        int water = view.waterPixels(65);
        blit(graphics, 34, 75 - water, 206, 65 - water, 12, water);
        if (view.purifying()) {
            int count = view.purifyingProgress();
            blit(graphics, 62, 36 + count, 176, count, 12, 14 - count);
            blit(graphics, 84, 34, 176, 74, count * 2, 16);
        }
    }
}

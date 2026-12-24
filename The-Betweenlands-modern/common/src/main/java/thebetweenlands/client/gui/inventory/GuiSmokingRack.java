package thebetweenlands.client.gui.inventory;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;

public final class GuiSmokingRack<M extends AbstractContainerMenu> extends BetweenlandsContainerScreen<M> {
    private final View view;

    public interface View {
        int smokePixels(int scale);
        int itemPixels(int row, int scale);
    }

    public GuiSmokingRack(M menu, Inventory inventory, Component title, View view) {
        super(menu, inventory, title, "smoking_rack", 176, 183, 8);
        this.view = view;
        inventoryLabelY++;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        super.renderBg(graphics, partialTick, mouseX, mouseY);
        int smoke = view.smokePixels(31);
        blit(graphics, 22, 65 - smoke, 176, 31 - smoke, 24, smoke);
        for (int row = 0; row < 3; row++) {
            blit(graphics, 97, 38 + 18 * row, 176, 33, view.itemPixels(row, 18), 8);
        }
    }
}

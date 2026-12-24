package thebetweenlands.client.gui.inventory;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;

public final class GuiCrabPotFilter<M extends AbstractContainerMenu> extends BetweenlandsContainerScreen<M> {
    private final View view;

    public interface View {
        boolean hasBaitProgress();
        int baitPixels(int scale);
        int filteringPixels(int scale);
    }

    public GuiCrabPotFilter(M menu, Inventory inventory, Component title, View view) {
        super(menu, inventory, title, "crab_pot_filter", 174, 182, 6);
        this.view = view;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        super.renderBg(graphics, partialTick, mouseX, mouseY);
        if (view.hasBaitProgress()) {
            int bait = view.baitPixels(7);
            blit(graphics, 43, 46 + bait, 174, bait, 17, 11 - bait);
        }
        blit(graphics, 72, 43, 174, 11, view.filteringPixels(24), 17);
    }
}

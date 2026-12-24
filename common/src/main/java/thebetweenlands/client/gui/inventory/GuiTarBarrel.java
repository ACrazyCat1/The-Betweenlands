package thebetweenlands.client.gui.inventory;

import com.mojang.blaze3d.systems.RenderSystem;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;

public final class GuiTarBarrel<M extends AbstractContainerMenu> extends BetweenlandsContainerScreen<M> {
    private final View view;

    public interface View {
        FluidDisplay fluid();
    }

    private final DecimalFormat amount = new DecimalFormat("0.0");

    public GuiTarBarrel(M menu, Inventory inventory, Component title, View view) {
        super(menu, inventory, title, "tar_barrel", 176, 166, -1);
        this.view = view;
        inventoryLabelY = -1;
        amount.setRoundingMode(RoundingMode.DOWN);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        super.renderBg(graphics, partialTick, mouseX, mouseY);
        blit(graphics, 140, 16, 176, 64, 16, 16);
        var fluid = view.fluid();
        if (fluid == null || fluid.capacity() <= 0) return;
        int height = Mth.ceil(57F * fluid.amount() / fluid.capacity());
        fluid.draw(graphics, leftPos + 64, topPos + 71, 47, height);
        fluid.draw(graphics, leftPos + 140, topPos + 32, 16, 16);
        RenderSystem.enableBlend();
        blit(graphics, 64, 12, 176, 1, 47, 62);
        blit(graphics, 140, 16, 193, 64, 16, 16);
        RenderSystem.disableBlend();
        graphics.drawString(font, amount.format(fluid.amount() / 1000F), leftPos + 127, topPos + 26, -1, false);
    }

    @Override
    protected void renderTooltip(GuiGraphics graphics, int x, int y) {
        super.renderTooltip(graphics, x, y);
        if (view.fluid() != null && isHovering(69, 16, 37, 54, x, y)) {
            graphics.renderTooltip(font, view.fluid().tooltip(), x, y);
        }
    }
}

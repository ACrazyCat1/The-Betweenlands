package thebetweenlands.client.gui.inventory;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;

public final class GuiDraetonBurner<M extends AbstractContainerMenu> extends BetweenlandsContainerScreen<M> {
    private final View view;

    public interface View {
        boolean running();
        float fuelFraction();
    }

    public GuiDraetonBurner(M menu, Inventory inventory, Component title, View view) {
        super(menu, inventory, title, "draeton_burner", 182, 222, 5);
        this.view = view;
        inventoryLabelX = 12;
        inventoryLabelY++;
    }

    @Override
    protected void init() {
        super.init();
        addRenderableWidget(Button.builder(Component.translatable("gui.bl.draeton.burner.purge"),
                button -> minecraft.gameMode.handleInventoryButtonClick(menu.containerId, 0))
                .bounds(leftPos + 71, topPos + 110, 40, 20).build());
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        super.renderBg(graphics, partialTick, mouseX, mouseY);
        if (view.running()) blit(graphics, 81, 18, 176, 0, 14, 14);
        int height = Mth.ceil(view.fuelFraction() * 57);
        RenderSystem.setShaderColor(0, 0.9F, 0.63F, 1);
        blit(graphics, 82, 71 - height, 191, 81 - height, 24, height);
        RenderSystem.setShaderColor(1, 1, 1, 1);
    }

    @Override
    protected void renderTooltip(GuiGraphics graphics, int x, int y) {
        super.renderTooltip(graphics, x, y);
        if (isHovering(79, 13, 24, 92, x, y)) {
            graphics.renderTooltip(font, view.fuelFraction() > 0 ? Component.literal(Mth.ceil(view.fuelFraction() * 100) + "%")
                    : Component.translatable("gui.bl.draeton.burner.fuel"), x, y);
        }
    }
}

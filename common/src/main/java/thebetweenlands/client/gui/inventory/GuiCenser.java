package thebetweenlands.client.gui.inventory;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;

public final class GuiCenser<M extends AbstractContainerMenu> extends BetweenlandsContainerScreen<M> {
    private final View view;

    public interface View {
        float inputFraction();
        float fuelFraction();
        int effectColor();
        List<Component> effects();
        FluidDisplay fluid();
    }

    public GuiCenser(M menu, Inventory inventory, Component title, View view) {
        super(menu, inventory, title, "censer", 176, 256, -1);
        this.view = view;
        inventoryLabelY = -1;
    }

    private void bar(GuiGraphics graphics, int height, int topColor, int bottomColor) {
        var pose = graphics.pose().last().pose();
        var buffer = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
        int left = leftPos + 67;
        int bottom = topPos + 102;
        float topV = (85 - height) / 256F;
        buffer.addVertex(pose, left, bottom, 0).setUv(195 / 256F, 85 / 256F).setColor(bottomColor);
        buffer.addVertex(pose, left + 47, bottom, 0).setUv(242 / 256F, 85 / 256F).setColor(bottomColor);
        buffer.addVertex(pose, left + 47, bottom - height, 0).setUv(242 / 256F, topV).setColor(topColor);
        buffer.addVertex(pose, left, bottom - height, 0).setUv(195 / 256F, topV).setColor(topColor);
        BufferUploader.drawWithShader(buffer.buildOrThrow());
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        super.renderBg(graphics, partialTick, mouseX, mouseY);
        RenderSystem.enableBlend();
        int height = Mth.ceil(view.inputFraction() * 84);
        if (height > 0) {
            RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
            RenderSystem.setShaderTexture(0, texture());
            bar(graphics, Math.min(84, height + 3), 0xff202020, 0xff202020);
            bar(graphics, Math.min(84, height + 2), 0xff505050, 0xff505050);
            bar(graphics, Math.min(84, height + 1), 0xff808080, 0xff808080);
            bar(graphics, height, view.effectColor(), 0xffffffff);
        }
        int fuel = Mth.ceil(view.fuelFraction() * 14);
        blit(graphics, 81, 136 - fuel, 177, 34 - fuel, 14, fuel);
        var slot = menu.getSlot(2);
        if (!slot.hasItem() && view.fluid() != null) {
            view.fluid().draw(graphics, leftPos + slot.x - 3, topPos + slot.y + 17, 20, 20);
            RenderSystem.enableBlend();
            blit(graphics, slot.x - 3, slot.y - 3, 176, 100, 20, 20);
        } else if (!slot.hasItem()) {
            blit(graphics, slot.x - 1, slot.y - 1, 176, 1, 18, 18);
        }
        RenderSystem.disableBlend();
    }

    @Override
    protected void renderTooltip(GuiGraphics graphics, int x, int y) {
        var slot = menu.getSlot(2);
        if (!isHovering(slot.x, slot.y, 16, 16, x, y)) {
            super.renderTooltip(graphics, x, y);
            return;
        }
        List<Component> lines = new ArrayList<>();
        if (slot.hasItem()) lines.addAll(getTooltipFromItem(minecraft, slot.getItem()));
        else if (view.fluid() != null) lines.add(view.fluid().tooltip());
        if (!view.effects().isEmpty()) {
            lines.add(Component.empty());
            lines.add(Component.translatable("tooltip.bl.censer_effect").withStyle(ChatFormatting.DARK_PURPLE));
            lines.addAll(view.effects());
        }
        graphics.renderComponentTooltip(font, lines, x, y);
    }
}

package thebetweenlands.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

final class GuiItemNamingButton extends Button {
    GuiItemNamingButton(int x, int y, OnPress save) {
        super(x, y, 46, 18, Component.translatable("container.bl.item_renaming.save"), save, DEFAULT_NARRATION);
    }

    @Override
    protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        boolean hovered = isHoveredOrFocused();
        graphics.blit(GuiItemNaming.TEXTURE, getX(), getY(), 0, hovered ? 77 : 57, 46, 18);
        renderString(graphics, Minecraft.getInstance().font, hovered ? 0xffffa0 : 0xe0e0e0);
    }
}

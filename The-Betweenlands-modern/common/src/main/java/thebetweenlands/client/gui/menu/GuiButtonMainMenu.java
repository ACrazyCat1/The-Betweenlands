package thebetweenlands.client.gui.menu;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import thebetweenlands.common.registries.BlockRegistry;

public final class GuiButtonMainMenu {
    private static final ResourceLocation TEXTURE = BlockRegistry.id("textures/gui/main_menu_buttons.png");

    public static void render(AbstractButton button, GuiGraphics graphics, float alpha) {
        int left = button.getWidth() / 2;
        int right = button.getWidth() - left;
        int v = !button.active ? 46 : button.isHoveredOrFocused() ? 86 : 66;
        RenderSystem.enableBlend();
        RenderSystem.setShaderColor(1, 1, 1, alpha);
        graphics.blit(TEXTURE, button.getX(), button.getY(), 0, v, left, 20);
        graphics.blit(TEXTURE, button.getX() + left, button.getY(), 200 - right, v, right, 20);
        RenderSystem.setShaderColor(1, 1, 1, 1);
        int color = !button.active ? 0xa0a0a0 : button.isHoveredOrFocused() ? 0xffffa0 : 0xe0e0e0;
        button.renderString(graphics, Minecraft.getInstance().font, color | Mth.ceil(alpha * 255) << 24);
        RenderSystem.disableBlend();
    }
}

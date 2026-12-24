package thebetweenlands.client.gui.inventory;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FastColor;

public record FluidDisplay(Component name, int amount, int capacity, int color, TextureAtlasSprite sprite) {
    public Component tooltip() {
        return name.copy().append(" (" + amount + "mb)");
    }

    public void draw(GuiGraphics graphics, int x, int bottom, int width, int height) {
        if (height <= 0) return;
        if (sprite == null) {
            graphics.fill(x, bottom - height, x + width, bottom, color);
            return;
        }
        RenderSystem.enableBlend();
        RenderSystem.setShaderColor(FastColor.ARGB32.red(color) / 255F, FastColor.ARGB32.green(color) / 255F,
                FastColor.ARGB32.blue(color) / 255F, FastColor.ARGB32.alpha(color) / 255F);
        graphics.enableScissor(x, bottom - height, x + width, bottom);
        for (int row = 0; row < height; row += 16) {
            for (int column = 0; column < width; column += 16) {
                graphics.blit(x + column, bottom - row - 16, 0, 16, 16, sprite);
            }
        }
        graphics.disableScissor();
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.disableBlend();
    }
}

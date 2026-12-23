package thebetweenlands.util;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

public class AspectIconRenderer {
    public static void renderIcon(GuiGraphics graphics, int x, int y, int width, int height, ResourceLocation icon) {
        graphics.blit(icon, x, y, 0, 0, width, height, width, height);
    }
}

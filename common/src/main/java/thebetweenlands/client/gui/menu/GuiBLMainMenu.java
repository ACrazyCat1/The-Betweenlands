package thebetweenlands.client.gui.menu;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import thebetweenlands.common.registries.BlockRegistry;

public final class GuiBLMainMenu {
    public static final boolean ENABLED = Boolean.parseBoolean(System.getProperty("thebetweenlands.blMainMenu", "true"));
    private static final ResourceLocation LOGO = BlockRegistry.id("textures/gui/main/logo.png");
    public final GuiMainMenuBackground background = new GuiMainMenuBackground();

    public void renderLogo(GuiGraphics graphics, float partialTick, float alpha) {
        RenderSystem.enableBlend();
        RenderSystem.setShaderColor(1, 1, 1, alpha);
        graphics.pose().pushPose();
        graphics.pose().translate(0, background.logoOffset(partialTick), 0);
        graphics.blit(LOGO, graphics.guiWidth() / 2 - 80, 20, 0, 0, 161, 79);
        graphics.pose().popPose();
        graphics.blit(LOGO, 0, 0, 239, 0, 17, 16);
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.disableBlend();
    }
}

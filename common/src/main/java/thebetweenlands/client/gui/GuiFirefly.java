package thebetweenlands.client.gui;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import thebetweenlands.common.registries.BlockRegistry;

public final class GuiFirefly {
    private static final ResourceLocation TEXTURE = BlockRegistry.id("textures/gui/main/firefly.png");
    private final float motionX;
    private float motionY;
    private float x, y, previousX, previousY;
    private int ticks;

    public GuiFirefly(float x, float y, float motionX, float motionY) {
        this.x = previousX = x;
        this.y = previousY = y;
        this.motionX = motionX;
        this.motionY = motionY;
    }

    public boolean update(int width) {
        if (y >= width + 40 || y <= -40 || x <= -40) return true;
        ticks++;
        previousX = x;
        previousY = y;
        x -= 0.4F;
        x += motionX;
        y += motionY;
        motionY += motionY > 0 ? -0.001F : 0.001F;
        return false;
    }

    public void render(GuiGraphics graphics, float partialTick) {
        float pulse = (float) Math.sin((ticks + partialTick) / 15F);
        float scale = (0.1F + pulse * pulse / 4) * 0.1F;
        var pose = graphics.pose();
        pose.pushPose();
        pose.translate(Mth.lerp(partialTick, previousX, x) + pulse * 5, Mth.lerp(partialTick, previousY, y), 0);
        pose.scale(scale, scale, 1);
        RenderSystem.depthMask(false);
        RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
        RenderSystem.setShaderColor(236 / 255F, 129 / 255F, 14 / 255F, 1);
        graphics.blit(TEXTURE, 0, 0, 0, 0, 250, 250);
        graphics.blit(TEXTURE, 0, 0, 0, 0, 250, 250);
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(true);
        pose.popPose();
    }
}

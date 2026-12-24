package thebetweenlands.client.gui.menu;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;
import thebetweenlands.client.gui.GuiFirefly;
import thebetweenlands.common.registries.BlockRegistry;

public final class GuiMainMenuBackground {
    public static final ResourceLocation SHADER = BlockRegistry.id("menu_starfield");
    private static ShaderInstance starfield;
    private static final ResourceLocation[] LAYERS = new ResourceLocation[4];
    static {
        for (int i = 0; i < LAYERS.length; i++) {
            LAYERS[i] = BlockRegistry.id("textures/gui/main/layer_" + i + ".png");
        }
    }

    private final List<List<GuiFirefly>> fireflies = List.of(new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
    private final Random random = new Random();
    private int ticks;

    public static void setShader(ShaderInstance shader) {
        starfield = shader;
    }

    private void drawStarfield(GuiGraphics graphics, float partialTick) {
        int w = graphics.guiWidth();
        int h = graphics.guiHeight();
        if (starfield == null) {
            graphics.fill(0, 0, w, h, 0xff001000);
            return;
        }
        starfield.safeGetUniform("u_msTime").set(System.nanoTime() / 1000000F);
        starfield.safeGetUniform("u_offsetX").set((ticks + partialTick) / 8000F);
        RenderSystem.setShader(() -> starfield);
        var pose = graphics.pose().last().pose();
        var buffer = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        buffer.addVertex(pose, 0, h, 0).setUv(0, 0);
        buffer.addVertex(pose, w, h, 0).setUv(1, 0);
        buffer.addVertex(pose, w, 0, 0).setUv(1, 1);
        buffer.addVertex(pose, 0, 0, 0).setUv(0, 1);
        BufferUploader.drawWithShader(buffer.buildOrThrow());
    }

    public void tick() {
        ticks++;
        var window = Minecraft.getInstance().getWindow();
        int width = window.getGuiScaledWidth();
        for (var layer : fireflies) {
            layer.removeIf(firefly -> firefly.update(width));
            if (random.nextInt(32) == 0 && layer.size() < 5) {
                layer.add(new GuiFirefly(width + 50, random.nextInt(window.getGuiScaledHeight()),
                        -random.nextFloat() * 0.8F, (random.nextFloat() - random.nextFloat()) * 1.5F));
            }
        }
    }

    public void render(GuiGraphics graphics, float partialTick) {
        int width = graphics.guiWidth();
        int height = graphics.guiHeight();
        drawStarfield(graphics, partialTick);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        for (int i = 0; i < LAYERS.length; i++) {
            if (i > 0) {
                for (var firefly : fireflies.get(i - 1)) firefly.render(graphics, partialTick);
            }
            float u = ((ticks + partialTick) / (LAYERS.length - i) / (i + 1) + 256 * i) / 4000F;
            // Layer zero used a zero divisor in 1.12. Use the asset’s 2:1 aspect there.
            int textureWidth = i == 0 ? 2 * height : 4 * height * i;
            graphics.blit(LAYERS[i], 0, 0, u * textureWidth, 0, width, height, textureWidth, height);
        }
        RenderSystem.disableBlend();
        graphics.fill(0, height - 30, width, height, 0x60000000);
    }

    public float logoOffset(float partialTick) {
        return (float) Math.sin((ticks + partialTick) / 16F) * 6;
    }
}

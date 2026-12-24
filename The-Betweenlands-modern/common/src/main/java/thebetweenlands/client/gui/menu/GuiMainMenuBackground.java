package thebetweenlands.client.gui.menu;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import thebetweenlands.client.gui.GuiFirefly;
import thebetweenlands.common.registries.BlockRegistry;

public final class GuiMainMenuBackground {
    private static final ResourceLocation[] LAYERS = new ResourceLocation[4];
    static {
        for (int i = 0; i < LAYERS.length; i++) {
            LAYERS[i] = BlockRegistry.id("textures/gui/main/layer_" + i + ".png");
        }
    }

    private final List<List<GuiFirefly>> fireflies = List.of(new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
    private final Random random = new Random();
    private int ticks;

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
        graphics.fill(0, 0, width, height, 0xff001000);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        for (int i = 0; i < LAYERS.length; i++) {
            if (i > 0) {
                for (var firefly : fireflies.get(i - 1)) firefly.render(graphics, partialTick);
            }
            float u = ((ticks + partialTick) / (LAYERS.length - i) / (i + 1) + 256 * i) / 4000F;
            // Layer zero used a zero divisor in 1.12. Use the base 4:1 aspect there.
            int textureWidth = 4 * height * Math.max(1, i);
            graphics.blit(LAYERS[i], 0, 0, u * textureWidth, 0, width, height, textureWidth, height);
        }
        RenderSystem.disableBlend();
        graphics.fill(0, height - 30, width, height, 0x60000000);
    }

    public float logoOffset(float partialTick) {
        return (float) Math.sin((ticks + partialTick) / 16F) * 6;
    }
}

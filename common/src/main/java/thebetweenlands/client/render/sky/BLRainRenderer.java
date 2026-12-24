package thebetweenlands.client.render.sky;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.levelgen.Heightmap;

public final class BLRainRenderer {
    private static final ResourceLocation RAIN = BetweenlandsSkyEffects.ID.withPath("textures/environment/rain.png");
    private final Random random = new Random();
    private final RainImpacts impacts = new RainImpacts();
    private int ticks;

    public void tick(ClientLevel level, BlockPos center) {
        ticks++;
        impacts.tick(level, center);
    }

    public void render(ClientLevel level, LightTexture light, float partialTick, double x, double y, double z) {
        float strength = level.getRainLevel(partialTick);
        if (strength <= 0.001F && !impacts.hasRipples()) return;

        light.turnOnLightLayer();
        RenderSystem.disableCull();
        RenderSystem.enableBlend();
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(Minecraft.useShaderTransparency());
        try {
            RenderSystem.setShader(GameRenderer::getParticleShader);
            RenderSystem.setShaderTexture(0, RAIN);
            var buffer = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.PARTICLE);
            int radius = Minecraft.useFancyGraphics() ? 10 : 5;
            for (int dz = -radius; dz <= radius; dz++) {
                for (int dx = -radius; dx <= radius; dx++) {
                    if (dx == 0 && dz == 0) continue;
                    column(level, buffer, partialTick, x, y, z, dx, dz, radius, strength);
                }
            }
            var mesh = buffer.build();
            if (mesh != null) BufferUploader.drawWithShader(mesh);
            impacts.render(level, x, y, z);
        } finally {
            RenderSystem.depthMask(true);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            light.turnOffLightLayer();
        }
    }

    private void column(ClientLevel level, BufferBuilder buffer, float partialTick, double x, double y, double z,
                        int dx, int dz, int radius, float strength) {
        int bx = Mth.floor(x) + dx;
        int bz = Mth.floor(z) + dz;
        int ground = level.getHeight(Heightmap.Types.MOTION_BLOCKING, bx, bz);
        int low = Math.max(ground, Mth.floor(y) - radius);
        int high = Mth.floor(y) + radius;
        if (low >= high) return;

        int color = BiomeColors.getAverageWaterColor(level, new BlockPos(bx, 0, bz));
        float r = Math.min(1, (color >> 16 & 255) / 255F * 1.5F);
        float g = Math.min(1, (color >> 8 & 255) / 255F * 1.5F);
        float b = Math.min(1, (color & 255) / 255F * 1.5F + 0.1F);
        int seedX = bx * bx * 3121 + bx * 45238971;
        int seedZ = bz * bz * 418711 + bz * 13761;
        random.setSeed(seedX ^ seedZ);
        float shift = (float) (-((ticks + seedX + seedZ & 31) + partialTick) / 32.0D * (3 + random.nextDouble()));
        float cx = (float) (bx + 0.5 - x);
        float cz = (float) (bz + 0.5 - z);
        float alpha = Math.max(0, 1 - (cx * cx + cz * cz) / (2 * radius * radius)) * strength;
        float half = 0.5F / Mth.sqrt(dx * dx + dz * dz);
        float ox = -dz * half;
        float oz = dx * half;
        int light = LevelRenderer.getLightColor(level, new BlockPos(bx, Math.max(ground, Mth.floor(y)), bz));
        float top = (float) (high - y);
        float bottom = (float) (low - y);
        float v0 = low * 0.25F + shift;
        float v1 = high * 0.25F + shift;
        buffer.addVertex(cx - ox, top, cz - oz).setUv(0, v0).setColor(r, g, b, alpha).setLight(light);
        buffer.addVertex(cx + ox, top, cz + oz).setUv(1, v0).setColor(r, g, b, alpha).setLight(light);
        buffer.addVertex(cx + ox, bottom, cz + oz).setUv(1, v1).setColor(r, g, b, alpha).setLight(light);
        buffer.addVertex(cx - ox, bottom, cz - oz).setUv(0, v1).setColor(r, g, b, alpha).setLight(light);
    }
}

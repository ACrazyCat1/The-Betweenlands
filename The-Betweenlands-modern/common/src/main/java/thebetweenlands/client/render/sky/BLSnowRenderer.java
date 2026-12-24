package thebetweenlands.client.render.sky;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.lang.ref.WeakReference;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.levelgen.Heightmap;
import thebetweenlands.client.audio.ambience.AmbienceEnvironment;

public final class BLSnowRenderer {
    private static final ResourceLocation SNOW = ResourceLocation.withDefaultNamespace("textures/environment/snow.png");
    private final Random random = new Random();
    private WeakReference<ClientLevel> world = new WeakReference<>(null);
    private long ticks;
    private long previousTicks;
    private float strength;
    private float previousStrength;

    public void tick(ClientLevel level) {
        if (world.get() != level) {
            world = new WeakReference<>(level);
            strength = 0;
            ticks = 0;
        }
        previousStrength = strength;
        strength = AmbienceEnvironment.snowfall(level);
        previousTicks = ticks;
        ticks += 1 + (int) (strength * 2.3F);
        AmbienceEnvironment.tickSnowfall(level);
    }

    public void render(ClientLevel level, LightTexture light, float partialTick, double x, double y, double z) {
        float intensity = Mth.lerp(partialTick, previousStrength, strength);
        if (world.get() != level || intensity <= 0) return;
        float time = previousTicks + (ticks - previousTicks) * partialTick;
        int radius = Minecraft.useFancyGraphics() ? 10 : 5;
        light.turnOnLightLayer();
        RenderSystem.disableCull();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(true);
        try {
            RenderSystem.setShader(GameRenderer::getParticleShader);
            RenderSystem.setShaderTexture(0, SNOW);
            var buffer = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.PARTICLE);
            for (int dz = -radius; dz <= radius; dz++) {
                for (int dx = -radius; dx <= radius; dx++) {
                    if (dx == 0 && dz == 0) continue;
                    column(level, buffer, x, y, z, dx, dz, radius, time, intensity);
                }
            }
            var mesh = buffer.build();
            if (mesh != null) BufferUploader.drawWithShader(mesh);
        } finally {
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            light.turnOffLightLayer();
        }
    }

    private void column(ClientLevel level, BufferBuilder buffer, double x, double y, double z,
                        int dx, int dz, int radius, float time, float intensity) {
        int bx = Mth.floor(x) + dx;
        int bz = Mth.floor(z) + dz;
        int ground = level.getHeight(Heightmap.Types.MOTION_BLOCKING, bx, bz);
        int low = Math.max(ground, Mth.floor(y) - radius);
        int high = Mth.floor(y) + radius;
        if (low >= high) return;

        random.setSeed(bx * bx * 3121 + bx * 45238971 ^ bz * bz * 418711 + bz * 13761);
        float u = (float) (random.nextDouble() + time * 0.01D * (float) random.nextGaussian());
        float v = (float) (random.nextDouble() + time * (float) random.nextGaussian() * 0.001D) - (time % 512) / 512;
        float cx = (float) (bx + 0.5 - x);
        float cz = (float) (bz + 0.5 - z);
        float alpha = Mth.clamp((1 - (cx * cx + cz * cz) / (2 * radius * radius)) * intensity / 5, 0, 1);
        float half = 0.5F / Mth.sqrt(dx * dx + dz * dz);
        float ox = -dz * half;
        float oz = dx * half;
        int light = LevelRenderer.getLightColor(level, new BlockPos(bx, Math.max(ground, Mth.floor(y)), bz));
        light = (light * 3 + LightTexture.FULL_BRIGHT) / 4;
        float top = (float) (high - y);
        float bottom = (float) (low - y);
        float v0 = low * 0.25F + v;
        float v1 = high * 0.25F + v;
        buffer.addVertex(cx - ox, top, cz - oz).setUv(u, v0).setColor(1F, 1F, 1F, alpha).setLight(light);
        buffer.addVertex(cx + ox, top, cz + oz).setUv(u + 1, v0).setColor(1F, 1F, 1F, alpha).setLight(light);
        buffer.addVertex(cx + ox, bottom, cz + oz).setUv(u + 1, v1).setColor(1F, 1F, 1F, alpha).setLight(light);
        buffer.addVertex(cx - ox, bottom, cz - oz).setUv(u, v1).setColor(1F, 1F, 1F, alpha).setLight(light);
    }
}

package thebetweenlands.client.render.sky;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexBuffer;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import thebetweenlands.client.audio.ambience.AmbienceEnvironment;

final class AuroraRenderer {
    private static final ResourceLocation TEXTURE = BetweenlandsSkyEffects.ID.withPath("textures/sky/aurora.png");
    private static final Vector4f[][] GRADIENTS = {
            {new Vector4f(0, 1, 0, 0.01F), new Vector4f(0, 1, 0, 0.15F), new Vector4f(0, 1, 0.8F, 0.8F),
                    new Vector4f(0, 0.7F, 1, 0.15F), new Vector4f(0, 0.4F, 1, 0.01F)},
            {new Vector4f(1, 0, 0, 0.05F), new Vector4f(1, 0, 0, 0.2F), new Vector4f(1, 0, 0.5F, 0.5F),
                    new Vector4f(1, 0.2F, 0.5F, 0.8F), new Vector4f(1, 0, 0.5F, 0.5F), new Vector4f(0.8F, 0, 0.5F, 0.25F)},
            {new Vector4f(0, 1, 0, 0.05F), new Vector4f(0.5F, 1, 0, 0.15F), new Vector4f(1, 0.8F, 0, 0.7F),
                    new Vector4f(0.5F, 0.4F, 0, 0.15F), new Vector4f(1, 0.2F, 0, 0.05F)}
    };

    private final List<Band> bands = new ArrayList<>();
    private WeakReference<ClientLevel> world = new WeakReference<>(null);
    private VertexBuffer buffer;

    void tick(Minecraft client) {
        var level = client.level;
        if (world.get() != level) {
            bands.clear();
            world = new WeakReference<>(level);
        }
        if (level == null || client.player == null || !level.dimension().location().equals(BetweenlandsSkyEffects.ID)) return;
        update(level.random, client.player.position(), AmbienceEnvironment.auroraType(level));
    }

    void update(RandomSource random, Vec3 player, int type) {
        if (type >= 0) {
            double x = player.x + random.nextInt(160) - 80;
            double z = player.z + random.nextInt(160) - 80;
            double nearest = Double.POSITIVE_INFINITY;
            for (Band band : bands) {
                if (band.origin.distanceToSqr(player.x, band.origin.y, player.z) > 180 * 180) band.active = false;
                nearest = Math.min(nearest, band.origin.distanceToSqr(x, 260, z));
            }
            if (nearest > 150 * 150) {
                bands.add(new Band(new Vec3(x, 260 + random.nextInt(100), z), random.nextFloat() * 2 - 1,
                        random.nextFloat() * 2 - 1, 15 + random.nextInt(40), type));
            }
        } else {
            for (Band band : bands) band.active = false;
        }
        bands.removeIf(band -> !band.active && band.fade == 0);
        for (Band band : bands) {
            band.previousFade = band.fade;
            band.fade = band.active ? Math.min(500, band.fade + 1) : band.fade - 1;
        }
    }

    void render(ClientLevel level, Vec3 camera, float partialTick, Matrix4f view, Matrix4f projection, ShaderInstance shader) {
        if (bands.isEmpty() || world.get() != level || shader == null) return;
        float distance = Minecraft.getInstance().options.getEffectiveRenderDistance() * 16 - 10;
        long now = System.nanoTime();
        var vertices = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
        for (Band band : bands) band.emit(vertices, camera, distance, partialTick, now);

        if (buffer == null) buffer = new VertexBuffer(VertexBuffer.Usage.DYNAMIC);
        int texture = RenderSystem.getShaderTexture(0);
        RenderSystem.setShaderTexture(0, TEXTURE);
        RenderSystem.disableCull();
        RenderSystem.depthMask(false);
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
        try {
            buffer.bind();
            buffer.upload(vertices.buildOrThrow());
            buffer.drawWithShader(view, projection, shader);
        } finally {
            VertexBuffer.unbind();
            RenderSystem.setShaderTexture(0, texture);
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableBlend();
            RenderSystem.depthMask(true);
            RenderSystem.enableCull();
        }
    }

    void release() {
        bands.clear();
        if (buffer != null) {
            buffer.close();
            buffer = null;
        }
    }

    static final class Band {
        final Vec3 origin;
        final double dx;
        final double dz;
        final Vector4f[] gradient;
        final int[] tiles;
        final int noiseOffset;
        boolean active = true;
        int fade;
        int previousFade;

        Band(Vec3 origin, double dx, double dz, int length, int type) {
            this.origin = origin;
            double norm = Math.sqrt(dx * dx + dz * dz);
            this.dx = norm == 0 ? 1 : dx / norm;
            this.dz = norm == 0 ? 0 : dz / norm;
            gradient = GRADIENTS[type];
            var random = new Random((int) (origin.x + origin.y + origin.z) ^ (int) (origin.x * origin.y * origin.z));
            noiseOffset = random.nextInt(100);
            tiles = new int[length];
            for (int i = 0; i < length; i++) tiles[i] = (random.nextInt(5) + 1) % 5;
        }

        void emit(BufferBuilder out, Vec3 camera, float viewDistance, float partialTick, long now) {
            float alpha = Mth.lerp(partialTick, previousFade, fade) / 500;
            float turnTime = (float) (now / 7.0E9);
            float waveTime = (float) (now / 4.0E9);
            double dirX = dx;
            double dirZ = dz;
            float offset = noise(noiseOffset + waveTime) * 10;
            double x = origin.x - camera.x + dirZ * offset;
            double z = origin.z - camera.z - dirX * offset;
            float y = (float) (origin.y - camera.y);
            float opacity = 0;
            for (int i = 0; i < tiles.length; i++) {
                for (int step = 0; step < 5; step++) {
                    float t = i + step / 5F;
                    float next = i + (step + 1) / 5F;
                    dirX += noise(noiseOffset * 10 + 0.01F * (t + turnTime)) * 0.1F - 0.05F;
                    dirZ += noise(noiseOffset * 20 + 0.01F * ((t + turnTime) * 5)) * 0.1F - 0.05F;
                    double norm = Math.sqrt(dirX * dirX + dirZ * dirZ);
                    dirX /= norm;
                    dirZ /= norm;
                    offset = noise(noiseOffset + next * 2 + waveTime) * 10;
                    double nx = origin.x - camera.x + dirX * next * 15 + dirZ * offset;
                    double nz = origin.z - camera.z + dirZ * next * 15 - dirX * offset;
                    float nextOpacity = alpha * Math.min(1, Math.min(next, tiles.length - next));
                    double distance = Math.sqrt(nx * nx + nz * nz);
                    if (distance > viewDistance) nextOpacity *= 10 / (distance - viewDistance + 10);
                    float u = (tiles[i] + step / 5F) / 5F;
                    float nextU = (tiles[i] + (step + 1) / 5F) / 5F;
                    for (int g = 0; g < gradient.length - 1; g++) {
                        float bottom = (float) g / (gradient.length - 1);
                        float top = (float) (g + 1) / (gradient.length - 1);
                        // Both windings contribute to the original additive brightness with culling off.
                        vertex(out, x, y, z, u, top, gradient[g + 1], opacity);
                        vertex(out, nx, y, nz, nextU, top, gradient[g + 1], nextOpacity);
                        vertex(out, nx, y, nz, nextU, bottom, gradient[g], nextOpacity);
                        vertex(out, x, y, z, u, bottom, gradient[g], opacity);
                        vertex(out, x, y, z, u, top, gradient[g + 1], opacity);
                        vertex(out, x, y, z, u, bottom, gradient[g], opacity);
                        vertex(out, nx, y, nz, nextU, bottom, gradient[g], nextOpacity);
                        vertex(out, nx, y, nz, nextU, top, gradient[g + 1], nextOpacity);
                    }
                    x = nx;
                    z = nz;
                    opacity = nextOpacity;
                }
            }
        }

        private static void vertex(BufferBuilder out, double x, float y, double z, float u, float height,
                                   Vector4f color, float opacity) {
            out.addVertex((float) x, y + 25 * height, (float) z).setUv(u, 1 - height)
                    .setColor(color.x, color.y, color.z, color.w * opacity);
        }
    }

    private static float noise(float pos) {
        int i = (int) pos;
        float weight = (float) ((1 - Math.cos((float) ((pos - i) * Math.PI))) * 0.5);
        return gradient(i) * (1 - weight) + gradient(i + 1) * weight;
    }

    private static float gradient(int i) {
        return sample(i) / 2 + sample(i - 1) / 4 + sample(i + 1) / 4;
    }

    private static float sample(int i) {
        i = (i << 13) ^ i;
        return (float) (1.0 - ((i * (i * i * 15731 + 789221) + 1376312589) & 0x7fffffff) / 1073741824.0);
    }
}

package thebetweenlands.client.render.sky;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.ParticleStatus;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.WaterDropParticle;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

final class RainImpacts {
    private static final ResourceLocation RIPPLE = BetweenlandsSkyEffects.ID.withPath("textures/particle/water_ripple.png");
    private record Ripple(Vec3 point, float size, float r, float g, float b, int start) {}
    private final List<Ripple> ripples = new ArrayList<>();
    private WeakReference<ClientLevel> world = new WeakReference<>(null);
    private int ticks;
    private int soundCounter;

    void tick(ClientLevel level, BlockPos center) {
        if (world.get() != level) {
            world = new WeakReference<>(level);
            ripples.clear();
            soundCounter = 0;
        }
        ticks++;
        ripples.removeIf(ripple -> ticks - ripple.start >= 12);
        float strength = level.getRainLevel(1);
        if (!Minecraft.useFancyGraphics()) strength *= 0.5F;
        int count = (int) (50 * strength * strength);
        ParticleStatus status = Minecraft.getInstance().options.particles().get();
        if (status == ParticleStatus.DECREASED) count >>= 1;
        if (status == ParticleStatus.MINIMAL) return;

        var random = level.random;
        Vec3 sound = null;
        int hits = 0;
        for (int i = 0; i < count; i++) {
            BlockPos pos = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING, center.offset(
                    random.nextInt(10) - random.nextInt(10), 0, random.nextInt(10) - random.nextInt(10)));
            if (Math.abs(pos.getY() - center.getY()) > 10
                    || level.getBiome(pos).value().getPrecipitationAt(pos) != Biome.Precipitation.RAIN) continue;
            var below = pos.below();
            var state = level.getBlockState(below);
            if (state.isAir() || state.is(Blocks.MAGMA_BLOCK) || state.getFluidState().is(FluidTags.LAVA)) continue;
            var shape = state.getShape(level, below);
            if (shape.isEmpty() && state.getFluidState().isEmpty()) continue;
            AABB box = shape.isEmpty() ? new AABB(0, 0, 0, 1, 1, 1) : shape.bounds();
            float size = 0.025F + random.nextFloat() * 0.4F;
            if (size * 2 >= box.getXsize() || size * 2 >= box.getZsize()) continue;
            double x = below.getX() + box.minX + size + random.nextDouble() * (box.getXsize() - size * 2);
            double z = below.getZ() + box.minZ + size + random.nextDouble() * (box.getZsize() - size * 2);
            double y = below.getY() + box.maxY + 0.1F;
            int color = BiomeColors.getAverageWaterColor(level, pos);
            float r = (color >> 16 & 255) / 255F;
            float g = (color >> 8 & 255) / 255F;
            float b = (color & 255) / 255F;
            for (int j = 0; j < 4 + random.nextInt(6); j++) {
                var drop = new Drop(level, x, y, z);
                drop.setColor(r, g, Math.min(1, b + 0.075F));
                Minecraft.getInstance().particleEngine.add(drop);
            }
            Vec3 point = new Vec3(x, y, z);
            ripples.add(new Ripple(point, size, Math.min(1, r * 1.15F), Math.min(1, g * 1.15F),
                    Math.min(1, b * 1.15F), ticks));
            if (random.nextInt(++hits) == 0) sound = point;
        }
        if (sound != null && random.nextInt(3) < soundCounter++) {
            soundCounter = 0;
            boolean above = sound.y > center.getY() + 1
                    && level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING, center).getY() > center.getY();
            level.playLocalSound(sound.x, sound.y, sound.z, above ? SoundEvents.WEATHER_RAIN_ABOVE : SoundEvents.WEATHER_RAIN,
                    SoundSource.WEATHER, above ? 0.1F : 0.2F, above ? 0.5F : 1, false);
        }
    }

    boolean hasRipples() {
        return !ripples.isEmpty();
    }

    void render(ClientLevel level, double x, double y, double z) {
        if (!hasRipples() || world.get() != level) return;
        RenderSystem.setShaderTexture(0, RIPPLE);
        var buffer = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.PARTICLE);
        for (var ripple : ripples) {
            Vec3 point = ripple.point.subtract(x, y, z);
            float v = ((ticks - ripple.start) / 2) / 6F;
            int light = LevelRenderer.getLightColor(level, BlockPos.containing(ripple.point));
            for (int i = 0; i < 4; i++) {
                boolean left = i < 2;
                boolean front = i == 1 || i == 2;
                buffer.addVertex((float) point.x + (left ? -ripple.size : ripple.size), (float) point.y,
                                (float) point.z + (front ? ripple.size : -ripple.size))
                        .setUv(left ? 1 : 0, front ? v : v + 1F / 6F)
                        .setColor(ripple.r, ripple.g, ripple.b, 1F).setLight(light);
            }
        }
        BufferUploader.drawWithShader(buffer.buildOrThrow());
    }

    private static final class Drop extends WaterDropParticle {
        Drop(ClientLevel level, double x, double y, double z) {
            super(level, x, y, z);
            var id = BetweenlandsSkyEffects.ID.withPath("particle/rain_" + (1 + random.nextInt(4)));
            setSprite(Minecraft.getInstance().getModelManager().getAtlas(net.minecraft.world.inventory.InventoryMenu.BLOCK_ATLAS)
                    .getSprite(id));
        }

        @Override
        public ParticleRenderType getRenderType() {
            return ParticleRenderType.TERRAIN_SHEET;
        }
    }
}

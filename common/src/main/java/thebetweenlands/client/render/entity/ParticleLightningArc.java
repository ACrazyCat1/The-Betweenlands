package thebetweenlands.client.render.entity;

import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityBLLightningBolt;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.SoundRegistry;

final class ParticleLightningArc extends TextureSheetParticle {
    private final List<Arc> arcs = new ArrayList<>();
    private final boolean strike;
    private final int branches;
    private final float size;

    static void warn(EntityBLLightningBolt bolt) {
        var client = Minecraft.getInstance();
        var camera = client.getCameraEntity();
        if (camera == null || camera.distanceTo(bolt) >= 100) return;
        float distance = camera.distanceTo(bolt);
        var level = (ClientLevel) bolt.level();
        var random = level.random;
        var end = bolt.position().add(random.nextFloat() * 4 - 2,
                bolt.floating() ? random.nextFloat() * 4 - 2 : random.nextFloat() * 2,
                random.nextFloat() * 4 - 2);
        client.particleEngine.add(new ParticleLightningArc(level, bolt.position(), end, false, distance > 30));
        if (distance < 16) {
            level.playLocalSound(bolt.getX(), bolt.getY(), bolt.getZ(), SoundRegistry.ZAP, SoundSource.AMBIENT, 1, 1, false);
        }
    }

    static void strike(EntityBLLightningBolt bolt) {
        var level = (ClientLevel) bolt.level();
        var engine = Minecraft.getInstance().particleEngine;
        engine.add(new ParticleLightningArc(level, Vec3.atBottomCenterOf(bolt.start()), bolt.position(), true, false));
        if (bolt.floating()) {
            var ground = level.getHeightmapPos(Heightmap.Types.WORLD_SURFACE, bolt.blockPosition());
            engine.add(new ParticleLightningArc(level, bolt.position(), Vec3.atBottomCenterOf(ground), true, false));
        }
    }

    private ParticleLightningArc(ClientLevel level, Vec3 from, Vec3 to, boolean strike, boolean distant) {
        super(level, from.x, from.y, from.z);
        this.strike = strike;
        branches = strike ? 4 : distant ? 1 : 3;
        size = strike ? 0.8F : distant ? 0.1F : 0.04F;
        lifetime = strike ? 20 : 5;
        setBoundingBox(new AABB(from, to).inflate(4));
        setSprite(Minecraft.getInstance().getModelManager().getAtlas(InventoryMenu.BLOCK_ATLAS)
                .getSprite(BlockRegistry.id("particle/beam")));
        subdivide(null, 0, from, to.subtract(from), strike ? 15 : distant ? 2 : 3,
                strike ? 4 : 0.3F, strike ? 3 : distant ? 2 : 5, 1);
    }

    private static final class Arc {
        final Arc parent;
        final float fraction;
        final float width;
        final int depth;
        final int subdivisions;
        int splits;
        Vec3 from;
        Vec3 direction;

        Arc(Arc parent, float fraction, Vec3 from, Vec3 direction, int splits, int subdivisions, int depth, float width) {
            this.parent = parent;
            this.fraction = fraction;
            this.from = from;
            this.direction = direction;
            this.splits = splits;
            this.subdivisions = subdivisions;
            this.depth = depth;
            this.width = width;
        }
    }

    private Vec3 jitter(double scale) {
        return new Vec3(random.nextFloat() - 0.5F, random.nextFloat() - 0.5F, random.nextFloat() - 0.5F).scale(scale);
    }

    private void subdivide(Arc parent, float fraction, Vec3 from, Vec3 direction, int count,
                           float offset, int splits, float width) {
        int depth = parent == null ? 0 : parent.depth + 1;
        Vec3 point = from;
        for (int i = 1; i <= count; i++) {
            Vec3 next = from.add(direction.scale((float) i / count)).add(jitter(i == count ? 0 : offset));
            parent = new Arc(parent, i == 1 ? fraction : 1, point, next.subtract(point), splits, count, depth, width);
            arcs.add(parent);
            point = next;
        }
    }

    @Override
    public void tick() {
        if (age++ >= lifetime) {
            remove();
            return;
        }
        for (Arc arc : arcs) {
            if (arc.parent != null) arc.from = arc.parent.from.add(arc.parent.direction.scale(arc.fraction));
            double length = arc.direction.length() * (arc.depth > 0 ? 0.9F * arc.fraction : 1);
            arc.direction = arc.direction.add(jitter((arc.depth + 1) * 0.02F)).normalize().scale(length);
        }
        int iterations = Math.round(strike ? 0.1F + random.nextFloat() * 0.55F : 1 + random.nextFloat());
        for (int step = 0; step < iterations; step++) {
            int existing = arcs.size();
            for (int i = 0; i < existing; i++) {
                Arc arc = arcs.get(i);
                if (arc.splits <= 0) continue;
                int count = arc.splits / 2 + random.nextInt(arc.splits / 2 + 1);
                for (int j = 0; j < count; j++) {
                    arc.splits--;
                    float length = (float) arc.direction.length();
                    Vec3 direction = arc.direction.add(jitter(length * 0.5F)).normalize()
                            .scale(length * arc.subdivisions * (strike ? 0.1F : 0.25F));
                    float fraction = random.nextFloat();
                    subdivide(arc, fraction, arc.from.add(arc.direction.scale(fraction)), direction, branches,
                            length * (strike ? 0.8F : 0.1F) / 3, arc.splits / 2, arc.width * (strike ? 0.3F : 0.8F));
                }
            }
        }
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.TERRAIN_SHEET;
    }

    @Override
    public void render(VertexConsumer buffer, Camera camera, float partialTick) {
        float scale = (0.75F + 0.25F * Mth.sin((age + partialTick) * 0.8F)) * size
                * (1 - (age - 1 + partialTick) / lifetime);
        Vec3 look = new Vec3(camera.getLookVector());
        for (Arc arc : arcs) {
            Vec3 start = arc.from.subtract(camera.getPosition());
            Vec3 end = start.add(arc.direction);
            Vec3 side = look.cross(arc.direction).normalize();
            if (side.lengthSqr() < 1E-8) side = new Vec3(camera.getUpVector()).cross(arc.direction).normalize();
            beam(buffer, start, end, side.scale(scale * arc.width));
            beam(buffer, start, end, side.cross(arc.direction).normalize().scale(scale * arc.width));
        }
    }

    private void beam(VertexConsumer buffer, Vec3 start, Vec3 end, Vec3 offset) {
        vertex(buffer, end.add(offset), getU1(), getV0());
        vertex(buffer, end.subtract(offset), getU1(), getV1());
        vertex(buffer, start.subtract(offset), getU0(), getV1());
        vertex(buffer, start.add(offset), getU0(), getV0());
    }

    private static void vertex(VertexConsumer buffer, Vec3 pos, float u, float v) {
        buffer.addVertex((float) pos.x, (float) pos.y, (float) pos.z).setUv(u, v)
                .setColor(0.5F, 0.4F, 1, 0.9F).setLight(LightTexture.FULL_BRIGHT);
    }
}

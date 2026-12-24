package thebetweenlands.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.client.render.model.animation.MotionInput;
import thebetweenlands.common.registries.BlockRegistry;

/** Two perpendicular, camera-aligned ribbons, as in ParticleBeam.buildBeam. */
final class EntityBeam {
    private static final ResourceLocation CHAIN = BlockRegistry.id("textures/particle/chain_beam.png");
    private static final String[] DIRECTIONS = {"EastBeam", "WestBeam", "SouthBeam", "NorthBeam"};

    private EntityBeam() {}

    static void chains(MotionInput frame, Camera camera, PoseStack poses, MultiBufferSource buffers) {
        var vertices = buffers.getBuffer(RenderType.eyes(CHAIN));
        double height = frame.entity().getBbHeight() - 1;
        Vec3 center = new Vec3(0, height, 0);
        double endHeight = 2.5 + frame.value("Progress", 0) / 128;
        float scroll = frame.age() * 0.15F % 1;
        for (int i = 0; i < 4; i++) {
            float ticks = frame.value(DIRECTIONS[i], frame.age());
            int strength = (int) (255 * Mth.clamp(ticks / 15, 0, 1));
            if (strength == 0) continue;
            int color = 0xFF000000 | strength * 0x010101;
            int x = i == 0 ? 1 : i == 1 ? -1 : 0;
            int z = i == 2 ? 1 : i == 3 ? -1 : 0;
            Vec3 joint = center.add(x * 1.7, 0, z * 1.7);
            Vec3 end = new Vec3(x * 12, endHeight, z * 12);
            draw(camera, poses.last(), vertices, joint, center, 0.4F, scroll, 4, color);
            draw(camera, poses.last(), vertices, end, joint, 0.4F, scroll, 4, color);
        }
    }

    static void draw(Camera camera, PoseStack.Pose pose, VertexConsumer vertices, Vec3 start, Vec3 end,
                     float width, float scroll, float scale, int color) {
        Vec3 delta = end.subtract(start);
        if (delta.lengthSqr() < 1.0E-8) return;
        Vec3 side = delta.cross(new Vec3(camera.getLookVector())).normalize();
        if (side.lengthSqr() < 1.0E-8) {
            side = delta.cross(new Vec3(camera.getUpVector())).normalize();
        }
        Vec3 second = side.cross(delta).normalize();
        float u = scroll + (float) (delta.length() / (0.2 * scale));
        ribbon(pose, vertices, start, end, side.scale(width), scroll, u, color);
        ribbon(pose, vertices, start, end, second.scale(width), scroll, u, color);
    }

    private static void ribbon(PoseStack.Pose pose, VertexConsumer vertices, Vec3 start, Vec3 end,
                               Vec3 offset, float scroll, float u, int color) {
        vertex(pose, vertices, end.add(offset), u, 0, color);
        vertex(pose, vertices, end.subtract(offset), u, 1, color);
        vertex(pose, vertices, start.subtract(offset), scroll, 1, color);
        vertex(pose, vertices, start.add(offset), scroll, 0, color);
    }

    private static void vertex(PoseStack.Pose pose, VertexConsumer vertices, Vec3 point, float u, float v, int color) {
        vertices.addVertex(pose, (float) point.x, (float) point.y, (float) point.z).setColor(color).setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY).setLight(LightTexture.FULL_BRIGHT).setNormal(pose, 0, 1, 0);
    }
}

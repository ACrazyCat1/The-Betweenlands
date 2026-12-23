package thebetweenlands.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.texture.OverlayTexture;

final class EffectQuad {
    private EffectQuad() {}

    static void draw(PoseStack poses, VertexConsumer vertices, float radius, float u, float v, float height,
                     int light, int color) {
        vertex(poses.last(), vertices, -radius, -radius, 0, v + height, light, color);
        vertex(poses.last(), vertices, radius, -radius, u, v + height, light, color);
        vertex(poses.last(), vertices, radius, radius, u, v, light, color);
        vertex(poses.last(), vertices, -radius, radius, 0, v, light, color);
    }

    private static void vertex(PoseStack.Pose pose, VertexConsumer vertices, float x, float y, float u, float v, int light, int color) {
        vertices.addVertex(pose, x, y, 0).setColor(color).setUv(u, v).setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(light).setNormal(pose, 0, 0, 1);
    }
}

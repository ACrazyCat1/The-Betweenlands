package thebetweenlands.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import thebetweenlands.client.render.model.animation.MotionInput;

final class RenderFortressBossBlockade extends EntityRenderer<Entity> {
    private static final ResourceLocation SHIELD = ResourceLocation.withDefaultNamespace("textures/entity/creeper/creeper_armor.png");
    private static final float X = Mth.sqrt(3) / 2;

    RenderFortressBossBlockade(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(Entity entity) {
        return SHIELD;
    }

    @Override
    public void render(Entity entity, float yaw, float partial, PoseStack poses, MultiBufferSource buffers, int light) {
        if (!entity.isInvisible()) {
            MotionInput frame = MotionInput.of("fortress_boss_blockade", entity, partial);
            float radius = frame.value("TriangleSize", 1);
            poses.pushPose();
            poses.translate(0, 0.2, 0);
            poses.mulPose(Axis.YP.rotationDegrees(frame.age() + frame.value("Rotation", entity.getUUID().hashCode() % 360)));
            poses.scale(radius, 1, radius);
            float scroll = frame.age() * 0.01F % 1;
            var vertices = buffers.getBuffer(RenderType.energySwirl(SHIELD, scroll, scroll));
            for (int layer = 0; layer < 8; layer++) {
                float fraction = layer / 8F;
                float sin = 1 + Mth.sin(Mth.TWO_PI * fraction);
                float cos = Mth.cos(Mth.TWO_PI * fraction);
                float center = 2 * Mth.SQRT_OF_TWO;
                float u = 2 - 2 * sin;
                float v = center * (1 - cos);
                // Duplicate the last point to submit a triangle to the quad buffer.
                vertex(poses.last(), vertices, 0, 1, u, v);
                vertex(poses.last(), vertices, X, -0.5F, u + 2 * fraction * sin, v + center * 2 * fraction * cos);
                vertex(poses.last(), vertices, -X, -0.5F, u + 4 * fraction * sin, v);
                vertex(poses.last(), vertices, -X, -0.5F, u + 4 * fraction * sin, v);
            }
            var lines = buffers.getBuffer(RenderType.lines());
            edge(poses.last(), lines, 0, 1, X, -0.5F);
            edge(poses.last(), lines, X, -0.5F, -X, -0.5F);
            edge(poses.last(), lines, -X, -0.5F, 0, 1);
            poses.popPose();
        }
        super.render(entity, yaw, partial, poses, buffers, light);
    }

    private static void vertex(PoseStack.Pose pose, VertexConsumer vertices, float x, float z, float u, float v) {
        vertices.addVertex(pose, x, 0, z).setColor(0x808099FF).setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY).setLight(LightTexture.FULL_BRIGHT).setNormal(pose, 0, 1, 0);
    }

    private static void edge(PoseStack.Pose pose, VertexConsumer lines, float x, float z, float endX, float endZ) {
        lines.addVertex(pose, x, 0, z).setColor(0xFF80BFFF).setNormal(pose, endX - x, 0, endZ - z);
        lines.addVertex(pose, endX, 0, endZ).setColor(0xFF80BFFF).setNormal(pose, endX - x, 0, endZ - z);
    }
}

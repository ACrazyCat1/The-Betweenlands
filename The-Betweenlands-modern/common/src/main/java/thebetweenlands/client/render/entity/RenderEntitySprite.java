package thebetweenlands.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import thebetweenlands.common.registries.BlockRegistry;

/** Textured quads for projectiles and the static portion of effect renderers. */
final class RenderEntitySprite extends EntityRenderer<Entity> {
    private final ResourceLocation texture;
    private final float size;
    private final float frame;
    private final boolean horizontal;

    RenderEntitySprite(EntityRendererProvider.Context context, String id, String path, float size) {
        super(context);
        this.size = size;
        this.horizontal = id.endsWith("_ground_spawner") || id.equals("fortress_boss_blockade");
        this.texture = path.startsWith("minecraft:") ? ResourceLocation.parse(path)
                : BlockRegistry.id("textures/" + path + ".png");
        this.frame = switch (id) {
            case "angry_pebble", "silky_pebble" -> 1F / 3;
            case "glowing_goop", "false_xp" -> 0.25F;
            default -> 1F;
        };
    }

    @Override
    public ResourceLocation getTextureLocation(Entity entity) {
        return texture;
    }

    @Override
    public void render(Entity entity, float yaw, float partialTick, PoseStack poses, MultiBufferSource buffers, int light) {
        if (!entity.isInvisible()) {
            poses.pushPose();
            poses.translate(0, horizontal ? 0.01F : entity.getBbHeight() / 2, 0);
            poses.mulPose(horizontal ? Axis.XP.rotationDegrees(-90) : entityRenderDispatcher.cameraOrientation());
            poses.scale(size, size, size);
            var vertices = buffers.getBuffer(RenderType.entityTranslucent(texture));
            float u = texture.getPath().endsWith("experience_orb.png") ? 0.25F : 1;
            vertex(poses.last(), vertices, -0.5F, -0.5F, 0, frame, light);
            vertex(poses.last(), vertices, 0.5F, -0.5F, u, frame, light);
            vertex(poses.last(), vertices, 0.5F, 0.5F, u, 0, light);
            vertex(poses.last(), vertices, -0.5F, 0.5F, 0, 0, light);
            poses.popPose();
        }
        super.render(entity, yaw, partialTick, poses, buffers, light);
    }

    private static void vertex(PoseStack.Pose pose, VertexConsumer vertices, float x, float y, float u, float v, int light) {
        vertices.addVertex(pose, x, y, 0).setColor(-1).setUv(u, v).setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(light).setNormal(pose, 0, 0, 1);
    }
}

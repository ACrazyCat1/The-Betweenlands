package thebetweenlands.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.client.render.model.animation.MotionInput;
import thebetweenlands.common.entity.mobs.EntityVolatileSoul;
import thebetweenlands.common.registries.BlockRegistry;

/** Textured quads for projectiles and the static portion of effect renderers. */
final class RenderEntitySprite extends EntityRenderer<Entity> {
    private static final ResourceLocation TRAIL = BlockRegistry.id("textures/entity/volatile_soul_trail.png");
    private final ResourceLocation texture;
    private final String id;
    private final float size;
    private final float frame;
    private final boolean horizontal;

    RenderEntitySprite(EntityRendererProvider.Context context, String id, String path, float size) {
        super(context);
        this.id = id;
        this.size = size;
        this.horizontal = id.endsWith("_ground_spawner");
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
            if (id.equals("predator_arrow_guide") && guide(entity, partialTick, poses, buffers)) {
                super.render(entity, yaw, partialTick, poses, buffers, light);
                return;
            }
            if (id.equals("volatile_soul")) {
                trail((EntityVolatileSoul) entity, partialTick, poses, buffers);
                light = LightTexture.FULL_BRIGHT;
            }
            poses.pushPose();
            float scale = size;
            float y = horizontal ? 0.01F : entity.getBbHeight() / 2;
            if (id.equals("bubbler_crab_bubble")) {
                MotionInput frame = MotionInput.of(id, entity, partialTick);
                float swell = frame.value("Swell", frame.flag("Impacted") ? frame.age() : 0);
                scale = 1 + Mth.clamp(swell, 0, 120) * 0.0065F;
                y = scale * 0.25F - 0.05F;
            } else if (id.equals("pyrad_flame")) {
                y = 0;
            }
            poses.translate(0, y, 0);
            poses.mulPose(horizontal ? Axis.XP.rotationDegrees(-90) : entityRenderDispatcher.cameraOrientation());
            poses.scale(scale, scale, scale);
            if (id.equals("bubbler_crab_bubble")) poses.translate(0, 0.25F, 0);
            float age = entity.tickCount + partialTick;
            float u = 1;
            int color = -1;
            int index = 0;

            switch (id) {
                case "angry_pebble", "silky_pebble" -> {
                    int tick = entity.tickCount % 45;
                    index = tick < 41 ? 0 : tick == 43 ? 2 : 1;
                }
                case "glowing_goop" -> index = 3 - Math.abs(3 - entity.tickCount / 4 % 6);
                case "false_xp" -> {
                    u = 0.25F;
                    float phase = age / 2;
                    int red = (int) ((Mth.sin(phase) + 1) * 127.5F);
                    int blue = (int) ((Mth.sin(phase + 4.1887903F) + 1) * 12.75F);
                    color = 0x8000FF00 | red << 16 | blue;
                }
            }
            EffectQuad.draw(poses, buffers.getBuffer(RenderType.entityTranslucent(texture)), 0.5F, u, index * frame, frame, light, color);
            poses.popPose();
        }
        super.render(entity, yaw, partialTick, poses, buffers, light);
    }

    private boolean guide(Entity entity, float partial, PoseStack poses, MultiBufferSource buffers) {
        var channels = MotionInput.channels(entity);
        if (!channels.contains("TargetId", 99)) return false;
        Entity target = entity.level().getEntity(channels.getInt("TargetId"));
        if (target == null || target == entity) return false;
        Vec3 end = target.getEyePosition(partial).subtract(entity.getPosition(partial));
        EntityBeam.draw(entityRenderDispatcher.camera, poses.last(), buffers.getBuffer(RenderType.eyes(texture)),
                end, Vec3.ZERO, 0.05F, 0, 2, 0xFF23506E);
        return true;
    }

    private void trail(EntityVolatileSoul entity, float partial, PoseStack poses, MultiBufferSource buffers) {
        var points = entity.trail();
        if (points.size() < 2) return;
        var vertices = buffers.getBuffer(RenderType.eyes(TRAIL));
        Vec3 origin = entity.getPosition(partial);
        Vec3 previous = null;
        int step = 0;
        for (Vec3 point : points) {
            if (previous != null) {
                for (int i = 0; i < 10; i++) {
                    Vec3 offset = previous.lerp(point, i / 10.0).subtract(origin);
                    int value = 255 - 255 * step++ / (points.size() * 10);
                    poses.pushPose();
                    poses.translate(offset.x, offset.y, offset.z);
                    poses.mulPose(entityRenderDispatcher.cameraOrientation());
                    EffectQuad.draw(poses, vertices, 0.08F, 1, 0, 1, LightTexture.FULL_BRIGHT,
                            0xFF000000 | value * 0x010101);
                    poses.popPose();
                }
            }
            previous = point;
        }
    }
}

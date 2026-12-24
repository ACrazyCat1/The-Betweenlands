package thebetweenlands.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.capability.recruitment.RecruitmentData;
import thebetweenlands.common.registries.BlockRegistry;

public final class RecruitmentRenderer {
    private static final ResourceLocation OVERLAY = BlockRegistry.id("textures/entity/ring_of_recruitment_overlay.png");

    private RecruitmentRenderer() {}

    @FunctionalInterface
    public interface Draw {
        void render(PoseStack poses, VertexConsumer vertices, int light, int overlay, int color);
    }

    private static int color(float age, float alpha) {
        float red = (Mth.cos(age * 0.1F) + 1) * 0.3F;
        return (int) (alpha * 255) << 24 | (int) (red * 255) << 16
                | (int) (Math.min(1, 1.25F - red) * 255) << 8 | 255;
    }

    public static void overlay(LivingEntity entity, float partial, PoseStack poses, MultiBufferSource buffers, Draw draw) {
        if (!(entity instanceof Mob) || !RecruitmentData.of(entity).betweenlands$recruitment().hasUUID("puppeteer")) return;
        float age = entity.tickCount + partial;
        float alpha = 0.05F * (Mth.sin(age / 30) + 1) + 0.08F;
        draw.render(poses, buffers.getBuffer(RenderType.energySwirl(OVERLAY, age / 40 % 1, 0)),
                LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, color(age, alpha));
    }

    public static void render(Entity entity, float partial, PoseStack poses, MultiBufferSource buffers) {
        if (entity instanceof Player player) {
            shield(player, partial, poses, buffers, false);
            return;
        }
        if (!(entity instanceof Mob mob)) return;
        var data = RecruitmentData.of(mob).betweenlands$recruitment();
        if (!data.hasUUID("puppeteer")) return;
        Player owner = mob.level().getPlayerByUUID(data.getUUID("puppeteer"));
        if (owner == null) return;
        float alpha = 0.25F;
        if (data.getBoolean("guard") || data.getBoolean("stay")) {
            alpha *= 1 - Math.max(0, mob.distanceTo(owner) - 3) / 3;
            if (alpha <= 0) return;
        }
        float age = mob.tickCount + partial;
        int tint = color(age, alpha * ((Mth.sin(age / 30) + 1) * 0.25F + 0.3F));
        Vec3 start = new Vec3(0, mob.getBbHeight() / 2, 0);
        Vec3 end = owner.getPosition(partial).subtract(mob.getPosition(partial)).add(0, owner.getBbHeight() / 2, 0);
        Vec3 camera = Minecraft.getInstance().gameRenderer.getMainCamera().getPosition().subtract(mob.getPosition(partial));
        Vec3 side = end.subtract(start).cross(camera.subtract(start)).normalize();
        var vertices = buffers.getBuffer(RenderType.entityTranslucentEmissive(OVERLAY));
        int steps = Minecraft.useFancyGraphics() ? 8 : 4;
        Vec3 previous = start;
        for (int i = 1; i <= steps; i++) {
            float t = (float) i / steps;
            double magnitude = (1 - Math.abs(2 * t - 1)) * 0.15;
            double phase = 4 * t + age / 5;
            double x = Math.cos(phase) * magnitude;
            Vec3 next = start.lerp(end, t).add(x, -x, Math.sin(phase) * magnitude);
            Vec3 width = side.scale(0.04 - 0.03 * t);
            Vec3 oldWidth = side.scale(0.04 - 0.03 * (i - 1) / steps);
            float u = age / 40 + 4 * t;
            vertex(poses, vertices, previous.add(oldWidth), u - 4F / steps, 0, tint);
            vertex(poses, vertices, previous.subtract(oldWidth), u - 4F / steps, 1, tint);
            vertex(poses, vertices, next.subtract(width), u, 1, tint);
            vertex(poses, vertices, next.add(width), u, 0, tint);
            previous = next;
        }
    }

    private static void vertex(PoseStack poses, VertexConsumer vertices, Vec3 point, float u, float v, int color) {
        vertices.addVertex(poses.last(), (float) point.x, (float) point.y, (float) point.z).setColor(color)
                .setUv(u, v).setOverlay(OverlayTexture.NO_OVERLAY).setLight(LightTexture.FULL_BRIGHT)
                .setNormal(poses.last(), 0, 1, 0);
    }

    public static void shield(Player player, float partial, PoseStack poses, MultiBufferSource buffers, boolean firstPerson) {
        var data = RecruitmentData.of(player).betweenlands$recruitment();
        int faces = data.getInt("faces");
        if (faces == 0) return;
        float rotation = data.getInt("rotation") + (player.level().getGameTime() - data.getLong("time")) - 1 + partial;
        float alpha = firstPerson ? 0.4F : player.isShiftKeyDown() ? 1 : 0.15F;
        RenderEntityModel.drawShield(poses, buffers, faces, rotation * 0.5F, 0, player.tickCount + partial,
                0.15, (int) (alpha * 255) << 24 | 0x8099FF, firstPerson);
    }
}

package thebetweenlands.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.world.entity.player.Player;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.client.render.entity.RecruitmentRenderer;
import thebetweenlands.client.render.sky.BloodSkyRenderer;
import thebetweenlands.common.capability.recruitment.RecruitmentData;

@Mixin(net.minecraft.client.renderer.LevelRenderer.class)
abstract class UtilityRenderMixin {
    @Inject(method = "renderLevel", at = @At("RETURN"))
    private void betweenlands$updateUtilities(DeltaTracker ticks, boolean outline, Camera camera,
            GameRenderer renderer, LightTexture light, Matrix4f view, Matrix4f projection, CallbackInfo ci) {
        if (!camera.isDetached() && camera.getEntity() instanceof Player player
                && RecruitmentData.of(player).betweenlands$recruitment().getInt("faces") != 0) {
            float partial = ticks.getGameTimeDeltaPartialTick(false);
            var offset = player.getPosition(partial).subtract(camera.getPosition());
            var poses = new PoseStack();
            poses.mulPose(view);
            poses.translate(offset.x, offset.y, offset.z);
            var buffers = Minecraft.getInstance().renderBuffers().bufferSource();
            RecruitmentRenderer.shield(player, partial, poses, buffers, true);
            buffers.endLastBatch();
        }
        thebetweenlands.util.RenderUtils.onRenderTick();
        thebetweenlands.util.GLUProjection.capture(view, projection);
        BloodSkyRenderer.render(view, projection, ticks.getGameTimeDeltaPartialTick(false));
    }
}

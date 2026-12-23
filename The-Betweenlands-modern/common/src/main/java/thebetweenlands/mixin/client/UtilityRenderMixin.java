package thebetweenlands.mixin.client;

import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LightTexture;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(net.minecraft.client.renderer.LevelRenderer.class)
abstract class UtilityRenderMixin {
    @Inject(method = "renderLevel", at = @At("RETURN"))
    private void betweenlands$updateUtilities(DeltaTracker ticks, boolean outline, Camera camera,
            GameRenderer renderer, LightTexture light, Matrix4f view, Matrix4f projection, CallbackInfo ci) {
        thebetweenlands.util.RenderUtils.onRenderTick();
        thebetweenlands.util.GLUProjection.capture(view, projection);
    }
}

package thebetweenlands.mixin.client;

import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.client.render.sky.BLRainRenderer;
import thebetweenlands.common.world.event.BLEnvironmentEventRegistry;

@Mixin(LevelRenderer.class)
public abstract class HeavyRainRendererMixin {
    @Unique
    private final BLRainRenderer betweenlands$rain = new BLRainRenderer();

    @Inject(method = "renderSnowAndRain", at = @At("HEAD"), cancellable = true)
    private void betweenlands$renderRain(LightTexture light, float partialTick, double x, double y, double z,
                                          CallbackInfo callback) {
        var level = Minecraft.getInstance().level;
        if (level != null && BLEnvironmentEventRegistry.isBetweenlands(level)) {
            betweenlands$rain.render(level, light, partialTick, x, y, z);
            callback.cancel();
        }
    }

    @Inject(method = "tickRain", at = @At("HEAD"), cancellable = true)
    private void betweenlands$tickRain(Camera camera, CallbackInfo callback) {
        var level = Minecraft.getInstance().level;
        if (level != null && BLEnvironmentEventRegistry.isBetweenlands(level)) {
            betweenlands$rain.tick(level, camera.getBlockPosition());
            callback.cancel();
        }
    }
}

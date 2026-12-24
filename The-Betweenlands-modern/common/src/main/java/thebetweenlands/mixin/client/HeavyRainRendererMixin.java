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
import thebetweenlands.client.audio.ambience.AmbienceEnvironment;
import thebetweenlands.client.render.sky.BLRainRenderer;
import thebetweenlands.client.render.sky.BLSnowRenderer;
import thebetweenlands.common.world.event.BLEnvironmentEventRegistry;

@Mixin(LevelRenderer.class)
public abstract class HeavyRainRendererMixin {
    @Unique
    private final BLRainRenderer betweenlands$rain = new BLRainRenderer();

    @Unique
    private final BLSnowRenderer betweenlands$snow = new BLSnowRenderer();

    @Inject(method = "renderSnowAndRain", at = @At("HEAD"), cancellable = true)
    private void betweenlands$renderRain(LightTexture light, float partialTick, double x, double y, double z,
                                          CallbackInfo callback) {
        var level = Minecraft.getInstance().level;
        if (level != null && BLEnvironmentEventRegistry.isBetweenlands(level)) {
            if (AmbienceEnvironment.snowfall(level) > 0) {
                betweenlands$snow.render(level, light, partialTick, x, y, z);
            } else {
                betweenlands$rain.render(level, light, partialTick, x, y, z);
            }
            callback.cancel();
        }
    }

    @Inject(method = "tickRain", at = @At("HEAD"), cancellable = true)
    private void betweenlands$tickRain(Camera camera, CallbackInfo callback) {
        var level = Minecraft.getInstance().level;
        if (level != null && BLEnvironmentEventRegistry.isBetweenlands(level)) {
            betweenlands$snow.tick(level);
            betweenlands$rain.tick(level, camera.getBlockPosition());
            callback.cancel();
        }
    }
}

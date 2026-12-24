package thebetweenlands.mixin.client;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.client.render.fog.BetweenlandsFog;
import thebetweenlands.client.render.fog.SwampWaterFog;

@Mixin(FogRenderer.class)
public abstract class BetweenlandsFogRendererMixin {
    @Shadow private static float fogRed;
    @Shadow private static float fogGreen;
    @Shadow private static float fogBlue;

    @Inject(method = "setupColor", at = @At("RETURN"))
    private static void betweenlandsColor(Camera camera, float partialTick, ClientLevel level, int renderDistance,
                                         float worldDarkening, CallbackInfo callback) {
        if (SwampWaterFog.isSubmerged(camera, level)) {
            var color = SwampWaterFog.color(level, camera.getBlockPosition());
            fogRed = (float) color.x;
            fogGreen = (float) color.y;
            fogBlue = (float) color.z;
            RenderSystem.clearColor(fogRed, fogGreen, fogBlue, 0.0F);
            return;
        }
        BetweenlandsFog.Fog fog = BetweenlandsFog.sample(camera, partialTick);
        if (fog != null) {
            fogRed = fog.red();
            fogGreen = fog.green();
            fogBlue = fog.blue();
            RenderSystem.clearColor(fogRed, fogGreen, fogBlue, 0.0F);
        }
    }

    @Inject(method = "setupFog", at = @At("RETURN"))
    private static void betweenlandsDistances(Camera camera, FogRenderer.FogMode mode, float renderDistance,
                                             boolean foggy, float partialTick, CallbackInfo callback) {
        SwampWaterFog.setShaderDensity(0.0F);
        BetweenlandsFog.setLinearShaderActive(false);
        if (mode == FogRenderer.FogMode.FOG_TERRAIN) {
            if (SwampWaterFog.isSubmerged(camera, Minecraft.getInstance().level)) {
                SwampWaterFog.setShaderDensity(SwampWaterFog.density(camera));
                return;
            }
            BetweenlandsFog.Fog fog = BetweenlandsFog.sample(camera, partialTick);
            if (fog != null) {
                RenderSystem.setShaderFogStart(fog.start());
                RenderSystem.setShaderFogEnd(fog.end());
                BetweenlandsFog.setLinearShaderActive(true);
            }
        }
    }
}

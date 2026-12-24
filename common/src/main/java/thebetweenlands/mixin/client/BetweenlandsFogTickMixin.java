package thebetweenlands.mixin.client;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.client.render.fog.BetweenlandsFog;
import thebetweenlands.client.render.sky.BetweenlandsSkyRenderer;
import thebetweenlands.client.render.sky.BloodSkyRenderer;

@Mixin(Minecraft.class)
public abstract class BetweenlandsFogTickMixin {
    // The legacy handler received both phases of the client tick.
    @Inject(method = "tick", at = {@At("HEAD"), @At("RETURN")})
    private void betweenlandsFogTick(CallbackInfo callback) {
        BetweenlandsFog.tick((Minecraft) (Object) this);
    }

    @Inject(method = "tick", at = @At("RETURN"))
    private void betweenlandsSkyTick(CallbackInfo callback) {
        if (((Minecraft) (Object) this).level != null) {
            BetweenlandsSkyRenderer.tick();
            if (!((Minecraft) (Object) this).isPaused()) {
                BetweenlandsFog.tickFade();
                BloodSkyRenderer.tick(((Minecraft) (Object) this).level);
            }
        }
    }
}

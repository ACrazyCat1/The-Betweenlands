package thebetweenlands.mixin.client;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.client.audio.ambience.AmbienceManager;

@Mixin(Minecraft.class)
public abstract class AmbienceTickMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void betweenlands$tickAmbience(CallbackInfo callback) {
        AmbienceManager.INSTANCE.tick((Minecraft) (Object) this);
    }
}

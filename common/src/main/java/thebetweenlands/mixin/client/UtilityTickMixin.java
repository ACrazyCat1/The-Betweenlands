package thebetweenlands.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(net.minecraft.client.Minecraft.class)
abstract class UtilityTickMixin {
    @Inject(method = "tick", at = @At("RETURN"))
    private void betweenlands$updateUtilities(CallbackInfo ci) {
        thebetweenlands.util.RenderUtils.onClientTick();
    }
}

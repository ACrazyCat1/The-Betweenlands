package thebetweenlands.mixin;

import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thebetweenlands.common.world.event.BLEnvironmentEventRegistry;

@Mixin(Level.class)
public abstract class HeavyRainLevelMixin {
    // Vanilla weather broadcasts can reach players in other dimensions.
    @Inject(method = "getThunderLevel", at = @At("HEAD"), cancellable = true)
    private void betweenlands$thunder(float partialTick, CallbackInfoReturnable<Float> callback) {
        if (BLEnvironmentEventRegistry.isBetweenlands((Level) (Object) this)) {
            callback.setReturnValue(0.0F);
        }
    }
}

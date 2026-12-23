package thebetweenlands.mixin.client;

import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thebetweenlands.client.audio.ambience.AmbienceEnvironment;
import thebetweenlands.common.world.event.BLEnvironmentEventRegistry;
import thebetweenlands.common.world.event.EventThunderstorm;

@Mixin(Level.class)
public abstract class HeavyRainClientMixin {
    // Mirror vanilla's thunder multiplier without accepting Overworld weather packets.
    @Inject(method = "getThunderLevel", at = @At("HEAD"), cancellable = true)
    private void betweenlands$thunder(float partialTick, CallbackInfoReturnable<Float> callback) {
        Level level = (Level) (Object) this;
        if (level.isClientSide && BLEnvironmentEventRegistry.isBetweenlands(level)) {
            callback.setReturnValue(AmbienceEnvironment.isActive(level, EventThunderstorm.ID)
                    ? AmbienceEnvironment.rain(level) : 0.0F);
        }
    }

    @Inject(method = "getRainLevel", at = @At("HEAD"), cancellable = true)
    private void betweenlands$rain(float partialTick, CallbackInfoReturnable<Float> callback) {
        Level level = (Level) (Object) this;
        if (level.isClientSide && BLEnvironmentEventRegistry.isBetweenlands(level)) {
            callback.setReturnValue(AmbienceEnvironment.rain(level));
        }
    }
}

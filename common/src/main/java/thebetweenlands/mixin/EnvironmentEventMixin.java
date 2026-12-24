package thebetweenlands.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.common.world.event.BLEnvironmentEventRegistry;

@Mixin(ServerLevel.class)
public abstract class EnvironmentEventMixin {
    @Inject(method = "advanceWeatherCycle", at = @At("HEAD"), cancellable = true)
    private void betweenlands$localWeather(CallbackInfo callback) {
        if (BLEnvironmentEventRegistry.isBetweenlands((ServerLevel) (Object) this)) {
            callback.cancel();
        }
    }

    @Inject(method = "tickChunk", at = @At("HEAD"))
    private void betweenlands$rainPuddles(LevelChunk chunk, int randomTickSpeed, CallbackInfo callback) {
        BLEnvironmentEventRegistry.tickChunk((ServerLevel) (Object) this, chunk);
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void betweenlands$tickEnvironmentEvents(CallbackInfo callback) {
        BLEnvironmentEventRegistry.tick((ServerLevel) (Object) this);
    }
}

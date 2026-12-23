package thebetweenlands.mixin;

import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.common.world.event.BLEnvironmentEventRegistry;

@Mixin(ServerLevel.class)
public abstract class EnvironmentEventMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void betweenlands$tickEnvironmentEvents(CallbackInfo callback) {
        BLEnvironmentEventRegistry.tick((ServerLevel) (Object) this);
    }
}

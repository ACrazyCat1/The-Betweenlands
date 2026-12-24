package thebetweenlands.mixin;

import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.common.world.event.BLEnvironmentEventRegistry;
import thebetweenlands.common.world.storage.location.AmbienceLocations;
import thebetweenlands.common.world.storage.location.AmbienceSnapshot;

@Mixin(ServerPlayer.class)
public abstract class AmbienceLocationSyncMixin {
    @Unique
    private AmbienceSnapshot betweenlands$lastAmbienceSnapshot;

    @Inject(method = "tick", at = @At("TAIL"))
    private void betweenlands$syncAmbienceLocations(CallbackInfo callback) {
        ServerPlayer player = (ServerPlayer) (Object) this;
        var last = betweenlands$lastAmbienceSnapshot;
        if (last != null && last.dimension().equals(player.level().dimension().location())
                && player.tickCount % 10 != 0
                && last.weather() == BLEnvironmentEventRegistry.weather(player.serverLevel())
                && last.snowTarget() == BLEnvironmentEventRegistry.snowTarget(player.serverLevel())) {
            return;
        }
        var snapshot = AmbienceLocations.nearby(player);
        if (!snapshot.equals(last)) {
            snapshot.sendTo(player);
            betweenlands$lastAmbienceSnapshot = snapshot;
        }
    }
}

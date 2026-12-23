package thebetweenlands.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerPlayerGameMode;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thebetweenlands.common.world.storage.location.LocationGuarded;

@Mixin(ServerPlayerGameMode.class)
public abstract class LocationGuardedMixin {
    @Shadow @Final protected ServerPlayer player;

    @Inject(method = "destroyBlock", at = @At("HEAD"), cancellable = true)
    private void betweenlands$protectTower(BlockPos pos, CallbackInfoReturnable<Boolean> result) {
        if (!player.isCreative() && LocationGuarded.isLocationGuarded(player.level(), pos)) result.setReturnValue(false);
    }
}

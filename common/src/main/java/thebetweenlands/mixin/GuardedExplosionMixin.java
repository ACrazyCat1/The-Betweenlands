package thebetweenlands.mixin;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.common.world.storage.location.LocationGuarded;

@Mixin(Explosion.class)
abstract class GuardedExplosionMixin {
    @Shadow @Final private Level level;
    @Shadow public abstract List<BlockPos> getToBlow();

    @Inject(method = "finalizeExplosion", at = @At("HEAD"))
    private void betweenlands$guardedBlocks(boolean particles, CallbackInfo callback) {
        if (!level.isClientSide) getToBlow().removeIf(pos -> LocationGuarded.isLocationGuarded(level, pos));
    }
}

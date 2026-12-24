package thebetweenlands.mixin;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.common.capability.PlayerScent;
import thebetweenlands.common.capability.decay.DecayStats;

@Mixin(ServerPlayer.class)
public abstract class PlayerScentRestoreMixin {
    @Inject(method = "restoreFrom", at = @At("TAIL"))
    private void betweenlands$copyScent(ServerPlayer oldPlayer, boolean alive, CallbackInfo callback) {
        if (!alive) return;
        var tag = new CompoundTag();
        PlayerScent.of(oldPlayer).save(tag);
        PlayerScent.of((ServerPlayer) (Object) this).load(tag);
        var decay = new CompoundTag();
        DecayStats.of(oldPlayer).save(decay);
        DecayStats.of((ServerPlayer) (Object) this).load(decay);
    }
}

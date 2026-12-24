package thebetweenlands.mixin;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.common.capability.decay.DecayStats;

@Mixin(Player.class)
public abstract class PlayerDecayMixin implements DecayStats.Holder {
    @Unique private final DecayStats betweenlands$decay = new DecayStats();

    // -1 hides the bar when server rules disable decay.
    @Unique private static final EntityDataAccessor<Integer> BETWEENLANDS_DECAY =
            SynchedEntityData.defineId(Player.class, EntityDataSerializers.INT);

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void betweenlands$defineDecay(SynchedEntityData.Builder builder, CallbackInfo ci) {
        builder.define(BETWEENLANDS_DECAY, -1);
    }

    @Override
    public DecayStats betweenlands$decay() {
        Player player = (Player) (Object) this;
        if (player.level().isClientSide) betweenlands$decay.setLevel(player.getEntityData().get(BETWEENLANDS_DECAY), -1);
        return betweenlands$decay;
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void betweenlands$tickDecay(CallbackInfo ci) {
        Player player = (Player) (Object) this;
        if (!player.level().isClientSide) {
            betweenlands$decay.tick(player);
            player.getEntityData().set(BETWEENLANDS_DECAY, DecayStats.isDecayEnabled(player) ? betweenlands$decay.level() : -1);
        }
    }

    @Inject(method = "actuallyHurt", at = @At("HEAD"))
    private void betweenlands$hurtDecay(CallbackInfo ci) {
        Player player = (Player) (Object) this;
        if (!player.level().isClientSide) betweenlands$decay.hurt(player);
    }

    @Inject(method = "getFlyingSpeed", at = @At("RETURN"), cancellable = true)
    private void betweenlands$airControl(CallbackInfoReturnable<Float> ci) {
        int decay = betweenlands$decay().level();
        if (decay >= 13) ci.setReturnValue(decay >= 16 ? 0.001F : 0.002F);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void betweenlands$saveDecay(CompoundTag tag, CallbackInfo ci) {
        CompoundTag stats = new CompoundTag();
        betweenlands$decay.save(stats);
        tag.put("BetweenlandsDecay", stats);
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void betweenlands$loadDecay(CompoundTag tag, CallbackInfo ci) {
        betweenlands$decay.load(tag.getCompound("BetweenlandsDecay"));
    }
}

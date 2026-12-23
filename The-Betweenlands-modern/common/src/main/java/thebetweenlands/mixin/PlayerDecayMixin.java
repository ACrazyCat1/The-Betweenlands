package thebetweenlands.mixin;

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

    @Override
    public DecayStats betweenlands$decay() {
        return betweenlands$decay;
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void betweenlands$tickDecay(CallbackInfo ci) {
        Player player = (Player) (Object) this;
        if (!player.level().isClientSide) betweenlands$decay.tick(player);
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

package thebetweenlands.mixin;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.common.capability.PlayerScent;

@Mixin(Player.class)
public abstract class PlayerScentMixin implements PlayerScent.Holder {
    @Unique private final PlayerScent betweenlands$scent = new PlayerScent();

    @Override
    public PlayerScent betweenlands$scent() {
        return betweenlands$scent;
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void betweenlands$writeScent(CompoundTag tag, CallbackInfo callback) {
        betweenlands$scent.save(tag);
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void betweenlands$readScent(CompoundTag tag, CallbackInfo callback) {
        betweenlands$scent.load(tag);
    }
}

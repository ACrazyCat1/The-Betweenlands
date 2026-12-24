package thebetweenlands.mixin;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.common.capability.mud_walker.MudWalkerCapability;

@Mixin(Player.class)
abstract class MudWalkerMixin implements MudWalkerCapability {
    @Unique private static final EntityDataAccessor<Long> BETWEENLANDS_MUD_WALKER =
            SynchedEntityData.defineId(Player.class, EntityDataSerializers.LONG);

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void betweenlands$defineMudWalker(SynchedEntityData.Builder builder, CallbackInfo callback) {
        builder.define(BETWEENLANDS_MUD_WALKER, -1L);
    }

    @Override public long betweenlands$mudWalkerUntil() {
        return ((Player) (Object) this).getEntityData().get(BETWEENLANDS_MUD_WALKER);
    }

    @Override public void betweenlands$setMudWalkerUntil(long time) {
        ((Player) (Object) this).getEntityData().set(BETWEENLANDS_MUD_WALKER, time);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void betweenlands$saveMudWalker(CompoundTag tag, CallbackInfo callback) {
        CompoundTag data = new CompoundTag();
        data.putLong("reductionTime", betweenlands$mudWalkerUntil());
        tag.put("thebetweenlands:mud_walker", data);
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void betweenlands$loadMudWalker(CompoundTag tag, CallbackInfo callback) {
        var data = tag.getCompound("thebetweenlands:mud_walker");
        betweenlands$setMudWalkerUntil(data.contains("reductionTime") ? data.getLong("reductionTime") : -1L);
    }
}

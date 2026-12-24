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
import thebetweenlands.common.capability.swarmed.SwarmedCapability;

@Mixin(Player.class)
abstract class SwarmedPlayerMixin implements SwarmedCapability.Holder {
    @Unique private static final EntityDataAccessor<Float> BETWEENLANDS_SWARM =
            SynchedEntityData.defineId(Player.class, EntityDataSerializers.FLOAT);
    @Unique private static final EntityDataAccessor<Integer> BETWEENLANDS_SWARM_HURT =
            SynchedEntityData.defineId(Player.class, EntityDataSerializers.INT);
    @Unique private final SwarmedCapability betweenlands$exposure = new SwarmedCapability();

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void betweenlands$defineSwarm(SynchedEntityData.Builder builder, CallbackInfo callback) {
        builder.define(BETWEENLANDS_SWARM, 0F);
        builder.define(BETWEENLANDS_SWARM_HURT, 0);
    }

    @Override
    public SwarmedCapability betweenlands$swarm() {
        var player = (Player) (Object) this;
        if (player.level().isClientSide) {
            var data = player.getEntityData();
            betweenlands$exposure.update(data.get(BETWEENLANDS_SWARM), data.get(BETWEENLANDS_SWARM_HURT));
        }
        return betweenlands$exposure;
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void betweenlands$tickSwarm(CallbackInfo callback) {
        var player = (Player) (Object) this;
        if (player.level().isClientSide) return;
        betweenlands$exposure.tick(player);
        player.getEntityData().set(BETWEENLANDS_SWARM, betweenlands$exposure.strength());
        player.getEntityData().set(BETWEENLANDS_SWARM_HURT, betweenlands$exposure.hurtTimer());
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void betweenlands$saveSwarm(CompoundTag tag, CallbackInfo callback) {
        betweenlands$exposure.save(tag);
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void betweenlands$loadSwarm(CompoundTag tag, CallbackInfo callback) {
        betweenlands$exposure.load(tag);
    }
}

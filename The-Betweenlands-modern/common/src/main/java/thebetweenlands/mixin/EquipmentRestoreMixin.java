package thebetweenlands.mixin;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.common.capability.equipment.EquipmentInventory;

@Mixin(ServerPlayer.class)
abstract class EquipmentRestoreMixin {
    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void betweenlands$migrateRing(CompoundTag tag, CallbackInfo callback) {
        if (!tag.contains(EquipmentInventory.KEY)) {
            var player = (ServerPlayer) (Object) this;
            EquipmentInventory.of(player).migrateOffhand(player);
        }
    }

    @Inject(method = "restoreFrom", at = @At("TAIL"))
    private void betweenlands$restoreEquipment(ServerPlayer previous, boolean alive, CallbackInfo callback) {
        if (!alive && !previous.level().getGameRules().getBoolean(GameRules.RULE_KEEPINVENTORY)) return;
        var inventory = EquipmentInventory.of((ServerPlayer) (Object) this);
        inventory.load(EquipmentInventory.of(previous).save());
        inventory.publish();
    }
}

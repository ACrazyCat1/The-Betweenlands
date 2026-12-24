package thebetweenlands.mixin;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.common.capability.equipment.EquipmentInventory;

@Mixin(LivingEntity.class)
abstract class EquipmentMixin implements EquipmentInventory.Holder {
    @Unique private static final EntityDataAccessor<CompoundTag> BETWEENLANDS_EQUIPMENT =
            SynchedEntityData.defineId(LivingEntity.class, EntityDataSerializers.COMPOUND_TAG);
    @Unique private EquipmentInventory betweenlands$inventory;
    @Unique private CompoundTag betweenlands$lastEquipment;

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void betweenlands$defineEquipment(SynchedEntityData.Builder builder, CallbackInfo callback) {
        builder.define(BETWEENLANDS_EQUIPMENT, new CompoundTag());
    }

    @Override
    public EquipmentInventory betweenlands$equipment() {
        var entity = (LivingEntity) (Object) this;
        if (betweenlands$inventory == null) betweenlands$inventory = new EquipmentInventory(entity);
        if (entity.level().isClientSide) {
            var snapshot = entity.getEntityData().get(BETWEENLANDS_EQUIPMENT);
            if (snapshot != betweenlands$lastEquipment) {
                betweenlands$inventory.load(snapshot);
                betweenlands$lastEquipment = snapshot;
            }
        }
        return betweenlands$inventory;
    }

    @Override
    public void betweenlands$publishEquipment(CompoundTag tag) {
        ((LivingEntity) (Object) this).getEntityData().set(BETWEENLANDS_EQUIPMENT, tag);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void betweenlands$saveEquipment(CompoundTag tag, CallbackInfo callback) {
        if (betweenlands$inventory != null) tag.put(EquipmentInventory.KEY, betweenlands$inventory.save());
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void betweenlands$loadEquipment(CompoundTag tag, CallbackInfo callback) {
        if (tag.contains(EquipmentInventory.KEY) || betweenlands$inventory != null) {
            betweenlands$equipment().load(tag.getCompound(EquipmentInventory.KEY));
            betweenlands$inventory.publish();
        }
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void betweenlands$tickEquipment(CallbackInfo callback) {
        if (betweenlands$inventory != null) betweenlands$equipment().tick();
    }

    @Inject(method = "dropEquipment", at = @At("HEAD"))
    private void betweenlands$dropEquipment(CallbackInfo callback) {
        if (betweenlands$inventory != null) betweenlands$inventory.dropOnDeath();
    }
}

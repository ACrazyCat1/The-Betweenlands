package thebetweenlands.common.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

/** A stationary object for summonable projectiles, effects and vehicles awaiting their own logic. */
public final class EntityModelObject extends Entity {
    private static final EntityDataAccessor<Integer> VARIANT =
            SynchedEntityData.defineId(EntityModelObject.class, EntityDataSerializers.INT);

    public int variant() {
        return entityData.get(VARIANT);
    }

    public EntityModelObject(EntityType<? extends EntityModelObject> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(VARIANT, 0);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        if (tag.contains("Variant")) {
            entityData.set(VARIANT, tag.getInt("Variant"));
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putInt("Variant", variant());
    }

    @Override
    public boolean isPickable() {
        return true;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (isInvulnerableTo(source)) {
            return false;
        }
        if (!level().isClientSide) {
            discard();
        }
        return true;
    }
}

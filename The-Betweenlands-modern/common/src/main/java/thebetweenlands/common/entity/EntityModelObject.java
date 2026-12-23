package thebetweenlands.common.entity;

import java.util.ArrayDeque;
import java.util.Collection;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.phys.Vec3;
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

    private static final EntityDataAccessor<CompoundTag> ANIMATION =
            SynchedEntityData.defineId(EntityModelObject.class, EntityDataSerializers.COMPOUND_TAG);

    public CompoundTag animation() {
        return entityData.get(ANIMATION);
    }

    public int variant() {
        return entityData.get(VARIANT);
    }

    private final String modelId;
    private final ArrayDeque<Vec3> trail;

    public EntityModelObject(EntityType<? extends EntityModelObject> type, Level level, String id) {
        super(type, level);
        modelId = id;
        trail = level.isClientSide && id.equals("volatile_soul") ? new ArrayDeque<>(4) : null;
    }

    public Collection<Vec3> trail() {
        return trail == null ? java.util.List.of() : trail;
    }

    @Override
    public void tick() {
        super.tick();
        if (trail != null) {
            if (trail.size() == 4) trail.removeLast();
            trail.addFirst(position());
        }
        EntityVisuals.tick(modelId, this);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(VARIANT, 0);
        builder.define(ANIMATION, new CompoundTag());
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        entityData.set(ANIMATION, tag.getCompound("Animation").copy());
        if (tag.contains("Variant")) {
            entityData.set(VARIANT, tag.getInt("Variant"));
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putInt("Variant", variant());
        if (!animation().isEmpty()) {
            tag.put("Animation", animation().copy());
        }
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

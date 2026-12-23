package thebetweenlands.common.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;

/** Shared model channels and loot state for registered mobs, including summon previews. */
public class EntityModelMob extends PathfinderMob {
    protected static final EntityDataAccessor<Integer> VARIANT =
            SynchedEntityData.defineId(EntityModelMob.class, EntityDataSerializers.INT);

    protected static final EntityDataAccessor<CompoundTag> ANIMATION =
            SynchedEntityData.defineId(EntityModelMob.class, EntityDataSerializers.COMPOUND_TAG);
    private CompoundTag lootState = new CompoundTag();

    public CompoundTag lootState() {
        return lootState;
    }

    public CompoundTag animation() {
        return entityData.get(ANIMATION);
    }

    public int variant() {
        return entityData.get(VARIANT);
    }

    public EntityModelMob(EntityType<? extends EntityModelMob> type, Level level) {
        super(type, level);
        setPersistenceRequired();
    }

    protected void setAnimationFlag(String key, boolean value) {
        if (animation().getBoolean(key) == value) return;
        var pose = animation().copy();
        pose.putBoolean(key, value);
        entityData.set(ANIMATION, pose);
    }

    protected void setAnimationValue(String key, float value) {
        if (animation().contains(key) && animation().getFloat(key) == value) return;
        var pose = animation().copy();
        pose.putFloat(key, value);
        entityData.set(ANIMATION, pose);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(VARIANT, 0);
        builder.define(ANIMATION, new CompoundTag());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        lootState = tag.getCompound("BetweenlandsLoot").copy();
        entityData.set(ANIMATION, tag.getCompound("Animation").copy());
        if (tag.contains("Variant")) {
            entityData.set(VARIANT, tag.getInt("Variant"));
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (!lootState.isEmpty()) tag.put("BetweenlandsLoot", lootState.copy());
        tag.putInt("Variant", variant());
        if (!animation().isEmpty()) {
            tag.put("Animation", animation().copy());
        }
    }
}

package thebetweenlands.common.entity.mobs;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;

/** Shared spawnable body until each species has its own behavior. No goals or natural spawn rules. */
public final class EntityModelMob extends PathfinderMob {
    private static final EntityDataAccessor<Integer> VARIANT =
            SynchedEntityData.defineId(EntityModelMob.class, EntityDataSerializers.INT);

    public int variant() {
        return entityData.get(VARIANT);
    }

    public EntityModelMob(EntityType<? extends EntityModelMob> type, Level level, String id) {
        super(type, level);
        setPersistenceRequired();
        if (!level.isClientSide) {
            switch (id) {
                case "frog", "jellyfish" -> entityData.set(VARIANT, random.nextInt(5));
                case "greebling", "spirit_tree_face_small", "tamed_spirit_tree_face" ->
                        entityData.set(VARIANT, random.nextInt(2));
            }
        }
        switch (id) {
            case "firefly", "draeton_firefly", "dragonfly", "draeton_dragonfly", "ash_sprite",
                    "gas_cloud", "swarm", "fortress_boss", "fortress_boss_turret", "fortress_boss_spawner",
                    "fortress_boss_blockade", "wall_lamprey", "wall_living_root", "moving_spawner_hole",
                    "spirit_tree_face_small", "spirit_tree_face_large", "tamed_spirit_tree_face",
                    "chiromaw", "chiromaw_tame", "chiromaw_greebling_rider", "draeton_chiromaw_tamed",
                    "chiromaw_matriarch" -> setNoGravity(true);
        }
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(VARIANT, 0);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Variant")) {
            entityData.set(VARIANT, tag.getInt("Variant"));
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("Variant", variant());
    }
}

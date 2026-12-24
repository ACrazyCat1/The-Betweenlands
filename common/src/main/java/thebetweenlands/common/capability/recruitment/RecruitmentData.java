package thebetweenlands.common.capability.recruitment;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;

/** Only the public, renderable subset of recruitment state travels with entity metadata. */
public interface RecruitmentData {
    CompoundTag betweenlands$recruitment();
    void betweenlands$recruitment(CompoundTag data);

    static RecruitmentData of(LivingEntity entity) {
        return (RecruitmentData) entity;
    }
}

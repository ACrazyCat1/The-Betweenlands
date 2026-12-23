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
import thebetweenlands.common.capability.recruitment.RecruitmentData;

@Mixin(LivingEntity.class)
abstract class RecruitmentDataMixin implements RecruitmentData {
    @Unique private static final EntityDataAccessor<CompoundTag> BETWEENLANDS_RECRUITMENT =
            SynchedEntityData.defineId(LivingEntity.class, EntityDataSerializers.COMPOUND_TAG);

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void betweenlands$defineRecruitment(SynchedEntityData.Builder builder, CallbackInfo callback) {
        builder.define(BETWEENLANDS_RECRUITMENT, new CompoundTag());
    }

    @Override
    public CompoundTag betweenlands$recruitment() {
        return ((LivingEntity) (Object) this).getEntityData().get(BETWEENLANDS_RECRUITMENT);
    }

    @Override
    public void betweenlands$recruitment(CompoundTag data) {
        ((LivingEntity) (Object) this).getEntityData().set(BETWEENLANDS_RECRUITMENT, data);
    }
}

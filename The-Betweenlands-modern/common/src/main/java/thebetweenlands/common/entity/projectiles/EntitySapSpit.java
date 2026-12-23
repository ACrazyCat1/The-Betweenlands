package thebetweenlands.common.entity.projectiles;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import thebetweenlands.common.entity.EntityVisuals;
import thebetweenlands.common.entity.projectiles.EntitySapSpit;

public class EntitySapSpit extends ThrowableProjectile {
    private float damage;

    public EntitySapSpit(EntityType<? extends EntitySapSpit> type, Level level) {
        super(type, level);
    }

    public void setDamage(float amount) {
        damage = amount;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {}

    @Override
    public void tick() {
        super.tick();
        EntityVisuals.tick("sap_spit", this);
    }

    @Override
    protected void onHit(HitResult hit) {
        super.onHit(hit);
        if (level().isClientSide) return;
        if (hit instanceof EntityHitResult result) result.getEntity().hurt(damageSources().thrown(this, getOwner()), damage);
        discard();
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putFloat("damage", damage);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        damage = tag.getFloat("damage");
    }
}

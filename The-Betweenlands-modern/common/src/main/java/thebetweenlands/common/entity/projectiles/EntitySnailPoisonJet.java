package thebetweenlands.common.entity.projectiles;

import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import thebetweenlands.common.entity.EntityVisuals;
import thebetweenlands.common.entity.projectiles.EntitySnailPoisonJet;

public class EntitySnailPoisonJet extends ThrowableProjectile {
    public EntitySnailPoisonJet(EntityType<? extends EntitySnailPoisonJet> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {}

    @Override
    public void tick() {
        super.tick();
        EntityVisuals.tick("snail_poison_jet", this);
        if (!level().isClientSide && tickCount > 140) discard();
    }

    @Override
    protected void onHit(HitResult hit) {
        super.onHit(hit);
        if (level().isClientSide) return;
        if (hit instanceof EntityHitResult result && result.getEntity() instanceof LivingEntity victim
                && victim.hurt(damageSources().thrown(this, getOwner()), 1)) {
            victim.addEffect(new MobEffectInstance(MobEffects.POISON, 100));
        }
        discard();
    }
}

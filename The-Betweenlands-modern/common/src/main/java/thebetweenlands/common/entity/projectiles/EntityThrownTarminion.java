package thebetweenlands.common.entity.projectiles;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import thebetweenlands.common.entity.mobs.EntityTarminion;
import thebetweenlands.common.registries.BlockRegistry;

public final class EntityThrownTarminion extends ThrowableProjectile {
    public EntityThrownTarminion(EntityType<? extends EntityThrownTarminion> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData(net.minecraft.network.syncher.SynchedEntityData.Builder builder) {}

    @Override
    protected void onHit(HitResult hit) {
        super.onHit(hit);
        if (level().isClientSide) return;
        var type = BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("tarminion"));
        var pet = (EntityTarminion) type.create(level());
        if (hit instanceof EntityHitResult entityHit) {
            if (!(entityHit.getEntity() instanceof LivingEntity victim)) return;
            if (victim.getType() != type) {
                victim.hurt(damageSources().thrown(this, getOwner()), 2);
                if (isOnFire() && !(victim instanceof EnderMan)) victim.igniteForSeconds(5);
                if (victim.getType().getCategory() == MobCategory.MONSTER) pet.setTarget(victim);
            }
        }
        if (getOwner() instanceof Player player) pet.tame(player);
        pet.moveTo(position());
        pet.setDeltaMovement(getDeltaMovement().normalize().scale(0.25));
        level().addFreshEntity(pet);
        discard();
    }
}

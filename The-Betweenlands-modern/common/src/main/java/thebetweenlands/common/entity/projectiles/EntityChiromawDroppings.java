package thebetweenlands.common.entity.projectiles;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.Difficulty;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.capability.PlayerScent;
import thebetweenlands.common.registries.SoundRegistry;

public final class EntityChiromawDroppings extends ThrowableProjectile {
    private static final EntityDataAccessor<Float> CLOUD =
            SynchedEntityData.defineId(EntityChiromawDroppings.class, EntityDataSerializers.FLOAT);

    public EntityChiromawDroppings(EntityType<? extends EntityChiromawDroppings> type, Level level) {
        super(type, level);
        setInvulnerable(true);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(CLOUD, 0F);
    }

    @Override
    protected boolean canHitEntity(Entity entity) {
        return entity != getOwner() && !(entity instanceof EntityChiromawDroppings) && super.canHitEntity(entity);
    }

    @Override
    protected void onHit(HitResult hit) {
        if (level().isClientSide || entityData.get(CLOUD) > 0) return;
        entityData.set(CLOUD, 4F);
        setNoGravity(true);
        setDeltaMovement(Vec3.ZERO);
        setPos(hit.getLocation());
        setInvisible(true);
        playSound(SoundRegistry.CHIROMAW_MATRIARCH_SPLAT, 1, 1 + (random.nextFloat() - random.nextFloat()) * 0.8F);
    }

    @Override
    public void tick() {
        float size = entityData.get(CLOUD);
        if (size == 0) {
            super.tick();
            return;
        }
        baseTick();
        setBoundingBox(new AABB(getX() - size / 2, getY(), getZ() - size / 2,
                getX() + size / 2, getY() + 0.5, getZ() + size / 2));
        if (level().isClientSide) {
            level().addParticle(net.minecraft.core.particles.ParticleTypes.CAMPFIRE_COSY_SMOKE,
                    getX() + (random.nextFloat() - 0.5) * size, getY(), getZ() + (random.nextFloat() - 0.5) * size,
                    0, 0.01, 0);
            return;
        }
        if (level().getGameTime() % 5 == 0 && level().getDifficulty() != Difficulty.PEACEFUL) {
            for (Player player : level().getEntitiesOfClass(Player.class, getBoundingBox())) {
                if (player.isSpectator() || player.isCreative()) continue;
                player.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60));
                PlayerScent.of(player).expose(level().getGameTime());
            }
        }
        size -= 0.01F;
        if (size <= 0.5F) discard();
        else entityData.set(CLOUD, size);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putFloat("Cloud", entityData.get(CLOUD));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        entityData.set(CLOUD, tag.getFloat("Cloud"));
    }
}

package thebetweenlands.common.entity.projectiles;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.projectiles.EntitySludgeBall;
import thebetweenlands.common.world.storage.location.LocationGuarded;

public class EntitySludgeBall extends ThrowableProjectile {
    private int bounces;
    private boolean breakBlocks;

    public EntitySludgeBall(EntityType<? extends EntitySludgeBall> type, Level level) {
        super(type, level);
    }

    public void setBreakBlocks(boolean value) {
        breakBlocks = value;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {}

    @Override
    protected double getDefaultGravity() {
        return 0.08;
    }

    @Override
    protected boolean canHitEntity(Entity entity) {
        return entity instanceof LivingEntity && !(entity instanceof thebetweenlands.common.entity.mobs.EntityPeatMummy)
                && !(entity instanceof thebetweenlands.common.entity.mobs.EntityDreadfulMummy) && super.canHitEntity(entity);
    }

    @Override
    protected void onHitEntity(EntityHitResult hit) {
        explode();
    }

    @Override
    protected void onHitBlock(BlockHitResult hit) {
        Vec3 velocity = getDeltaMovement();
        if (!level().isClientSide && breakBlocks && bounces == 0 && getOwner() != null
                && getY() > getOwner().getBoundingBox().maxY && velocity.y > 0.1
                && level().getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING)) {
            BlockPos pos = hit.getBlockPos();
            BlockState state = level().getBlockState(pos);
            float hardness = state.getDestroySpeed(level(), pos);
            if (!LocationGuarded.isLocationGuarded(level(), pos) && !state.hasBlockEntity() && hardness >= 0 && hardness <= 2.5 && level().destroyBlock(pos, false, getOwner())) {
                explode();
                return;
            }
        }
        if (++bounces >= 3 || Math.abs(velocity.y) <= 0.001) {
            explode();
            return;
        }
        Vec3 normal = Vec3.atLowerCornerOf(hit.getDirection().getNormal());
        setDeltaMovement(velocity.subtract(normal.scale(1.9 * velocity.dot(normal))));
        hasImpulse = true;
    }

    private void explode() {
        if (level().isClientSide) return;
        for (LivingEntity target : level().getEntitiesOfClass(LivingEntity.class, new AABB(position(), position()).inflate(3))) {
            if (canHitEntity(target) && distanceToSqr(target) < 9) {
                target.hurt(damageSources().thrown(this, getOwner()), 8);
            }
        }
        playSound(SoundEvents.SLIME_SQUISH, 1, 0.5F);
        playSound(SoundEvents.SLIME_SQUISH_SMALL, 1, 0.5F);
        discard();
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("bounces", bounces);
        tag.putBoolean("breakBlocks", breakBlocks);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("bounces")) bounces = tag.getInt("bounces");
        if (tag.contains("breakBlocks")) breakBlocks = tag.getBoolean("breakBlocks");
    }
}

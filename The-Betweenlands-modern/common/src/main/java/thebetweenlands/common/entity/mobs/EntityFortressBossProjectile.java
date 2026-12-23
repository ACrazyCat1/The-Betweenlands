package thebetweenlands.common.entity.mobs;

import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelObject;

public class EntityFortressBossProjectile extends EntityModelObject {
    private int ticksInAir;
    private boolean canDismount;
    private boolean deflectable;
    private UUID thrower;

    public EntityFortressBossProjectile(EntityType<? extends EntityFortressBossProjectile> type, Level level) {
        super(type, level, "fortress_boss_projectile");
        setNoGravity(true);
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (level().getDifficulty() == Difficulty.PEACEFUL) {
            discard();
            return;
        }
        if (getVehicle() instanceof Player player) {
            if (!deflectable || !player.getMainHandItem().is(ItemTags.SWORDS)) {
                discard();
                return;
            }
            player.makeStuckInBlock(Blocks.COBWEB.defaultBlockState(), new Vec3(0.25, 0.05, 0.25));
            player.push(0, -1.5, 0);
            if (!player.swinging) {
                canDismount = true;
            } else if (canDismount) {
                stopRiding();
                thrower = player.getUUID();
                setPos(player.getEyePosition());
                setDeltaMovement(player.getLookAngle().scale(0.5));
                hasImpulse = true;
                canDismount = false;
            }
            return;
        }
        if (++ticksInAir > 200) {
            discard();
            return;
        }
        HitResult hit = ProjectileUtil.getHitResultOnMoveVector(this, entity -> entity instanceof LivingEntity
                && entity.isPickable() && !entity.isSpectator() && !entity.getUUID().equals(thrower == null ? ownerId : thrower));
        if (hit instanceof EntityHitResult impact) {
            if (impact.getEntity() instanceof EntityFortressBoss boss) {
                boss.onProjectileImpact(this);
            } else {
                impact.getEntity().hurt(damageSources().indirectMagic(this, getOwner()), 2);
            }
            discard();
        } else if (hit.getType() == HitResult.Type.BLOCK) {
            discard();
        } else {
            setPos(position().add(getDeltaMovement()));
        }
    }

    private UUID ownerId;

    public void setOwner(Entity owner) {
        ownerId = owner == null ? null : owner.getUUID();
    }

    public Entity getOwner() {
        return ownerId != null && level() instanceof ServerLevel server ? server.getEntity(ownerId) : null;
    }

    public boolean isDeflectable() {
        return deflectable;
    }

    public void setDeflectable(boolean value) {
        deflectable = value;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (isInvulnerableTo(source) || level().isClientSide) return false;
        if (!deflectable) {
            discard();
        } else if (source.getEntity() instanceof Player player && player.getPassengers().isEmpty()
                && player.getMainHandItem().is(ItemTags.SWORDS)) {
            return startRiding(player, true);
        }
        return false;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (ownerId != null) tag.putUUID("owner", ownerId);
        if (thrower != null) tag.putUUID("thrower", thrower);
        tag.putInt("ticksInAir", ticksInAir);
        tag.putBoolean("canDismount", canDismount);
        tag.putBoolean("deflectable", deflectable);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        ownerId = tag.hasUUID("owner") ? tag.getUUID("owner") : null;
        thrower = tag.hasUUID("thrower") ? tag.getUUID("thrower") : null;
        if (tag.contains("ticksInAir")) ticksInAir = tag.getInt("ticksInAir");
        if (tag.contains("canDismount")) canDismount = tag.getBoolean("canDismount");
        if (tag.contains("deflectable")) deflectable = tag.getBoolean("deflectable");
    }
}

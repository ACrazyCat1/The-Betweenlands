package thebetweenlands.common.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import thebetweenlands.common.entity.mobs.EntitySwampHag;
import thebetweenlands.common.entity.mobs.EntityVolatileSoul;
import thebetweenlands.common.registries.ItemRegistry;
import thebetweenlands.common.registries.SoundRegistry;

final class WightPossession {
    private final EntityModelMob mob;
    private boolean allowed = true;
    private boolean fought;
    private boolean possessing;
    private int cooldown = 220;
    private float damage;
    private int hiding;
    boolean active;
    int ticks;

    WightPossession(EntityModelMob mob) {
        this.mob = mob;
    }

    private boolean masked(LivingEntity target) {
        return target instanceof Player && target.getItemBySlot(EquipmentSlot.HEAD).is(ItemRegistry.SKULL_MASK.get());
    }

    private boolean canPossess(LivingEntity target) {
        return target instanceof EntitySwampHag || target instanceof Player && !masked(target);
    }

    void setVolatile(boolean value) {
        active = value;
        ticks = 0;
        if (!value) {
            possessing = false;
            if (mob.isPassenger()) mob.stopRiding();
        }
        mob.setVolatileFlight(value);
    }

    void fought() {
        fought = true;
    }

    void hurt(float amount) {
        if (possessing && active && mob.isPassenger()) {
            damage += amount;
            if (damage >= 20) setVolatile(false);
        }
    }

    void tick() {
        LivingEntity target = mob.getTarget();
        hiding = Mth.clamp(hiding + (target == null ? 1 : -1), 0, 12);
        mob.setAnimationValue("Hiding", hiding / 12F);
        if (possessing && mob.getVehicle() instanceof LivingEntity host && masked(host)) {
            setVolatile(false);
            return;
        }
        if (target == null) {
            fought = false;
        } else if (allowed && !active && !mob.isPassenger() && canPossess(target) && fought) {
            if (cooldown > 0) cooldown--;
            if (cooldown <= 0 && mob.getHealth() <= mob.getMaxHealth()) {
                setVolatile(true);
                possessing = true;
                damage = 0;
                cooldown = 420 + mob.level().random.nextInt(400);
                mob.level().broadcastEntityEvent(mob, EntityModelMob.VOLATILE_PARTICLES);
                mob.level().playSound(null, mob.blockPosition(), SoundRegistry.WIGHT_ATTACK, SoundSource.HOSTILE, 1.6F, 1);
            }
        } else if (possessing && !canPossess(target)) {
            setVolatile(false);
        }
        if (!active) return;
        if (ticks < 600) {
            mob.noPhysics = ++ticks >= 20;
        } else {
            mob.noPhysics = false;
            mob.setDeltaMovement(mob.getDeltaMovement().add(0, -0.075, 0));
            mob.fallDistance = 0;
            if (possessing && mob.onGround()) {
                setVolatile(false);
                return;
            }
        }
        if (ticks < 20) mob.getMoveControl().setWantedPosition(mob.getX(), mob.getY() + 1, mob.getZ(), 0.15);
        if (target == null) return;
        if (!mob.isPassenger() && mob.distanceTo(target) < 1.75 && canPossess(target)) mob.startRiding(target, true);
        if (mob.isPassenger()) {
            mob.setYRot(0);
            mob.setXRot(0);
            mob.setYHeadRot(0);
            if (mob.tickCount % 5 == 0 && mob.hasLineOfSight(target) && !masked(target)) EntityVolatileSoul.spawn(mob);
        } else {
            mob.lookAt(target, 360, 360);
            mob.setYHeadRot(mob.getYRot());
        }
    }

    void save(CompoundTag tag) {
        tag.putBoolean("volatileState", active);
        tag.putInt("volatileTicks", ticks);
        tag.putInt("volatileCooldown", cooldown);
        tag.putFloat("volatileReceivedDamage", damage);
        tag.putBoolean("canTurnVolatileOnTarget", fought);
        tag.putBoolean("canTurnVolatile", allowed);
        tag.putBoolean("turnVolatileOnPlayer", possessing);
    }

    void load(CompoundTag tag) {
        if (active != tag.getBoolean("volatileState")) setVolatile(!active);
        ticks = tag.getInt("volatileTicks");
        if (tag.contains("volatileCooldown")) cooldown = tag.getInt("volatileCooldown");
        damage = tag.getFloat("volatileReceivedDamage");
        fought = tag.getBoolean("canTurnVolatileOnTarget");
        allowed = !tag.contains("canTurnVolatile") || tag.getBoolean("canTurnVolatile");
        possessing = tag.getBoolean("turnVolatileOnPlayer");
    }
}

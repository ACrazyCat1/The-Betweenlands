package thebetweenlands.common.entity.mobs;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.capability.PlayerScent;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.ai.EntityAIFlyRandomly;
import thebetweenlands.common.entity.ai.EntityAIMoveToDirect;
import thebetweenlands.common.entity.ai.EntityAITargetNonSneaking;
import thebetweenlands.common.entity.ai.EntityAIWightAttack;
import thebetweenlands.common.entity.ai.EntityAIWightBuffSwampHag;
import thebetweenlands.common.entity.movement.FlightMoveHelper;
import thebetweenlands.common.registries.ItemRegistry;
import thebetweenlands.common.registries.SoundRegistry;

public class EntityWight extends EntityModelMob {
    private static final EntityDataAccessor<Boolean> VOLATILE =
            SynchedEntityData.defineId(EntityWight.class, EntityDataSerializers.BOOLEAN);
    private static final byte VOLATILE_PARTICLES = 100;
    private boolean allowed = true;
    private boolean fought;
    private boolean possessing;
    private int cooldown = 220;
    private float damage;
    private int hiding;
    private boolean active;
    private int ticks;

    public EntityWight(EntityType<? extends EntityWight> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.33)
                .add(Attributes.ATTACK_DAMAGE, 6)
                .add(Attributes.FOLLOW_RANGE, 80);
    }

    @Override
    protected void registerGoals() {
        targetSelector.addGoal(0, new EntityAITargetNonSneaking(this, PlayerScent::smelly));
        targetSelector.addGoal(1, retaliation());
        goalSelector.addGoal(1, new EntityAIWightAttack(this, 1, false));
        goalSelector.addGoal(2, new EntityAIWightBuffSwampHag(this));
        goalSelector.addGoal(3, new EntityAIMoveToDirect<>(this, 0.32) {
            @Override
            protected Vec3 getTarget() {
                var target = EntityWight.this.getTarget();
                return ticks >= 20 && target != null ? target.position().add(0, target.getEyeHeight() / 2, 0) : null;
            }
        });
        goalSelector.addGoal(9, new EntityAIFlyRandomly<>(this) {
            @Override public boolean canUse() {
                return active && ticks >= 20 && EntityWight.this.getTarget() == null && super.canUse();
            }
            @Override protected double getFlightSpeed() { return 0.1; }
        });
    }

    private boolean masked(LivingEntity target) {
        return target instanceof Player && target.getItemBySlot(EquipmentSlot.HEAD).is(ItemRegistry.SKULL_MASK.get());
    }

    private boolean canPossess(LivingEntity target) {
        return target instanceof EntitySwampHag || target instanceof Player && !masked(target);
    }

    public boolean isHiding() {
        return getTarget() == null;
    }

    public void spawnVolatileParticles() {
        level().broadcastEntityEvent(this, VOLATILE_PARTICLES);
    }

    public void setCanTurnVolatile(boolean value) {
        allowed = value;
    }

    public void setVolatile(boolean value) {
        active = value;
        ticks = 0;
        if (!value) {
            possessing = false;
            if (isPassenger()) stopRiding();
        }
        setVolatileFlight(value);
    }

    private void recordDamage(float amount) {
        if (possessing && active && isPassenger()) {
            damage += amount;
            if (damage >= 20) setVolatile(false);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || isNoAi()) return;
        LivingEntity target = getTarget();
        hiding = Mth.clamp(hiding + (target == null ? 1 : -1), 0, 12);
        setAnimationValue("Hiding", hiding / 12F);
        if (possessing && getVehicle() instanceof LivingEntity host && masked(host)) {
            setVolatile(false);
            return;
        }
        if (target == null) {
            fought = false;
        } else if (allowed && !active && !isPassenger() && canPossess(target) && fought) {
            if (cooldown > 0) cooldown--;
            if (cooldown <= 0 && getHealth() <= getMaxHealth()) {
                setVolatile(true);
                possessing = true;
                damage = 0;
                cooldown = 420 + level().random.nextInt(400);
                spawnVolatileParticles();
                level().playSound(null, blockPosition(), SoundRegistry.WIGHT_ATTACK, SoundSource.HOSTILE, 1.6F, 1);
            }
        } else if (possessing && !canPossess(target)) {
            setVolatile(false);
        }
        if (!active) return;
        if (ticks < 600) {
            noPhysics = ++ticks >= 20;
        } else {
            noPhysics = false;
            setDeltaMovement(getDeltaMovement().add(0, -0.075, 0));
            fallDistance = 0;
            if (possessing && onGround()) {
                setVolatile(false);
                return;
            }
        }
        if (ticks < 20) getMoveControl().setWantedPosition(getX(), getY() + 1, getZ(), 0.15);
        if (target == null) return;
        if (!isPassenger() && distanceTo(target) < 1.75 && canPossess(target)) startRiding(target, true);
        if (isPassenger()) {
            setYRot(0);
            setXRot(0);
            setYHeadRot(0);
            if (tickCount % 5 == 0 && hasLineOfSight(target) && !masked(target)) EntityVolatileSoul.spawn(this);
        } else {
            lookAt(target, 360, 360);
            setYHeadRot(getYRot());
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("volatileState", active);
        tag.putInt("volatileTicks", ticks);
        tag.putInt("volatileCooldown", cooldown);
        tag.putFloat("volatileReceivedDamage", damage);
        tag.putBoolean("canTurnVolatileOnTarget", fought);
        tag.putBoolean("canTurnVolatile", allowed);
        tag.putBoolean("turnVolatileOnPlayer", possessing);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (active != tag.getBoolean("volatileState")) setVolatile(!active);
        ticks = tag.getInt("volatileTicks");
        if (tag.contains("volatileCooldown")) cooldown = tag.getInt("volatileCooldown");
        damage = tag.getFloat("volatileReceivedDamage");
        fought = tag.getBoolean("canTurnVolatileOnTarget");
        allowed = !tag.contains("canTurnVolatile") || tag.getBoolean("canTurnVolatile");
        possessing = tag.getBoolean("turnVolatileOnPlayer");
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(VOLATILE, false);
    }

    public boolean isVolatile() {
        return entityData.get(VOLATILE);
    }

    @Override
    public EntityDimensions getDefaultDimensions(Pose pose) {
        return isVolatile() ? EntityDimensions.scalable(0.7F, 0.7F) : super.getDefaultDimensions(pose);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (VOLATILE.equals(key)) refreshDimensions();
    }

    private void setVolatileFlight(boolean active) {
        entityData.set(VOLATILE, active);
        moveControl = active ? new FlightMoveHelper(this) {
            @Override
            protected double getFlightSpeed() {
                return 0.32;
            }
        } : new MoveControl(this);
        setNoGravity(active);
        noPhysics = false;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (isVolatile() && source.is(DamageTypes.IN_WALL)) return false;
        float before = getHealth();
        boolean hit = super.hurt(source, amount);
        if (!level().isClientSide) {
            recordDamage(before - getHealth());
            if (getTarget() != null && source.getEntity() == getTarget()) fought = true;
        }
        return hit;
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        if (isVolatile()) return false;
        boolean hit = super.doHurtTarget(target);
        if (hit && !level().isClientSide && getTarget() == target) fought = true;
        return hit;
    }

    @Override
    public void handleEntityEvent(byte event) {
        if (event == VOLATILE_PARTICLES) {
            for (int i = 0; i < 80; i++) {
                Vec3 offset = new Vec3(random.nextFloat() * 0.7F, random.nextFloat() * 2.2F, random.nextFloat() * 0.7F);
                Vec3 motion = offset.subtract(0.35, 1.1, 0.35).normalize().scale(0.25);
                level().addParticle(ParticleTypes.SMOKE, getX() + offset.x, getY() + offset.y, getZ() + offset.z,
                        motion.x, motion.y, motion.z);
            }
        } else {
            super.handleEntityEvent(event);
        }
    }

    private HurtByTargetGoal retaliation() {
        return new HurtByTargetGoal(this) {
            @Override
            protected void alertOther(Mob ally, LivingEntity attacker) {
                if (ally.getType() == EntityWight.this.getType()) super.alertOther(ally, attacker);
            }
        }.setAlertOthers();
    }
}

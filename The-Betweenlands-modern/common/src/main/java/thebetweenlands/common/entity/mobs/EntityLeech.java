package thebetweenlands.common.entity.mobs;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.ai.EntityAIBLAvoidEntity;
import thebetweenlands.common.entity.ai.EntityAINearestAttackableTargetNonCreature;

public class EntityLeech extends EntityModelMob {
    private EntityAIBLAvoidEntity avoid;
    private int blood;
    private int hunger;
    private int drainage;
    private int fleeing;

    public EntityLeech(EntityType<? extends EntityLeech> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.ATTACK_DAMAGE, 3);
    }

    @Override
    protected void registerGoals() {
        avoid = new EntityAIBLAvoidEntity(this, Player.class, 6, 0.5, 0.6) {
            @Override public boolean canUse() { return fleeing > 0 && super.canUse(); }
            @Override public boolean canContinueToUse() { return fleeing > 0 && super.canContinueToUse(); }
        };
        goalSelector.addGoal(0, avoid);
        goalSelector.addGoal(0, new MeleeAttackGoal(this, 1, false) {
            @Override public boolean canUse() { return hungry() && super.canUse(); }
            @Override public boolean canContinueToUse() { return hungry() && super.canContinueToUse(); }
        });
        goalSelector.addGoal(1, new RandomStrollGoal(this, 0.8));
        goalSelector.addGoal(2, new RandomLookAroundGoal(this));
        targetSelector.addGoal(0, new EntityAINearestAttackableTargetNonCreature<>(this, LivingEntity.class, 10, true, true,
                candidate -> candidate instanceof Player || candidate instanceof EntitySwampHag) {
            @Override public boolean canUse() { return hungry() && super.canUse(); }
            @Override public boolean canContinueToUse() { return hungry() && super.canContinueToUse(); }
        });
        targetSelector.addGoal(1, new HurtByTargetGoal(this) {
            @Override public boolean canUse() {
                var attacker = getLastHurtByMob();
                return (attacker instanceof Player || attacker instanceof EntitySwampHag) && super.canUse();
            }
        });
    }

    private boolean hungry() {
        return fleeing == 0 && blood == 0 && !isPassenger();
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || isNoAi()) return;
        var target = getTarget();
        if (hungry() && target != null && !target.isVehicle() && distanceToSqr(target) < 4) {
            if (startRiding(target)) setTarget(null);
        }
        if (getVehicle() instanceof LivingEntity host) {
            setYRot(host.getYRot());
            setXRot(host.getXRot());
            if (host.isOnFire()) {
                host.addEffect(new MobEffectInstance(MobEffects.POISON, 120 + blood * 40));
                blood = 0;
                fleeing = 600;
                avoid.setTargetEntityClass(host instanceof Player ? Player.class : host.getClass());
                stopRiding();
            } else if (blood == 5) {
                stopRiding();
            }
        }
        if (fleeing > 0) fleeing--;
        if (blood > 0 && --hunger <= 0) {
            blood--;
            hunger = 500;
        }
        if (getVehicle() instanceof LivingEntity host && ++drainage >= 20) {
            host.hurt(damageSources().mobAttack(this), (float) getAttributeValue(Attributes.ATTACK_DAMAGE));
            drainage = 0;
            blood++;
            hunger = 500;
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("bloodLevel", blood);
        tag.putInt("fleeingTick", fleeing);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        blood = tag.getInt("bloodLevel");
        hunger = 500;
        fleeing = tag.getInt("fleeingTick");
    }
}

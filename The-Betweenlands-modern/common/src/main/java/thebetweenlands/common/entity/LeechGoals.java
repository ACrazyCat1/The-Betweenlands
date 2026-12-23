package thebetweenlands.common.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import thebetweenlands.common.entity.ai.EntityAIBLAvoidEntity;
import thebetweenlands.common.entity.ai.EntityAINearestAttackableTargetNonCreature;
import thebetweenlands.common.entity.mobs.EntitySwampHag;

final class LeechGoals {
    private final EntityModelMob leech;
    private final EntityAIBLAvoidEntity avoid;
    private int blood;
    private int hunger;
    private int drainage;
    private int fleeing;

    LeechGoals(EntityModelMob leech, GoalSelector goals, GoalSelector targets) {
        this.leech = leech;
        avoid = new EntityAIBLAvoidEntity(leech, Player.class, 6, 0.5, 0.6) {
            @Override public boolean canUse() { return fleeing > 0 && super.canUse(); }
            @Override public boolean canContinueToUse() { return fleeing > 0 && super.canContinueToUse(); }
        };
        goals.addGoal(0, avoid);
        goals.addGoal(0, new MeleeAttackGoal(leech, 1, false) {
            @Override public boolean canUse() { return hungry() && super.canUse(); }
            @Override public boolean canContinueToUse() { return hungry() && super.canContinueToUse(); }
        });
        goals.addGoal(1, new RandomStrollGoal(leech, 0.8));
        goals.addGoal(2, new RandomLookAroundGoal(leech));
        targets.addGoal(0, new EntityAINearestAttackableTargetNonCreature<>(leech, LivingEntity.class, 10, true, true,
                candidate -> candidate instanceof Player || candidate instanceof EntitySwampHag) {
            @Override public boolean canUse() { return hungry() && super.canUse(); }
            @Override public boolean canContinueToUse() { return hungry() && super.canContinueToUse(); }
        });
        targets.addGoal(1, new HurtByTargetGoal(leech) {
            @Override public boolean canUse() {
                var attacker = leech.getLastHurtByMob();
                return (attacker instanceof Player || attacker instanceof EntitySwampHag) && super.canUse();
            }
        });
    }

    private boolean hungry() {
        return fleeing == 0 && blood == 0 && !leech.isPassenger();
    }

    void tick() {
        var target = leech.getTarget();
        if (hungry() && target != null && !target.isVehicle() && leech.distanceToSqr(target) < 4) {
            if (leech.startRiding(target)) leech.setTarget(null);
        }
        if (leech.getVehicle() instanceof LivingEntity host) {
            leech.setYRot(host.getYRot());
            leech.setXRot(host.getXRot());
            if (host.isOnFire()) {
                host.addEffect(new MobEffectInstance(MobEffects.POISON, 120 + blood * 40));
                blood = 0;
                fleeing = 600;
                avoid.setTargetEntityClass(host instanceof Player ? Player.class : host.getClass());
                leech.stopRiding();
            } else if (blood == 5) {
                leech.stopRiding();
            }
        }
        if (fleeing > 0) fleeing--;
        if (blood > 0 && --hunger <= 0) {
            blood--;
            hunger = 500;
        }
        if (leech.getVehicle() instanceof LivingEntity host && ++drainage >= 20) {
            host.hurt(leech.damageSources().mobAttack(leech), (float) leech.getAttributeValue(Attributes.ATTACK_DAMAGE));
            drainage = 0;
            blood++;
            hunger = 500;
        }
    }

    void save(CompoundTag tag) {
        tag.putInt("bloodLevel", blood);
        tag.putInt("fleeingTick", fleeing);
    }

    void load(CompoundTag tag) {
        blood = tag.getInt("bloodLevel");
        hunger = 500;
        fleeing = tag.getInt("fleeingTick");
    }
}

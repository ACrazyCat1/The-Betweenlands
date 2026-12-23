package thebetweenlands.common.entity.mobs;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.projectiles.EntitySnailPoisonJet;
import thebetweenlands.common.registries.BlockRegistry;

public class EntityBloodSnail extends EntityModelMob {
    private int rangedAttackTimer;

    public EntityBloodSnail(EntityType<? extends EntityBloodSnail> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.FOLLOW_RANGE, 16);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new MeleeAttackGoal(this, 1, false));
        goalSelector.addGoal(2, new RandomStrollGoal(this, 1));
        goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 6));
        goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        targetSelector.addGoal(0, new HurtByTargetGoal(this));
        targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, 10, false, true, null));
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        var target = getTarget();
        if (target != null && distanceTo(target) > 3 && rangedAttackTimer++ >= 50) {
            rangedAttackTimer = 0;
            if (!hasLineOfSight(target)) return;
            var missile = (EntitySnailPoisonJet) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("snail_poison_jet")).create(level());
            missile.setOwner(this);
            missile.setPos(getX(), getEyeY(), getZ());
            var delta = target.getEyePosition().subtract(missile.position());
            missile.shoot(delta.x, delta.y + delta.horizontalDistance() * 0.1, delta.z, 0.75F, 8);
            level().addFreshEntity(missile);
        }
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        if (!super.doHurtTarget(target)) return false;
        int duration = switch (level().getDifficulty()) {
            case HARD -> 300;
            case NORMAL -> 140;
            default -> 0;
        };
        if (duration > 0 && target instanceof Mob mob) {
            mob.addEffect(new MobEffectInstance(MobEffects.POISON, duration));
            mob.addEffect(new MobEffectInstance(MobEffects.CONFUSION, duration));
        }
        return true;
    }
}

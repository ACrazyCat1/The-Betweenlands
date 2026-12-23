package thebetweenlands.common.entity.mobs;

import java.util.EnumSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.registries.BlockRegistry;

public class EntityEmberlingShaman extends EntityModelMob {
    public EntityEmberlingShaman(EntityType<? extends EntityEmberlingShaman> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.5)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.FOLLOW_RANGE, 16);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new FloatGoal(this));
        goalSelector.addGoal(2, new EntityAIHoverSpinAttack(0.6F));
        goalSelector.addGoal(3, new EntityAIFireballColumn());
        goalSelector.addGoal(4, new MeleeAttackGoal(this, 0.65, false));
        goalSelector.addGoal(5, new RandomStrollGoal(this, 0.4));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(this, Player.class, 0, false, true, null));
        targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers());
    }

    @Override
    public boolean fireImmune() {
        return true;
    }
    private class EntityAIHoverSpinAttack extends Goal {
        private final float motionY;

        EntityAIHoverSpinAttack(float lift) {
            motionY = lift;
            setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP));
        }

        @Override
        public boolean canUse() {
            var target = getTarget();
            if (target == null || !onGround()) return false;
            double distance = distanceToSqr(target);
            return distance >= 4 && distance <= 36 && random.nextInt(5) == 0;
        }

        @Override
        public void start() {
            Vec3 delta = getTarget().position().subtract(position()).multiply(1, 0, 1).normalize();
            setDeltaMovement(delta.scale(0.4).add(0, motionY, 0));
            setAnimationFlag("Casting", true);
        }

        @Override
        public boolean canContinueToUse() {
            return !onGround() && getTarget() != null;
        }

        @Override
        public void tick() {
            setYRot(getYRot() + 30);
            if (getDeltaMovement().y < 0) setDeltaMovement(getDeltaMovement().multiply(1, 0.5, 1));
            if (getTarget() != null && getBoundingBox().inflate(0.5).intersects(getTarget().getBoundingBox())) doHurtTarget(getTarget());
        }

        @Override
        public void stop() {
            setAnimationFlag("Casting", false);
        }
    }

    private class EntityAIFireballColumn extends Goal {
        private int missileCount, shootCount;
        private LivingEntity target;

        EntityAIFireballColumn() {
            setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            target = getTarget();
            if (target == null || !onGround()) return false;
            double distance = distanceToSqr(target);
            return distance >= 36 && distance <= 144 && random.nextInt(8) == 0;
        }

        @Override
        public void start() {
            shootCount = missileCount = 0;
            setAnimationFlag("Casting", true);
        }

        @Override public boolean requiresUpdateEveryTick() { return true; }
        @Override public boolean canContinueToUse() {
            return target.isAlive() && shootCount < Math.min(12, Mth.floor(distanceTo(target))) && lastHurtByPlayerTime <= 40;
        }

        @Override
        public void tick() {
            getLookControl().setLookAt(target, 30, 30);
            if (++missileCount % 5 != 0) return;
            var dir = target.position().subtract(position()).multiply(1, 0, 1).normalize();
            var jet = (EntityFlameJet) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("flame_jet")).create(level());
            jet.setShooter(EntityEmberlingShaman.this);
            jet.setPos(position().add(dir.scale(++shootCount)));
            level().addFreshEntity(jet);
        }

        @Override public void stop() { setAnimationFlag("Casting", false); }
    }
}

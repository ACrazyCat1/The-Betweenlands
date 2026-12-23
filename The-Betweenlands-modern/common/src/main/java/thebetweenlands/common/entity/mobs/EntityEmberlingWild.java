package thebetweenlands.common.entity.mobs;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.registries.SoundRegistry;

public class EntityEmberlingWild extends EntityModelMob {
    public EntityEmberlingWild(EntityType<? extends EntityEmberlingWild> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.5)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.FOLLOW_RANGE, 16)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.25);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new EntityAIFlameBreath());
        goalSelector.addGoal(1, new MeleeAttackGoal(this, 0.65, false));
        goalSelector.addGoal(2, new RandomStrollGoal(this, 0.6));
        goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 8));
        goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(this, Player.class, 0, false, true, null));
        targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers());
    }

    @Override
    public boolean fireImmune() {
        return true;
    }
    private final class EntityAIFlameBreath extends Goal {
        private LivingEntity victim;
        private int ticks;
        private int shots;

        EntityAIFlameBreath() {
            setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP));
        }

        @Override
        public boolean canUse() {
            victim = getTarget();
            if (victim == null || isInWater() || !onGround()) return false;
            double distance = distanceToSqr(victim);
            return distance >= 4 && distance <= 25 && random.nextInt(8) == 0;
        }

        @Override public boolean requiresUpdateEveryTick() { return true; }
        @Override public boolean canContinueToUse() { return shots >= 0 && lastHurtByPlayerTime <= 40; }

        @Override
        public void start() {
            shots = ticks = 0;
            playSound(SoundRegistry.EMBERLING_FLAMES, 1, 1);
        }

        @Override
        public void stop() {
            shots = -1;
            setAnimationFlag("FlameAttack", false);
        }

        @Override
        public void tick() {
            if (shots < 0) return;
            setAnimationFlag("FlameAttack", true);
            getLookControl().setLookAt(victim, 30, 30);
            if (++ticks % 5 != 0) return;
            double angle = Mth.atan2(victim.getZ() - getZ(), victim.getX() - getX());
            shots++;
            var pos = BlockPos.containing(getX() + Math.cos(angle) * shots, getY(), getZ() + Math.sin(angle) * shots);
            if (victim.getBoundingBox().intersects(new AABB(pos)) && !victim.isOnFire()) victim.igniteForSeconds(5);
            if (shots >= Mth.floor(distanceTo(victim)) || shots >= 4) stop();
        }
    }
}

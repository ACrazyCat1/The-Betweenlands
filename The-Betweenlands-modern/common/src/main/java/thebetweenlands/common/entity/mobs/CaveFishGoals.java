package thebetweenlands.common.entity.mobs;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.MoveTowardsRestrictionGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.ai.EntityAIFollowTarget;
import thebetweenlands.common.entity.ai.EntityAINearestAttackableTargetNonCreature;
import thebetweenlands.common.registries.SoundRegistry;

final class CaveFishGoals {
    private final EntityModelMob fish;
    private boolean children;

    CaveFishGoals(EntityModelMob fish, GoalSelector goals, GoalSelector targets) {
        this.fish = fish;
        goals.addGoal(0, new RandomStrollGoal(fish, 0.5, 5) {
            @Override public boolean canUse() { return fish.leader && super.canUse(); }
            @Override public boolean canContinueToUse() { return fish.leader && super.canContinueToUse(); }
        });
        var closest = new EntityAIFollowTarget.FollowClosest<>(fish, EntityModelMob.class,
                other -> other.getType() == fish.getType() && other.leader, 16);
        goals.addGoal(0, new EntityAIFollowTarget(fish, closest, 14, 1, 16, false) {
            @Override public boolean canUse() { return !fish.leader && super.canUse(); }
            @Override public boolean canContinueToUse() { return !fish.leader && super.canContinueToUse(); }
        });
        goals.addGoal(1, new MeleeAttackGoal(fish, 0.65, false) {
            @Override public boolean canUse() { return fish.leader && super.canUse(); }
            @Override protected boolean canPerformAttack(LivingEntity target) {
                return isTimeToAttack() && fish.distanceToSqr(target) <= 0.75;
            }
        });
        goals.addGoal(2, new AvoidEntityGoal<>(fish, EntityModelMob.class, 10, 0.5, 1,
                other -> other.getType() == fish.getType()));
        goals.addGoal(3, new MoveTowardsRestrictionGoal(fish, 0.4));
        goals.addGoal(4, new LookAtPlayerGoal(fish, Player.class, 6));
        goals.addGoal(5, new RandomLookAroundGoal(fish));
        targets.addGoal(0, new EntityAINearestAttackableTargetNonCreature<>(fish, EntityModelMob.class, 0, false, true,
                other -> fish.leader && other.getType() == fish.getType() && other.leader));
    }

    void tick() {
        var level = fish.level();
        var random = fish.getRandom();
        if (!fish.leader && level.getGameTime() % 200 == 0) {
            fish.leader = level.getEntitiesOfClass(EntityModelMob.class, new AABB(fish.blockPosition()).inflate(10),
                    other -> other.getType() == fish.getType() && other.leader).isEmpty();
        }
        if (fish.leader && !children && fish.tickCount % 20 == 0 && level.getNearestPlayer(fish, 16) != null) {
            // The original draws a new bound on each iteration.
            for (int i = 0; i < 3 + random.nextInt(4); i++) {
                var follower = (EntityModelMob) fish.getType().create(level);
                follower.moveTo(fish.getX(), fish.getY(), fish.getZ(), random.nextFloat() * 360, 0);
                follower.markSchoolChild();
                level.addFreshEntity(follower);
            }
            children = true;
        }
        if (fish.isInWater()) {
            fish.setAirSupply(300);
        } else if (fish.onGround()) {
            fish.setDeltaMovement(fish.getDeltaMovement().add((random.nextFloat() * 2 - 1) * 0.075, 0.25,
                    (random.nextFloat() * 2 - 1) * 0.075));
            fish.setYRot(random.nextFloat() * 360);
            fish.setOnGround(false);
            if (level.getGameTime() % 5 == 0) fish.playSound(SoundRegistry.FISH_FLOP, 1, 1);
            fish.hurt(fish.damageSources().drown(), 0.5F);
        }
    }

    void save(CompoundTag tag) {
        tag.putBoolean("isLeader", fish.leader);
        tag.putBoolean("spawnedChildren", children);
    }

    void load(CompoundTag tag) {
        fish.leader = tag.getBoolean("isLeader");
        children = tag.getBoolean("spawnedChildren");
    }

    void markSchoolChild() {
        children = true;
    }

    static final class Swim extends MoveControl {
        Swim(EntityModelMob fish) { super(fish); }

        @Override
        public void tick() {
            if (!hasWanted() || mob.getNavigation().isDone()) {
                mob.setSpeed(0);
                return;
            }
            Vec3 delta = new Vec3(wantedX, wantedY, wantedZ).subtract(mob.position());
            Vec3 direction = delta.normalize();
            float yaw = (float) Math.toDegrees(Mth.atan2(delta.z, delta.x)) - 90;
            mob.setYRot(rotlerp(mob.getYRot(), yaw, 90));
            mob.yBodyRot = mob.getYRot();
            float speed = (float) (speedModifier * mob.getAttributeValue(Attributes.MOVEMENT_SPEED));
            mob.setSpeed(Mth.lerp(0.125F, mob.getSpeed(), speed));
            double phase = mob.tickCount + mob.getId();
            double x = Math.cos(Math.toRadians(mob.getYRot()));
            double z = Math.sin(Math.toRadians(mob.getYRot()));
            double wiggle = Math.sin(phase * 0.5) * mob.getBbHeight() * 0.05;
            double lift = Math.sin(phase * 0.75) * 0.0125 * (x + z) + mob.getSpeed() * direction.y * 0.1;
            mob.setDeltaMovement(mob.getDeltaMovement().add(wiggle * x, lift, wiggle * z));
            var look = mob.getLookControl();
            Vec3 point = mob.getEyePosition().add(direction.x * 2, direction.y / Math.max(delta.length(), 1E-6), direction.z * 2);
            if (look.isLookingAtTarget()) {
                point = new Vec3(look.getWantedX(), look.getWantedY(), look.getWantedZ()).lerp(point, 0.125);
            }
            look.setLookAt(point.x, point.y, point.z, 10, 40);
        }
    }
}

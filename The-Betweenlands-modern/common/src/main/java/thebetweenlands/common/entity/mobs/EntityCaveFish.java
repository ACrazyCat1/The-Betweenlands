package thebetweenlands.common.entity.mobs;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.MoveTowardsRestrictionGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.ai.EntityAIFollowTarget;
import thebetweenlands.common.entity.ai.EntityAINearestAttackableTargetNonCreature;
import thebetweenlands.common.registries.SoundRegistry;

public class EntityCaveFish extends EntityModelMob {
    private boolean children;
    private boolean leader;

    public EntityCaveFish(EntityType<? extends EntityCaveFish> type, Level level) {
        super(type, level);
        navigation = new WaterBoundPathNavigation(this, level);
        moveControl = new CaveFishMoveHelper(this);
        setPathfindingMalus(PathType.WALKABLE, -8);
        setPathfindingMalus(PathType.BLOCKED, -8);
        setPathfindingMalus(PathType.WATER, 16);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.4)
                .add(Attributes.ATTACK_DAMAGE, 1);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new RandomStrollGoal(this, 0.5, 5) {
            @Override public boolean canUse() { return leader && super.canUse(); }
            @Override public boolean canContinueToUse() { return leader && super.canContinueToUse(); }
        });
        var closest = new EntityAIFollowTarget.FollowClosest<>(this, EntityCaveFish.class,
                other -> other.getType() == getType() && other.leader, 16);
        goalSelector.addGoal(0, new EntityAIFollowTarget(this, closest, 14, 1, 16, false) {
            @Override public boolean canUse() { return !leader && super.canUse(); }
            @Override public boolean canContinueToUse() { return !leader && super.canContinueToUse(); }
        });
        goalSelector.addGoal(1, new MeleeAttackGoal(this, 0.65, false) {
            @Override public boolean canUse() { return leader && super.canUse(); }
            @Override protected boolean canPerformAttack(LivingEntity target) {
                return isTimeToAttack() && EntityCaveFish.this.distanceToSqr(target) <= 0.75;
            }
        });
        goalSelector.addGoal(2, new AvoidEntityGoal<>(this, EntityCaveFish.class, 10, 0.5, 1,
                other -> other.getType() == getType()));
        goalSelector.addGoal(3, new MoveTowardsRestrictionGoal(this, 0.4));
        goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 6));
        goalSelector.addGoal(5, new RandomLookAroundGoal(this));
        targetSelector.addGoal(0, new EntityAINearestAttackableTargetNonCreature<>(this, EntityCaveFish.class, 0, false, true,
                other -> leader && other.getType() == getType() && other.leader));
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || isNoAi()) return;
        var level = level();
        var random = getRandom();
        if (!leader && level.getGameTime() % 200 == 0) {
            leader = level.getEntitiesOfClass(EntityCaveFish.class, new AABB(blockPosition()).inflate(10),
                    other -> other.getType() == getType() && other.leader).isEmpty();
        }
        if (leader && !children && tickCount % 20 == 0 && level.getNearestPlayer(this, 16) != null) {
            // The original draws a new bound on each iteration.
            for (int i = 0; i < 3 + random.nextInt(4); i++) {
                var follower = (EntityCaveFish) getType().create(level);
                follower.moveTo(getX(), getY(), getZ(), random.nextFloat() * 360, 0);
                follower.markSchoolChild();
                level.addFreshEntity(follower);
            }
            children = true;
        }
        if (isInWater()) {
            setAirSupply(300);
        } else if (onGround()) {
            setDeltaMovement(getDeltaMovement().add((random.nextFloat() * 2 - 1) * 0.075, 0.25,
                    (random.nextFloat() * 2 - 1) * 0.075));
            setYRot(random.nextFloat() * 360);
            setOnGround(false);
            if (level.getGameTime() % 5 == 0) playSound(SoundRegistry.FISH_FLOP, 1, 1);
            hurt(damageSources().drown(), 0.5F);
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("isLeader", leader);
        tag.putBoolean("spawnedChildren", children);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        leader = tag.getBoolean("isLeader");
        children = tag.getBoolean("spawnedChildren");
    }

    private void markSchoolChild() {
        children = true;
    }

    static final class CaveFishMoveHelper extends MoveControl {
        CaveFishMoveHelper(EntityCaveFish fish) { super(fish); }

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

    @Override
    public boolean isPushedByFluid() {
        return false;
    }

    @Override
    public void travel(Vec3 input) {
        if (isEffectiveAi() && isInWater()) {
            moveRelative(0.1F, input);
            move(MoverType.SELF, getDeltaMovement());
            setDeltaMovement(getDeltaMovement().scale(0.75).add(0, getTarget() == null ? -0.003 : 0, 0));
        } else {
            super.travel(input);
        }
    }
}

package thebetweenlands.common.entity.ai;

import java.util.Comparator;
import java.util.EnumSet;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.pathfinder.PathType;

public class EntityAIFollowTarget extends Goal {
    public static class FollowClosest<T extends LivingEntity> implements Supplier<T> {
        private final Mob mob;
        private final Class<T> type;
        private final Predicate<? super T> predicate;
        private final double range;

        public FollowClosest(Mob mob, Class<T> type, double range) {
            this(mob, type, null, range);
        }

        public FollowClosest(Mob mob, Class<T> type, Predicate<? super T> predicate, double range) {
            this.mob = mob;
            this.type = type;
            this.range = range;
            this.predicate = predicate;
        }

        @Override
        public T get() {
            return mob.level()
                    .getEntitiesOfClass(type, mob.getBoundingBox().inflate(range),
                            candidate -> predicate == null ? !candidate.isSpectator() : predicate.test(candidate))
                    .stream()
                    .min(Comparator.comparingDouble(mob::distanceToSqr))
                    .orElse(null);
        }
    }

    protected final Mob taskOwner;
    private final Supplier<? extends LivingEntity> target;
    private final double speed;
    private final float minDist, maxDist;
    private final boolean teleport;
    private float oldWaterCost;
    private int recalculate;

    public EntityAIFollowTarget(Mob mob, Supplier<? extends LivingEntity> target, double speed, float minDist,
            float maxDist, boolean teleport) {
        taskOwner = mob;
        this.target = target;
        this.speed = speed;
        this.minDist = minDist;
        this.maxDist = maxDist;
        this.teleport = teleport;
        setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    protected LivingEntity getTarget() {
        return target.get();
    }

    @Override
    public boolean canUse() {
        LivingEntity entity = getTarget();
        return entity != null && !entity.isSpectator() && taskOwner.distanceToSqr(entity) >= minDist * minDist;
    }

    @Override
    public boolean canContinueToUse() {
        LivingEntity entity = getTarget();
        return entity != null && !taskOwner.getNavigation().isDone()
                && taskOwner.distanceToSqr(entity) > maxDist * maxDist;
    }

    @Override
    public void start() {
        recalculate = 0;
        oldWaterCost = taskOwner.getPathfindingMalus(PathType.WATER);
        taskOwner.setPathfindingMalus(PathType.WATER, 0);
    }

    @Override
    public void stop() {
        taskOwner.getNavigation().stop();
        taskOwner.setPathfindingMalus(PathType.WATER, oldWaterCost);
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        LivingEntity entity = getTarget();
        if (entity == null)
            return;
        taskOwner.getLookControl().setLookAt(entity, 10, taskOwner.getMaxHeadXRot());
        if (--recalculate > 0)
            return;
        recalculate = 10;
        if (taskOwner.getNavigation().moveTo(entity, speed) || !teleport || taskOwner.isLeashed()
                || taskOwner.distanceToSqr(entity) < 144)
            return;
        BlockPos center = BlockPos.containing(entity.getX(), entity.getBoundingBox().minY, entity.getZ());
        for (int x = -2; x <= 2; x++)
            for (int z = -2; z <= 2; z++) {
                if (Math.abs(x) < 2 && Math.abs(z) < 2)
                    continue;
                BlockPos pos = center.offset(x, 0, z);
                if (isTeleportFriendlyBlock(pos)) {
                    taskOwner.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, taskOwner.getYRot(),
                            taskOwner.getXRot());
                    taskOwner.getNavigation().stop();
                    return;
                }
            }
    }

    protected boolean isTeleportFriendlyBlock(BlockPos pos) {
        var level = taskOwner.level();
        return level.getBlockState(pos.below()).isSolidRender(level, pos.below())
                && !level.getBlockState(pos).isCollisionShapeFullBlock(level, pos)
                && !level.getBlockState(pos.above()).isCollisionShapeFullBlock(level, pos.above());
    }
}

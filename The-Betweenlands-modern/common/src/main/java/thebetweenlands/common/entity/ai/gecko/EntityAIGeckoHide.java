package thebetweenlands.common.entity.ai.gecko;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.mobs.EntityGecko;
import thebetweenlands.common.registries.WorldgenRegistry;

public abstract class EntityAIGeckoHide extends Goal {
    protected final EntityGecko gecko;
    private final double speed;
    private Path path;
    private boolean bushBound;
    private BlockPos target;

    protected EntityAIGeckoHide(EntityGecko gecko, double speed) {
        this.gecko = gecko;
        this.speed = speed;
        setFlags(EnumSet.of(Flag.MOVE));
    }

    protected abstract Vec3 getFleeingCausePosition();

    protected abstract boolean shouldFlee();

    @Override
    public boolean canUse() {
        if (gecko.isHiding() || !shouldFlee()) {
            return false;
        }
        Vec3 cause = getFleeingCausePosition();
        target = findNearBush();
        bushBound = target != null;
        if (!bushBound) {
            Vec3 fallback = DefaultRandomPos.getPosAway(gecko, 16, 7, cause == null ? gecko.position() : cause);
            if (fallback == null) {
                return false;
            }
            target = BlockPos.containing(fallback);
            if (cause != null && cause.distanceToSqr(target.getX(), target.getY(), target.getZ())
                    < cause.distanceToSqr(gecko.position())) {
                return false;
            }
        }
        path = gecko.getNavigation().createPath(target, 0);
        if (neighbors(target, gecko.blockPosition())) {
            gecko.setHidingBush(target);
            gecko.startHiding();
            return false;
        }
        if (path == null || path.getEndNode() == null) {
            return false;
        }
        BlockPos end = path.getEndNode().asBlockPos();
        return end.equals(target) || bushBound && neighbors(target, end);
    }

    private static boolean neighbors(BlockPos target, BlockPos pos) {
        return target.distManhattan(pos) == 1;
    }

    private BlockPos findNearBush() {
        BlockPos center = gecko.blockPosition();
        var level = gecko.level();
        var bush = WorldgenRegistry.block("weedwood_bush");
        var bushes = new ArrayList<BlockPos>();

        // Iterate in legacy X/Y/Z order so equally distant bushes keep their original tie order.
        var pos = new BlockPos.MutableBlockPos();
        for (int dx = -8; dx <= 8; dx++) {
            for (int dy = -4; dy <= 4; dy++) {
                for (int dz = -8; dz <= 8; dz++) {
                    pos.setWithOffset(center, dx, dy, dz);
                    BlockPos below = pos.below();
                    if (level.getBlockState(pos).is(bush) && level.getBlockState(below).isSolidRender(level, below)
                            && isUnoccupied(pos)) {
                        bushes.add(pos.immutable());
                    }
                }
            }
        }
        if (bushes.isEmpty()) {
            return null;
        }
        bushes.sort(Comparator.comparingDouble(center::distSqr));
        double nearest = center.distSqr(bushes.getFirst());
        int count = 1;
        while (count < bushes.size() - 1 && center.distSqr(bushes.get(count)) == nearest) {
            count++;
        }
        // The legacy selection includes the final bush when the scan reaches it.
        if (count == bushes.size() - 1) {
            count++;
        }
        return bushes.get(gecko.getRandom().nextInt(count));
    }

    private boolean isUnoccupied(BlockPos pos) {
        return gecko.level().getEntitiesOfClass(EntityGecko.class, new AABB(pos), other -> other != gecko).isEmpty();
    }

    @Override
    public boolean canContinueToUse() {
        return isUnoccupied(target) && !gecko.getNavigation().isDone();
    }

    @Override
    public void start() {
        gecko.getNavigation().moveTo(path, speed);
        gecko.setHidingBush(target);
    }

    @Override
    public void stop() {
        if (bushBound && path.isDone()) {
            gecko.startHiding();
        }
        bushBound = false;
    }
}

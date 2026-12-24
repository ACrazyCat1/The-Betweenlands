package thebetweenlands.common.entity.ai.puppet;

import java.util.EnumSet;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.phys.Vec3;

public class EntityAIGuardHome extends Goal {
    private final PathfinderMob entity;
    private final double speed;
    private final int maxDist;
    private final Supplier<BlockPos> guardedHome;
    private Vec3 destination;

    /** Supply null when unbound, not guarding, or without a guard position. */
    public EntityAIGuardHome(PathfinderMob entity, double speed, int maxDist, Supplier<BlockPos> guardedHome) {
        this.entity = entity;
        this.speed = speed;
        this.maxDist = maxDist;
        this.guardedHome = guardedHome;
        setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        BlockPos home = guardedHome.get();
        if (home == null || Vec3.atLowerCornerOf(home).distanceToSqr(entity.position()) < maxDist * maxDist)
            return false;
        boolean restricted = entity.hasRestriction();
        BlockPos previous = entity.getRestrictCenter();
        int radius = (int) entity.getRestrictRadius();
        entity.restrictTo(home, maxDist);
        try {
            destination = DefaultRandomPos.getPosTowards(entity, 16, 7, Vec3.atCenterOf(home), Math.PI / 2);
        } finally {
            if (restricted)
                entity.restrictTo(previous, radius);
            else
                entity.clearRestriction();
        }
        return destination != null;
    }

    @Override
    public boolean canContinueToUse() {
        return !entity.getNavigation().isDone();
    }

    @Override
    public void start() {
        entity.getNavigation().moveTo(destination.x, destination.y, destination.z, speed);
    }
}

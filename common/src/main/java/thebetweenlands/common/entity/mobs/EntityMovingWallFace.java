package thebetweenlands.common.entity.mobs;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public abstract class EntityMovingWallFace extends EntityWallFace {
    protected EntityMovingWallFace(EntityType<? extends EntityMovingWallFace> type, Level level) {
        super(type, level);
    }

    protected class AITrackTarget extends Goal {
        private final double range;

        protected AITrackTarget(double range) {
            this.range = range;
            setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return isAnchored() && getTarget() != null && distanceToSqr(getTarget()) <= range * range;
        }

        @Override
        public void tick() {
            var target = getTarget();
            if (target == null) return;
            getLookControl().setLookAt(target, 30, 30);
            if (tickCount % 10 != 0) return;
            Vec3 delta = target.position().subtract(Vec3.atCenterOf(anchor));
            var side = Direction.getNearest(delta.x, delta.y, delta.z);
            if (side != facing && moveToAnchor(anchor, side)) return;
            var best = anchor;
            double distance = target.distanceToSqr(Vec3.atCenterOf(anchor));
            for (var candidate : BlockPos.withinManhattan(anchor, 1, 1, 1)) {
                double score = target.distanceToSqr(Vec3.atCenterOf(candidate));
                if (score < distance && canResideInBlock(candidate, facing)) {
                    best = candidate.immutable();
                    distance = score;
                }
            }
            if (!best.equals(anchor)) moveToAnchor(best, facing);
        }
    }
}

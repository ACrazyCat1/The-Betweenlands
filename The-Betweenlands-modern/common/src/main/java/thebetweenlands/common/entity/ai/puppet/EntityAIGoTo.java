package thebetweenlands.common.entity.ai.puppet;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;

public class EntityAIGoTo extends PuppetPathGoal {
    protected BlockPos pos;
    protected Path path;
    protected double speed;

    public EntityAIGoTo(Mob mob, double speed) {
        super(mob);
        this.speed = speed;
    }

    public void setTarget(BlockPos pos) {
        this.pos = pos;
        failedPathFindingPenalty = 0;
        taskOwner.getNavigation().stop();
    }

    @Override
    public boolean canUse() {
        if (pos == null)
            return false;
        if (--delayCounter > 0)
            return true;
        path = taskOwner.getNavigation().createPath(pos, 0);
        delayCounter = 4 + taskOwner.getRandom().nextInt(7);
        return path != null;
    }

    @Override
    public boolean canContinueToUse() {
        return pos != null;
    }

    @Override
    public void start() {
        taskOwner.getNavigation().moveTo(path, speed);
        delayCounter = 0;
    }

    @Override
    public void stop() {
        taskOwner.getNavigation().stop();
    }

    @Override
    public void tick() {
        if (pos == null)
            return;
        Vec3 center = Vec3.atCenterOf(pos);
        taskOwner.getLookControl().setLookAt(center.x, center.y, center.z, 30, 30);
        double distance = taskOwner.distanceToSqr(Vec3.atLowerCornerOf(pos));
        if (distance < 1) {
            pos = null;
            return;
        }
        move(center, distance, speed, 1);
    }
}

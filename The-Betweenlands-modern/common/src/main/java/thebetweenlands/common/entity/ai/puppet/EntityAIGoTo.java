package thebetweenlands.common.entity.ai.puppet;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;

public class EntityAIGoTo extends Goal {
    protected final Mob taskOwner;
    protected int delayCounter;
    protected int failedPathFindingPenalty;
    protected BlockPos pos;
    protected Path path;
    protected double speed;

    public EntityAIGoTo(Mob mob, double speed) {
        taskOwner = mob;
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
    public boolean requiresUpdateEveryTick() {
        return true;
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
        if (--delayCounter > 0)
            return;
        delayCounter = 2 + taskOwner.getRandom().nextInt(5) + failedPathFindingPenalty;
        var navigation = taskOwner.getNavigation();
        Path current = navigation.getPath();
        Node end = current == null ? null : current.getEndNode();
        if (end != null && center.distanceToSqr(end.x, end.y, end.z) < 1)
            failedPathFindingPenalty = 0;
        else
            failedPathFindingPenalty += 6;
        if (distance > 1024)
            delayCounter += 6;
        else if (distance > 256)
            delayCounter += 3;
        if (!navigation.moveTo(center.x, center.y, center.z, speed))
            delayCounter += 15;
    }
}

package thebetweenlands.common.entity.ai.puppet;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;

abstract class PuppetPathGoal extends Goal {
    protected final Mob taskOwner;
    protected int delayCounter;
    protected int failedPathFindingPenalty;

    protected PuppetPathGoal(Mob mob) {
        taskOwner = mob;
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    protected void move(Vec3 destination, double distance, double speed, double tolerance) {
        if (--delayCounter > 0)
            return;
        delayCounter = 2 + taskOwner.getRandom().nextInt(5) + failedPathFindingPenalty;
        var navigation = taskOwner.getNavigation();
        Path path = navigation.getPath();
        Node end = path == null ? null : path.getEndNode();
        if (end != null && destination.distanceToSqr(end.x, end.y, end.z) < tolerance)
            failedPathFindingPenalty = 0;
        else
            failedPathFindingPenalty += 6;
        if (distance > 1024)
            delayCounter += 6;
        else if (distance > 256)
            delayCounter += 3;
        if (!navigation.moveTo(destination.x, destination.y, destination.z, speed))
            delayCounter += 15;
    }
}

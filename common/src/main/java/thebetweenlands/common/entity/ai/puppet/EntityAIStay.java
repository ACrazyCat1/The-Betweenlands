package thebetweenlands.common.entity.ai.puppet;

import java.util.EnumSet;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;

public class EntityAIStay extends Goal {
    protected final Mob taskOwner;
    protected int delayCounter;
    protected int failedPathFindingPenalty;
    protected boolean stay;
    protected Vec3 pos;

    public EntityAIStay(Mob mob) {
        taskOwner = mob;
        setFlags(EnumSet.of(Flag.MOVE));
    }

    public void setStay(boolean stay) {
        this.stay = stay;
        pos = taskOwner.position();
    }

    public boolean getStay() {
        return stay;
    }

    @Override
    public boolean canUse() {
        return stay;
    }

    @Override
    public boolean canContinueToUse() {
        return stay;
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        if (pos == null)
            return;
        double distance = taskOwner.distanceToSqr(pos);
        if (distance <= 1) {
            taskOwner.getNavigation().stop();
            return;
        }
        if (--delayCounter > 0)
            return;
        delayCounter = 2 + taskOwner.getRandom().nextInt(5) + failedPathFindingPenalty;
        var navigation = taskOwner.getNavigation();
        Path current = navigation.getPath();
        Node end = current == null ? null : current.getEndNode();
        if (end != null && pos.distanceToSqr(end.x, end.y, end.z) < 2)
            failedPathFindingPenalty = 0;
        else
            failedPathFindingPenalty += 6;
        if (distance > 1024)
            delayCounter += 6;
        else if (distance > 256)
            delayCounter += 3;
        if (!navigation.moveTo(pos.x, pos.y, pos.z, 0.75))
            delayCounter += 15;
    }
}

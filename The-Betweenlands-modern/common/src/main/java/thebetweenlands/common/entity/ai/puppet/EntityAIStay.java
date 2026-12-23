package thebetweenlands.common.entity.ai.puppet;

import java.util.EnumSet;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.Vec3;

public class EntityAIStay extends PuppetPathGoal {
    protected boolean stay;
    protected Vec3 pos;

    public EntityAIStay(Mob mob) {
        super(mob);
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
    public void tick() {
        if (pos == null)
            return;
        double distance = taskOwner.distanceToSqr(pos);
        if (distance > 1)
            move(pos, distance, 0.75, 2);
        else
            taskOwner.getNavigation().stop();
    }
}

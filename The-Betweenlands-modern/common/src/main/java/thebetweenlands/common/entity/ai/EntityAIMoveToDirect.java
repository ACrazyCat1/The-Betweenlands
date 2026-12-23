package thebetweenlands.common.entity.ai;

import java.util.EnumSet;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public abstract class EntityAIMoveToDirect<T extends Mob> extends Goal {
    protected final T entity;
    protected double speed;

    public EntityAIMoveToDirect(T entity, double speed) {
        this.entity = entity;
        this.speed = speed;
        // Reserve TARGET on the movement selector for legacy bit 256. Target selection runs separately.
        setFlags(EnumSet.of(Flag.TARGET));
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    @Override
    public boolean canUse() {
        return getTarget() != null;
    }

    @Override
    public boolean canContinueToUse() {
        return false;
    }

    @Override
    public void tick() {
        Vec3 pos = getTarget();
        if (pos != null)
            entity.getMoveControl().setWantedPosition(pos.x, pos.y, pos.z, speed);
    }

    protected abstract Vec3 getTarget();
}

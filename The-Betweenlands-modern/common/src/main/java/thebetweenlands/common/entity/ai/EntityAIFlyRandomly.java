package thebetweenlands.common.entity.ai;

import java.util.EnumSet;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.Goal;

public class EntityAIFlyRandomly<T extends Mob> extends Goal {
    protected final T entity;
    protected double distanceMultiplier = 1;

    public EntityAIFlyRandomly(T entity) {
        this.entity = entity;
        setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        MoveControl control = entity.getMoveControl();
        if (!control.hasWanted())
            return true;
        double distance = entity.distanceToSqr(control.getWantedX(), control.getWantedY(), control.getWantedZ());
        return distance < 1 || distance > 3600;
    }

    @Override
    public boolean canContinueToUse() {
        return false;
    }

    @Override
    public void start() {
        RandomSource random = entity.getRandom();
        entity.getMoveControl().setWantedPosition(getTargetX(random, distanceMultiplier),
                getTargetY(random, distanceMultiplier), getTargetZ(random, distanceMultiplier), getFlightSpeed());
    }

    @Override
    public void tick() {
        if (entity.getMoveControl() instanceof FlightControl flight) {
            distanceMultiplier = flight.isBlocked() ? Math.max(distanceMultiplier - 0.04F, 0.1)
                                                    : Math.min(distanceMultiplier + 0.15F, 1);
        }
    }

    public interface FlightControl {
        boolean isBlocked();
    }

    protected double getFlightSpeed() {
        return 1;
    }

    protected double getTargetX(RandomSource random, double multiplier) {
        return entity.getX() + (random.nextFloat() * 2 - 1) * 16 * multiplier;
    }

    protected double getTargetY(RandomSource random, double multiplier) {
        return entity.getY() + (random.nextFloat() * 2 - 1) * 16 * multiplier;
    }

    protected double getTargetZ(RandomSource random, double multiplier) {
        return entity.getZ() + (random.nextFloat() * 2 - 1) * 16 * multiplier;
    }
}

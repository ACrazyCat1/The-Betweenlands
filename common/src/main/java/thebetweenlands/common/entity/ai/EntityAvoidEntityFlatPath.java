package thebetweenlands.common.entity.ai;

import java.util.function.Predicate;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.PathfinderMob;

public class EntityAvoidEntityFlatPath<T extends Entity> extends EntityAIBLAvoidEntity {
    private final Class<T> type;
    private final Predicate<? super T> selector;

    public EntityAvoidEntityFlatPath(
            PathfinderMob mob, Class<T> type, float range, double farSpeed, double nearSpeed) {
        this(mob, type, t -> true, range, farSpeed, nearSpeed);
    }

    public EntityAvoidEntityFlatPath(PathfinderMob mob, Class<T> type, Predicate<? super T> selector, float range,
            double farSpeed, double nearSpeed) {
        super(mob, type, range, farSpeed, nearSpeed);
        this.type = type;
        this.selector = selector;
    }

    @Override
    protected Entity findThreat() {
        return entity.level()
                .getEntitiesOfClass(type, entity.getBoundingBox().inflate(range, 3, range),
                        candidate
                        -> candidate.isAlive() && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(candidate)
                                && entity.getSensing().hasLineOfSight(candidate) && !entity.isAlliedTo(candidate)
                                && selector.test(candidate))
                .stream()
                .findFirst()
                .orElse(null);
    }

    @Override
    protected int verticalRange() {
        return 1;
    }

    @Override
    protected double nearDistanceSquared() {
        return 64;
    }
}

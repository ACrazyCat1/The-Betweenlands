package thebetweenlands.common.entity.ai;

import java.util.EnumSet;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;

public class EntityAIBLAvoidEntity extends Goal {
    protected final PathfinderMob entity;
    protected final float range;
    private final double farSpeed, nearSpeed;
    private Class<? extends Entity> type;
    private Entity threat;
    private Path path;

    public EntityAIBLAvoidEntity(
            PathfinderMob entity, Class<? extends Entity> type, float range, double farSpeed, double nearSpeed) {
        this.entity = entity;
        this.type = type;
        this.range = range;
        this.farSpeed = farSpeed;
        this.nearSpeed = nearSpeed;
        setFlags(EnumSet.of(Flag.MOVE));
    }

    public void setTargetEntityClass(Class<? extends Entity> type) {
        this.type = type;
    }

    protected Entity findThreat() {
        if (type == Player.class) {
            if (entity instanceof TamableAnimal pet && pet.isTame())
                return null;
            return entity.level().getNearestPlayer(entity, range);
        }
        return entity.level()
                .getEntitiesOfClass(type, entity.getBoundingBox().inflate(range, 3, range),
                        candidate -> candidate.isAlive() && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(candidate))
                .stream()
                .findFirst()
                .orElse(null);
    }

    protected int verticalRange() {
        return 7;
    }

    protected double nearDistanceSquared() {
        return 49;
    }

    @Override
    public boolean canUse() {
        threat = findThreat();
        if (threat == null)
            return false;
        Vec3 pos = DefaultRandomPos.getPosAway(entity, 16, verticalRange(), threat.position());
        if (pos == null || threat.distanceToSqr(pos) < threat.distanceToSqr(entity))
            return false;
        path = entity.getNavigation().createPath(pos.x, pos.y, pos.z, 0);
        return path != null;
    }

    @Override
    public boolean canContinueToUse() {
        return !entity.getNavigation().isDone();
    }

    @Override
    public void start() {
        entity.getNavigation().moveTo(path, farSpeed);
    }

    @Override
    public void stop() {
        threat = null;
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        entity.getNavigation().setSpeedModifier(
                entity.distanceToSqr(threat) < nearDistanceSquared() ? nearSpeed : farSpeed);
    }
}

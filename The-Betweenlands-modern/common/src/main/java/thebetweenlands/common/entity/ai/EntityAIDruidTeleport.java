package thebetweenlands.common.entity.ai;

import java.util.Comparator;
import java.util.EnumSet;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;

public class EntityAIDruidTeleport extends Goal {
    private final PathfinderMob druid;
    private final BooleanSupplier canTeleport;
    private final Consumer<Entity> teleportNearEntity;
    private Player target;

    public EntityAIDruidTeleport(
            PathfinderMob druid, BooleanSupplier canTeleport, Consumer<Entity> teleportNearEntity) {
        this.druid = druid;
        this.canTeleport = canTeleport;
        this.teleportNearEntity = teleportNearEntity;
        setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        if (!canTeleport.getAsBoolean() || druid.getRandom().nextFloat() >= 0.4F)
            return false;
        target = druid.level()
                         .getEntitiesOfClass(Player.class, druid.getBoundingBox().inflate(24, 10, 24),
                                 player -> player.onGround() && !player.getAbilities().invulnerable)
                         .stream()
                         .min(Comparator.comparingDouble(druid::distanceToSqr))
                         .orElse(null);
        return target != null;
    }

    @Override
    public void start() {
        teleportNearEntity.accept(target);
    }

    @Override
    public boolean canContinueToUse() {
        return false;
    }

    @Override
    public void stop() {
        target = null;
    }
}

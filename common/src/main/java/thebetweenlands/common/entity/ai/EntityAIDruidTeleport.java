package thebetweenlands.common.entity.ai;

import java.util.Comparator;
import java.util.EnumSet;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import thebetweenlands.common.entity.mobs.EntityDarkDruid;

public class EntityAIDruidTeleport extends Goal {
    private final EntityDarkDruid druid;
    private Player target;

    public EntityAIDruidTeleport(EntityDarkDruid druid) {
        this.druid = druid;
        setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        if (!druid.canTeleport() || druid.getRandom().nextFloat() >= 0.4F)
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
        druid.teleportNearEntity(target);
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

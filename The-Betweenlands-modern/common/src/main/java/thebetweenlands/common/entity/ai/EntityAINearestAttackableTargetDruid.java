package thebetweenlands.common.entity.ai;

import java.util.function.IntSupplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.player.Player;

public class EntityAINearestAttackableTargetDruid extends EntityAINearestAttackableTargetNonCreature<Player> {
    private final IntSupplier attackCounter;

    public EntityAINearestAttackableTargetDruid(PathfinderMob druid, IntSupplier attackCounter) {
        super(druid, Player.class, 10, true, false,
                player -> (player.onGround() || player.isPassenger()) && attackCounter.getAsInt() == 0);
        this.attackCounter = attackCounter;
    }

    @Override
    protected double getFollowDistance() {
        return 7;
    }

    @Override
    public boolean canContinueToUse() {
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive()
                && (attackCounter.getAsInt() != 0 || target.onGround() || target.isPassenger());
    }
}

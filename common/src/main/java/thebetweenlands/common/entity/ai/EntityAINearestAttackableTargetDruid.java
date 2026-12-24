package thebetweenlands.common.entity.ai;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import thebetweenlands.common.entity.mobs.EntityDarkDruid;

public class EntityAINearestAttackableTargetDruid extends EntityAINearestAttackableTargetNonCreature<Player> {
    private final EntityDarkDruid druid;

    public EntityAINearestAttackableTargetDruid(EntityDarkDruid druid) {
        super(druid, Player.class, 10, true, false,
                player -> (player.onGround() || player.isPassenger()) && druid.getAttackCounter() == 0);
        this.druid = druid;
    }

    @Override
    protected double getFollowDistance() {
        return 7;
    }

    @Override
    public boolean canContinueToUse() {
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive()
                && (druid.getAttackCounter() != 0 || target.onGround() || target.isPassenger());
    }
}

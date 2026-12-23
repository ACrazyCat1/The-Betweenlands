package thebetweenlands.common.entity.ai;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;

/** TargetGoal in 1.21 supports any Mob, including those without PathfinderMob navigation. */
public abstract class EntityAITargetNonCreature extends TargetGoal {
    protected final boolean checkSight;

    public EntityAITargetNonCreature(Mob mob, boolean checkSight) {
        this(mob, checkSight, false);
    }

    public EntityAITargetNonCreature(Mob mob, boolean checkSight, boolean nearbyOnly) {
        super(mob, checkSight, nearbyOnly);
        this.checkSight = checkSight;
        setUnseenMemoryTicks(60);
    }

    public static boolean isSuitableTarget(
            Mob mob, LivingEntity target, boolean includeInvincibles, boolean sight) {
        if (target == null || target == mob || !target.isAlive() || !mob.canAttackType(target.getType())
                || mob.isAlliedTo(target))
            return false;
        if (mob instanceof OwnableEntity owned && target.getUUID().equals(owned.getOwnerUUID()))
            return false;
        if (!includeInvincibles && target instanceof Player player && player.getAbilities().invulnerable)
            return false;
        return !sight || mob.getSensing().hasLineOfSight(target);
    }

    protected boolean isSuitableTarget(LivingEntity target, boolean includeInvincibles) {
        return isSuitableTarget(mob, target, includeInvincibles, checkSight)
                && canAttack(target, TargetingConditions.forNonCombat().ignoreLineOfSight());
    }
}

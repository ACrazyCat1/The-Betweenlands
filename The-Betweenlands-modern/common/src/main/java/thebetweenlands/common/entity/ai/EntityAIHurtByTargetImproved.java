package thebetweenlands.common.entity.ai;

import java.util.EnumSet;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.phys.AABB;

public class EntityAIHurtByTargetImproved extends TargetGoal {
    private final TargetingConditions conditions = TargetingConditions.forCombat().ignoreLineOfSight();
    private final boolean callsHelp;
    private int lastHurtTimestamp;

    public EntityAIHurtByTargetImproved(PathfinderMob mob, boolean callsHelp) {
        super(mob, false);
        this.callsHelp = callsHelp;
        setFlags(EnumSet.of(Flag.TARGET));
    }

    @Override
    public boolean canUse() {
        LivingEntity attacker = mob.getLastHurtByMob();
        return attacker != null && mob.getLastHurtByMobTimestamp() != lastHurtTimestamp
                && canAttack(attacker, conditions);
    }

    @Override
    public void start() {
        LivingEntity attacker = mob.getLastHurtByMob();
        lastHurtTimestamp = mob.getLastHurtByMobTimestamp();
        mob.setTarget(attacker);
        if (callsHelp && attacker != null) {
            double range = getFollowDistance();
            AABB area = new AABB(mob.position(), mob.position().add(1, 1, 1)).inflate(range, 10, range);
            // Several species share one Java class in the modern registry.
            for (Mob ally : mob.level().getEntitiesOfClass(mob.getClass(), area)) {
                if (ally != mob && ally != attacker && ally.getType() == mob.getType() && ally.getTarget() == null
                        && !ally.isAlliedTo(attacker))
                    ally.setTarget(attacker);
            }
        }
        super.start();
    }

    @Override
    public void stop() {
        targetMob = null;
    }
}

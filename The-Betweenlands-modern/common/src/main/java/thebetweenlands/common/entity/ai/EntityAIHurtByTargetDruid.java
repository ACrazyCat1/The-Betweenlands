package thebetweenlands.common.entity.ai;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import thebetweenlands.common.entity.mobs.EntityDarkDruid;

public class EntityAIHurtByTargetDruid extends HurtByTargetGoal {
    private final EntityDarkDruid druid;

    public EntityAIHurtByTargetDruid(EntityDarkDruid druid) {
        super(druid);
        setAlertOthers();
        this.druid = druid;
    }

    @Override
    public boolean canUse() {
        LivingEntity target = mob.getLastHurtByMob();
        return super.canUse() && target != null && (target.onGround() || target.isPassenger())
                && druid.getAttackCounter() == 0;
    }

    @Override
    protected void alertOther(Mob ally, LivingEntity attacker) {
        if (ally.getType() == mob.getType())
            super.alertOther(ally, attacker);
    }

    @Override
    public boolean canContinueToUse() {
        LivingEntity target = mob.getTarget();
        return super.canContinueToUse()
                && (druid.getAttackCounter() != 0 || target != null && (target.onGround() || target.isPassenger()));
    }
}

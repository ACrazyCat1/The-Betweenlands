package thebetweenlands.common.entity.ai;

import java.util.function.IntSupplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;

public class EntityAIHurtByTargetDruid extends HurtByTargetGoal {
    private final IntSupplier attackCounter;

    public EntityAIHurtByTargetDruid(PathfinderMob druid, IntSupplier attackCounter) {
        super(druid);
        this.attackCounter = attackCounter;
        setAlertOthers();
    }

    @Override
    public boolean canUse() {
        LivingEntity target = mob.getLastHurtByMob();
        return super.canUse() && target != null && (target.onGround() || target.isPassenger())
                && attackCounter.getAsInt() == 0;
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
                && (attackCounter.getAsInt() != 0 || target != null && (target.onGround() || target.isPassenger()));
    }
}

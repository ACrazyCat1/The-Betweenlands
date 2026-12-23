package thebetweenlands.common.entity.ai;

import net.minecraft.world.entity.ai.goal.Goal;
import thebetweenlands.common.entity.mobs.EntityPeatMummy;

public class EntityAIPeatMummyCharge extends Goal {
    private final EntityPeatMummy mummy;
    private int chargingCooldown;
    private int chargingTime;

    public EntityAIPeatMummyCharge(EntityPeatMummy mummy) {
        this.mummy = mummy;
        chargingCooldown = mummy.getMaxChargingCooldown();
    }

    @Override
    public boolean canUse() {
        return mummy.getTarget() != null && mummy.getSpawningProgress() == 1;
    }

    @Override
    public boolean canContinueToUse() {
        return mummy.getTarget() != null;
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        if (!mummy.isCharging()) {
            if (chargingCooldown == 0)
                stop();
            if (chargingCooldown > 0 && mummy.getTarget() != null)
                chargingCooldown--;
            if (chargingCooldown <= 0)
                mummy.startCharging();
        } else if (!mummy.isPreparing() && ++chargingTime >= mummy.getChargingTime())
            mummy.stopCharging();
    }

    @Override
    public void stop() {
        chargingTime = 0;
        int cooldown = mummy.getMaxChargingCooldown();
        chargingCooldown = cooldown + mummy.level().random.nextInt(cooldown / 2 + 1);
    }
}

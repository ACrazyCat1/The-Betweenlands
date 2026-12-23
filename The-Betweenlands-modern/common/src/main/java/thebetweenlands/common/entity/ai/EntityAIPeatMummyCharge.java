package thebetweenlands.common.entity.ai;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;

public class EntityAIPeatMummyCharge extends Goal {
    public interface ChargeState {
        int getMaxChargingCooldown();
        double getChargingTime();
        float getSpawningProgress();
        boolean isCharging();
        boolean isPreparing();
        void startCharging();
        void stopCharging();
    }
    private final Mob mummy;
    private final ChargeState state;
    private int chargingCooldown;
    private int chargingTime;

    public EntityAIPeatMummyCharge(Mob mummy, ChargeState state) {
        this.mummy = mummy;
        this.state = state;
        chargingCooldown = state.getMaxChargingCooldown();
    }

    @Override
    public boolean canUse() {
        return mummy.getTarget() != null && state.getSpawningProgress() == 1;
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
        if (!state.isCharging()) {
            if (chargingCooldown == 0)
                stop();
            if (chargingCooldown > 0 && mummy.getTarget() != null)
                chargingCooldown--;
            if (chargingCooldown <= 0)
                state.startCharging();
        } else if (!state.isPreparing() && ++chargingTime >= state.getChargingTime())
            state.stopCharging();
    }

    @Override
    public void stop() {
        chargingTime = 0;
        int cooldown = state.getMaxChargingCooldown();
        chargingCooldown = cooldown + mummy.level().random.nextInt(cooldown / 2 + 1);
    }
}

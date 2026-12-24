package thebetweenlands.common.entity.ai;

import java.util.EnumSet;
import java.util.function.BooleanSupplier;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;

public class EntityAIJumpRandomly extends Goal {
    private final Mob mob;
    private final int chance;
    private final BooleanSupplier condition;

    public EntityAIJumpRandomly(Mob mob, int chance, BooleanSupplier condition) {
        this.mob = mob;
        this.chance = chance;
        this.condition = condition;
        setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        return mob.isAlive() && mob.getRandom().nextInt(chance) == 0 && condition.getAsBoolean();
    }

    @Override
    public void start() {
        mob.getJumpControl().jump();
    }

    @Override
    public boolean canContinueToUse() {
        return false;
    }
}

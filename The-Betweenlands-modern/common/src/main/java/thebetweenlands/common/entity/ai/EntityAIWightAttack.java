package thebetweenlands.common.entity.ai;

import java.util.EnumSet;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import thebetweenlands.common.entity.mobs.EntityWight;

public class EntityAIWightAttack extends MeleeAttackGoal {
    private final EntityWight wight;

    public EntityAIWightAttack(EntityWight wight, double speed, boolean longMemory) {
        super(wight, speed, longMemory);
        this.wight = wight;
        setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        return super.canUse() && !wight.isHiding() && !wight.isVolatile();
    }

    @Override
    public boolean canContinueToUse() {
        return super.canContinueToUse() && !wight.isHiding() && !wight.isVolatile();
    }
}

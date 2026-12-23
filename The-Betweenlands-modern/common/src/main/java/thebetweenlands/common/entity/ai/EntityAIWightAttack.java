package thebetweenlands.common.entity.ai;

import java.util.EnumSet;
import java.util.function.BooleanSupplier;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;

public class EntityAIWightAttack extends MeleeAttackGoal {
    private final BooleanSupplier hiding;
    private final BooleanSupplier volatileForm;

    public EntityAIWightAttack(PathfinderMob wight, double speed, boolean longMemory, BooleanSupplier hiding,
            BooleanSupplier volatileForm) {
        super(wight, speed, longMemory);
        this.hiding = hiding;
        this.volatileForm = volatileForm;
        setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        return super.canUse() && !hiding.getAsBoolean() && !volatileForm.getAsBoolean();
    }

    @Override
    public boolean canContinueToUse() {
        return super.canContinueToUse() && !hiding.getAsBoolean() && !volatileForm.getAsBoolean();
    }
}

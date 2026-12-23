package thebetweenlands.common.entity.ai;

import java.util.function.Predicate;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;

public class EntityAINearestAttackableSmellyTarget<T extends LivingEntity>
        extends EntityAINearestAttackableTargetNonCreature<T> {
    private final Predicate<LivingEntity> smelly;

    public EntityAINearestAttackableSmellyTarget(
            PathfinderMob mob, Class<T> type, boolean sight, Predicate<LivingEntity> smelly) {
        super(mob, type, 10, sight, false, smelly);
        this.smelly = smelly;
    }

    @Override
    public boolean canContinueToUse() {
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && smelly.test(target);
    }
}

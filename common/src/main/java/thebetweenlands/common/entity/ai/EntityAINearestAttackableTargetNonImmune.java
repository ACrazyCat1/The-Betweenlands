package thebetweenlands.common.entity.ai;

import java.util.function.Predicate;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;

public class EntityAINearestAttackableTargetNonImmune<T extends LivingEntity>
        extends EntityAINearestAttackableTargetNonCreature<T> {
    private final Predicate<LivingEntity> immune;

    public EntityAINearestAttackableTargetNonImmune(PathfinderMob mob, Class<T> type, int chance, boolean sight,
            boolean nearby, Predicate<? super T> selector, Predicate<LivingEntity> immune) {
        super(mob, type, chance, sight, nearby,
                target -> (selector == null || selector.test(target)) && !immune.test(target));
        this.immune = immune;
    }

    @Override
    public boolean canContinueToUse() {
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && !immune.test(target);
    }
}

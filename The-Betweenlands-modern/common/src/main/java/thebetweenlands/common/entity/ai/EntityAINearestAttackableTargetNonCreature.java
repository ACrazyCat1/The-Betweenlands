package thebetweenlands.common.entity.ai;

import java.util.Comparator;
import java.util.EnumSet;
import java.util.function.Predicate;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

public class EntityAINearestAttackableTargetNonCreature<T extends LivingEntity> extends EntityAITargetNonCreature {
    protected final Class<T> targetClass;
    private final int chance;
    private final Predicate<? super T> filter;
    protected T targetEntity;

    public EntityAINearestAttackableTargetNonCreature(Mob mob, Class<T> type, boolean sight) {
        this(mob, type, sight, false);
    }

    public EntityAINearestAttackableTargetNonCreature(Mob mob, Class<T> type, boolean sight, boolean nearby) {
        this(mob, type, 10, sight, nearby, null);
    }

    public EntityAINearestAttackableTargetNonCreature(
            Mob mob, Class<T> type, int chance, boolean sight, boolean nearby, Predicate<? super T> filter) {
        super(mob, sight, nearby);
        targetClass = type;
        this.chance = chance;
        this.filter = filter;
        setFlags(EnumSet.of(Flag.TARGET));
    }

    @Override
    public boolean canUse() {
        if (chance > 0 && mob.getRandom().nextInt(chance) != 0)
            return false;
        double range = getFollowDistance();
        AABB area = Player.class.isAssignableFrom(targetClass) ? mob.getBoundingBox().inflate(range)
                                                               : getTargetableArea(range);
        targetEntity =
                mob.level()
                        .getEntitiesOfClass(targetClass, area,
                                candidate
                                -> !candidate.isSpectator() && (filter == null || filter.test(candidate))
                                        && isSuitableTarget(candidate, false) && inPlayerRange(candidate, range))
                        .stream()
                        .min(Comparator.comparingDouble(mob::distanceToSqr))
                        .orElse(null);
        return targetEntity != null;
    }

    private boolean inPlayerRange(T candidate, double range) {
        if (!(candidate instanceof Player player))
            return true;
        double visibleRange = range * player.getVisibilityPercent(mob);
        return player.distanceToSqr(mob.getX(), mob.getEyeY(), mob.getZ()) <= visibleRange * visibleRange;
    }

    protected AABB getTargetableArea(double range) {
        return mob.getBoundingBox().inflate(range, 4, range);
    }

    @Override
    public void start() {
        mob.setTarget(targetEntity);
        super.start();
    }
}

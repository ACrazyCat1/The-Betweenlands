package thebetweenlands.common.entity.ai;

import java.util.EnumSet;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;

public class EntityAIApproachItem extends Goal {
    private final PathfinderMob mob;
    private final double farSpeed, nearSpeed;
    private final float range;
    private final ItemStack item;
    private final boolean ignoreDamage;
    private final int distractionTime;
    private int distractionTicks;
    private ItemEntity target;
    private Vec3 position;
    private Path path;

    public EntityAIApproachItem(
            PathfinderMob mob, Item item, int time, float range, double farSpeed, double nearSpeed) {
        this(mob, new ItemStack(item), time, range, farSpeed, nearSpeed, true);
    }

    public EntityAIApproachItem(PathfinderMob mob, ItemStack item, int time, float range, double farSpeed,
            double nearSpeed, boolean ignoreDamage) {
        this.mob = mob;
        this.item = item;
        this.range = range;
        this.farSpeed = farSpeed;
        this.nearSpeed = nearSpeed;
        this.ignoreDamage = ignoreDamage;
        distractionTime = time;
        setFlags(EnumSet.of(Flag.MOVE));
    }

    private boolean matches(ItemEntity candidate) {
        ItemStack stack = candidate.getItem();
        return candidate.isAlive() && candidate.distanceTo(mob) <= range && ItemStack.isSameItem(stack, item)
                && (ignoreDamage || stack.getDamageValue() == item.getDamageValue());
    }

    @Override
    public boolean canUse() {
        var items = mob.level().getEntitiesOfClass(
                ItemEntity.class, mob.getBoundingBox().inflate(range, 3, range), this::matches);
        if (items.isEmpty())
            return false;
        target = items.getFirst();
        updatePath();
        return path != null;
    }

    private void updatePath() {
        position = target.position();
        path = mob.getNavigation().createPath(position.x, position.y, position.z, 0);
    }

    @Override
    public boolean canContinueToUse() {
        return target != null && ((path != null && target.isAlive()) || !mob.getNavigation().isDone());
    }

    @Override
    public void start() {
        mob.getNavigation().moveTo(path, farSpeed);
        distractionTicks = 0;
    }

    @Override
    public void stop() {
        target = null;
        mob.getNavigation().stop();
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        if (target == null)
            return;
        if (target.distanceToSqr(position) > 0.25) {
            updatePath();
            mob.getNavigation().moveTo(path, farSpeed);
        }
        float distance = mob.distanceTo(target);
        mob.getNavigation().setSpeedModifier(distance < 4 ? getNearSpeed() : getFarSpeed());
        if (distance < 2 && ++distractionTicks > getDistractionTime()) {
            target.discard();
            onPickup();
            stop();
        }
    }

    protected double getNearSpeed() {
        return nearSpeed;
    }

    protected double getFarSpeed() {
        return farSpeed;
    }

    protected int getDistractionTime() {
        return distractionTime;
    }

    protected void onPickup() {
    }
}

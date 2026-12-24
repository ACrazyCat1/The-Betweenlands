package thebetweenlands.common.entity.ai.puppet;

import java.util.EnumSet;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.ai.goal.WrappedGoal;

public class EntityAIPuppet extends Goal {
    private final LivingEntity owner;
    private final Supplier<? extends Entity> puppeteer;
    private final Function<LivingEntity, Entity> controller;
    private final GoalSelector tasks;

    public EntityAIPuppet(
            LivingEntity owner, Supplier<? extends Entity> puppeteer, Function<LivingEntity, Entity> controller) {
        this.owner = owner;
        this.puppeteer = puppeteer;
        this.controller = controller;
        tasks = new GoalSelector(() -> owner.level().getProfiler()) {
            @Override
            public void addGoal(int priority, Goal goal) {
                super.addGoal(priority, goal);
                refreshFlags();
            }
            @Override
            public void removeGoal(Goal goal) {
                super.removeGoal(goal);
                refreshFlags();
            }
        };
    }

    private void refreshFlags() {
        EnumSet<Flag> flags = EnumSet.noneOf(Flag.class);
        for (WrappedGoal task : tasks.getAvailableGoals()) flags.addAll(task.getFlags());
        setFlags(flags);
    }

    public GoalSelector getSubTasks() {
        return tasks;
    }

    @Override
    public boolean canUse() {
        return true;
    }

    @Override
    public boolean canContinueToUse() {
        return true;
    }

    @Override
    public boolean isInterruptable() {
        return getFlags().isEmpty();
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        if (owner instanceof Mob mob) {
            LivingEntity target = mob.getTarget();
            Entity master = puppeteer.get();
            if (target != null && master != null && (target == master || controller.apply(target) == master))
                mob.setTarget(null);
        }
        tasks.tick();
        refreshFlags();
    }

    @Override
    public void stop() {
        tasks.getAvailableGoals().stream().filter(WrappedGoal::isRunning).forEach(WrappedGoal::stop);
    }

    public static GoalSelector addPuppetAI(Supplier<? extends Entity> puppeteer, LivingEntity entity,
            GoalSelector selector, Function<LivingEntity, Entity> controller) {
        EntityAIPuppet puppet = getPuppetAI(selector);
        var originals = selector.getAvailableGoals()
                                .stream()
                                .filter(goal -> !(goal.getGoal() instanceof EntityAIPuppet))
                                .toList();
        for (var entry : originals) selector.removeGoal(entry.getGoal());
        if (puppet == null) {
            puppet = new EntityAIPuppet(entity, puppeteer, controller);
            selector.addGoal(Integer.MIN_VALUE, puppet);
        }
        for (var entry : originals) selector.addGoal(entry.getPriority(), entry.getGoal());
        return puppet.getSubTasks();
    }

    public static void removePuppetAI(GoalSelector selector) {
        EntityAIPuppet puppet;
        while ((puppet = getPuppetAI(selector)) != null) selector.removeGoal(puppet);
    }

    public static EntityAIPuppet getPuppetAI(GoalSelector selector) {
        for (var entry : selector.getAvailableGoals())
            if (entry.getGoal() instanceof EntityAIPuppet puppet)
                return puppet;
        return null;
    }

    public static void interruptAI(GoalSelector selector) {
        selector.getAvailableGoals()
                .stream()
                .filter(WrappedGoal::isRunning)
                .filter(entry -> !(entry.getGoal() instanceof EntityAIPuppet))
                .forEach(WrappedGoal::stop);
    }
}

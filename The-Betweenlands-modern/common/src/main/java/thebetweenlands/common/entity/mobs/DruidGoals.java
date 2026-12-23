package thebetweenlands.common.entity.mobs;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.ai.EntityAIDruidTeleport;
import thebetweenlands.common.entity.ai.EntityAIHurtByTargetDruid;
import thebetweenlands.common.entity.ai.EntityAINearestAttackableTargetDruid;
import thebetweenlands.common.registries.SoundRegistry;

final class DruidGoals {
    private final EntityModelMob mob;
    private final GoalSelector goals;
    private final MeleeAttackGoal melee;
    private int attackCounter;
    private int attackDelay;
    private int animationTicks;
    int teleportCooldown;

    DruidGoals(EntityModelMob mob, GoalSelector goals, GoalSelector targets) {
        this.mob = mob;
        this.goals = goals;
        melee = new MeleeAttackGoal(mob, 0.6F, true);
        goals.addGoal(2, melee);
        goals.addGoal(6, new EntityAIDruidTeleport(mob,
                () -> attackCounter < 2 && teleportCooldown == 0, this::teleportNear));
        targets.addGoal(0, new EntityAIHurtByTargetDruid(mob, () -> attackCounter));
        targets.addGoal(1, new EntityAINearestAttackableTargetDruid(mob, () -> attackCounter));
    }

    void tick() {
        LivingEntity target = mob.getTarget();
        if (target != null) {
            if (attackDelay > 0 && attackCounter < 2 && mob.distanceTo(target) < 10) attackDelay--;
            if ((attackDelay <= 0 || attackCounter > 0) && mob.getSensing().hasLineOfSight(target)) {
                if (attackCounter == 0) {
                    if (target.onGround() && !target.isPassenger()) {
                        attackCounter++;
                        goals.removeGoal(melee);
                    }
                } else if (attackCounter < 20) {
                    attackCounter++;
                    push(target, mob.distanceTo(target) <= 4 ? 1.5 : 0, 0.1);
                } else {
                    finishCast();
                    if (!target.isPassenger()) push(target, 0.5, 1.05);
                }
            }
            mob.lookAt(target, 100, 100);
        } else if (attackCounter != 0) {
            finishCast();
        }
        int next = attackCounter >= 2 ? Math.min(8, animationTicks + 1) : Math.max(0, animationTicks - 1);
        if (animationTicks != next) {
            animationTicks = next;
            mob.setAnimationValue("Attack", next / 8F);
        }
        if (teleportCooldown > 0) teleportCooldown--;
    }

    private void finishCast() {
        attackCounter = 0;
        attackDelay = 41 + mob.getRandom().nextInt(81);
        goals.addGoal(2, melee);
    }

    private void push(Entity target, double horizontal, double vertical) {
        Vec3 direction = target.position().subtract(mob.position()).multiply(1, 0, 1).normalize();
        target.setDeltaMovement(direction.scale(horizontal).add(0, vertical, 0));
        target.hurtMarked = true;
    }

    private void teleportNear(Entity target) {
        var random = mob.getRandom();
        var level = mob.level();
        Vec3 destination = target.position().add((random.nextDouble() - 0.5) * 6, random.nextInt(3) - 1,
                (random.nextDouble() - 0.5) * 6);
        BlockPos pos = mob.blockPosition();
        if (!level.hasChunkAt(pos)) return;
        while (pos.getY() > 0 && !level.getBlockState(pos.below()).blocksMotion()) pos = pos.below();
        if (pos.getY() <= 0) return;
        teleportCooldown = 40 + random.nextInt(40);
        int delay = 41 + random.nextInt(81);
        var bounds = mob.getBoundingBox().move(destination.subtract(mob.position()));
        if (!level.noCollision(mob, bounds) || level.containsAnyLiquid(bounds)) return;
        mob.playSound(SoundRegistry.DRUID_TELEPORT, 1, 1);
        mob.teleportTo(destination.x, destination.y, destination.z);
        mob.lookAt(target, 100, 100);
        attackDelay = delay;
        mob.playSound(SoundRegistry.DRUID_TELEPORT, 1, 1);
    }
}

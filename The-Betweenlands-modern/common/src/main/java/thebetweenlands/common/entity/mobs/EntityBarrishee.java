package thebetweenlands.common.entity.mobs;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;

public class EntityBarrishee extends EntityModelMob {
    private int actionCooldown;
    private int screamTimer;
    private boolean slamming, screamingBeam;

    public EntityBarrishee(EntityType<? extends EntityBarrishee> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.24)
                .add(Attributes.ATTACK_DAMAGE, 7)
                .add(Attributes.FOLLOW_RANGE, 24)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.75);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new FloatGoal(this));
        goalSelector.addGoal(2, new AIBlockBreakAttack());
        goalSelector.addGoal(3, new AISonicAttack());
        goalSelector.addGoal(4, new AISlamAttack());
        goalSelector.addGoal(5, new MeleeAttackGoal(this, 1, true));
        goalSelector.addGoal(6, new RandomStrollGoal(this, 0.8, 50));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(this, Player.class, 0, true, true, null).setUnseenMemoryTicks(1200));
        targetSelector.addGoal(3, new HurtByTargetGoal(this).setAlertOthers());
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (actionCooldown > 0) actionCooldown--;
        setAnimationFlag("Screaming", screamTimer > 0 && !slamming);
        setAnimationFlag("Slamming", slamming);
        setAnimationValue("ScreamTicks", screamTimer);
    }

    private class AIBlockBreakAttack extends Goal {
        private int cooldown;
        private final int min, max;

        AIBlockBreakAttack() { this(60, 100); }
        AIBlockBreakAttack(int min, int max) {
            this.min = min;
            this.max = max;
            cooldown = min + random.nextInt(max - min);
            setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        protected boolean inRange(LivingEntity victim) {
            return !hasLineOfSight(victim) && level().getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING);
        }

        @Override public boolean canUse() {
            return getTarget() != null && actionCooldown == 0 && onGround() && --cooldown <= 0 && inRange(getTarget());
        }

        @Override public void start() {
            screamTimer = 1;
            getNavigation().stop();
        }

        @Override public boolean requiresUpdateEveryTick() { return true; }
        @Override public boolean canContinueToUse() { return getTarget() != null && screamTimer < 50; }

        @Override public void tick() {
            if (getTarget() == null) return;
            lookAt(getTarget(), 100, 100);
            if (++screamTimer < 25) return;
            if (slamming || screamingBeam) {
                if (screamTimer % 2 != 0) return;
                int step = (screamTimer - 24) / 2;
                Vec3 direction = getTarget().position().subtract(position()).multiply(1, 0, 1).normalize();
                Vec3 center = position().add(direction.scale(step + 2));
                var area = new AABB(center, center.add(0, 2, 0)).inflate(0.75, 0.25, 0.75);
                for (var victim : level().getEntitiesOfClass(LivingEntity.class, area)) {
                    if (victim != EntityBarrishee.this && canAttack(victim) && doHurtTarget(victim)) victim.push(0, slamming ? 0.6 : 0.2, 0);
                }
            } else if (level().getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING)) {
                var bounds = getBoundingBox().inflate(0.0275 * screamTimer, 0, 0.0275 * screamTimer).expandTowards(0, 1, 0);
                for (var pos : BlockPos.betweenClosed(BlockPos.containing(bounds.minX, bounds.minY, bounds.minZ),
                        BlockPos.containing(bounds.maxX, bounds.maxY, bounds.maxZ))) {
                    var state = level().getBlockState(pos);
                    float strength = state.getDestroySpeed(level(), pos);
                    if (!state.isAir() && !state.hasBlockEntity() && strength >= 0 && strength <= 2.5)
                        level().destroyBlock(pos, true, EntityBarrishee.this);
                }
            }
        }

        @Override public void stop() {
            screamTimer = 0;
            slamming = screamingBeam = false;
            actionCooldown = 60;
            cooldown = min + random.nextInt(max - min);
        }
    }

    private class AISonicAttack extends AIBlockBreakAttack {
        AISonicAttack() { super(32, 50); }
        @Override protected boolean inRange(LivingEntity victim) {
            return distanceToSqr(victim) >= 9 && distanceToSqr(victim) <= 144 && hasLineOfSight(victim);
        }
        @Override public void start() { super.start(); screamingBeam = true; }
    }

    private class AISlamAttack extends AIBlockBreakAttack {
        AISlamAttack() { super(22, 40); }
        @Override protected boolean inRange(LivingEntity victim) {
            return distanceToSqr(victim) >= 9 && distanceToSqr(victim) <= 81;
        }
        @Override public void start() { super.start(); slamming = true; }
    }
}

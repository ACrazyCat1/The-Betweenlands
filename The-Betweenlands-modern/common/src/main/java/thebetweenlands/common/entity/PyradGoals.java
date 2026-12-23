package thebetweenlands.common.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MoveTowardsRestrictionGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.ai.EntityAIFlyRandomly;
import thebetweenlands.common.entity.ai.EntityAIMoveToDirect;
import thebetweenlands.common.entity.ai.EntityAINearestAttackableTargetNonCreature;
import thebetweenlands.common.entity.projectiles.EntityPyradFlame;
import thebetweenlands.common.registries.SoundRegistry;

final class PyradGoals {
    private final EntityModelMob mob;
    private final GoalSelector goals;
    private final GoalSelector targets;
    private final Goal[] actions;
    private final Goal[] targeting;
    private boolean aggressive;
    private boolean active;
    private boolean charging;
    private int hitTicks;
    private int activeTicks;
    private int glowTicks;

    PyradGoals(EntityModelMob mob, GoalSelector goals, GoalSelector targets) {
        this.mob = mob;
        this.goals = goals;
        this.targets = targets;
        actions = new Goal[] {
                new EntityAIMoveToDirect<>(mob, 1) {
                    @Override
                    protected Vec3 getTarget() {
                        var victim = entity.getTarget();
                        if (victim == null) return null;
                        Vec3 delta = victim.position().subtract(entity.position()).add(0, -entity.getRandom().nextFloat() * 0.3, 0);
                        double distance = delta.length();
                        boolean far = distance > 10;
                        setSpeed(far ? 0.75 : 1);
                        Vec3 pos = entity.position().add(delta.normalize().scale(far ? distance - 10 : -2));
                        double ceiling = Math.max(ground() + (!far && charging ? 6 : 2), victim.getY() + 2);
                        return new Vec3(pos.x, Math.min(pos.y, ceiling), pos.z);
                    }
                },
                new EntityAIFlyRandomly<>(mob) {
                    @Override protected double getTargetX(RandomSource random, double scale) {
                        return entity.getX() + (random.nextFloat() * 2 - 1) * 10 * scale;
                    }
                    @Override protected double getTargetY(RandomSource random, double scale) {
                        return entity.getY() + (random.nextFloat() * 1.45 - 1) * 4 * scale;
                    }
                    @Override protected double getTargetZ(RandomSource random, double scale) {
                        return entity.getZ() + (random.nextFloat() * 2 - 1) * 10 * scale;
                    }
                    @Override protected double getFlightSpeed() { return 0.5; }
                },
                new Attack(), new MoveTowardsRestrictionGoal(mob, 0.04),
                new LookAtPlayerGoal(mob, Player.class, 8), new RandomLookAroundGoal(mob)
        };
        targeting = new Goal[] {
                new HurtByTargetGoal(mob) {
                    @Override protected void alertOther(Mob ally, net.minecraft.world.entity.LivingEntity attacker) {
                        if (ally.getType() == mob.getType()) super.alertOther(ally, attacker);
                    }
                }.setAlertOthers(),
                new EntityAINearestAttackableTargetNonCreature<>(mob, Player.class, true)
        };
    }

    private int ground() {
        var level = mob.level();
        var pos = mob.blockPosition();
        if (level.canSeeSky(pos)) return level.getHeight(Heightmap.Types.MOTION_BLOCKING, pos.getX(), pos.getZ());
        for (int i = 0; i < 16; i++) if (!level.isEmptyBlock(pos.below(i))) return pos.getY() - i;
        return pos.getY();
    }

    private void activate(boolean value) {
        if (value == active) return;
        active = value;
        mob.setNoGravity(active);
        if (active) {
            for (int i = 0; i < actions.length; i++) goals.addGoal(i, actions[i]);
            for (int i = 0; i < targeting.length; i++) targets.addGoal(i, targeting[i]);
        } else {
            for (var action : actions) goals.removeGoal(action);
            for (var goal : targeting) targets.removeGoal(goal);
            mob.getNavigation().stop();
        }
    }

    boolean acceptsHit(float amount) {
        if (active || !mob.isAlive()) return true;
        if (hitTicks > 0) return false;
        if (mob.getRandom().nextInt(12) == 0 || amount > 3) {
            activate(true);
            return true;
        }
        mob.playSound(SoundRegistry.PYRAD_HURT, 0.1F, 0.3F + mob.getRandom().nextFloat() * 0.3F);
        hitTicks = 20;
        return false;
    }

    void tick() {
        if (!mob.isAlive()) return;
        if (!active && (aggressive || !mob.level().isDay() || mob.isInWater())) activate(true);
        if (!aggressive && active && mob.getTarget() == null && mob.getRandom().nextInt(800) == 0) activate(false);
        if (active && mob.isInWater()) mob.getMoveControl().setWantedPosition(mob.getX(), mob.getY() + 1, mob.getZ(), 1);
        if (!active) mob.setDeltaMovement(0, mob.getDeltaMovement().y, 0);
        if (!mob.onGround() && mob.getDeltaMovement().y < 0) mob.setDeltaMovement(mob.getDeltaMovement().multiply(1, 0.6, 1));
        if (hitTicks > 0) hitTicks--;
        activeTicks = Mth.clamp(activeTicks + (active ? 1 : mob.onGround() ? -1 : 0), 0, 60);
        glowTicks = Mth.clamp(glowTicks + (charging ? 1 : -1), 0, 10);
        mob.setAnimationValue("ActiveTicks", activeTicks);
        mob.setAnimationValue("GlowTicks", glowTicks);
        mob.setAnimationValue("HitTicks", hitTicks);
    }

    void save(CompoundTag tag) {
        tag.putBoolean("active", active);
        tag.putBoolean("aggressive", aggressive);
    }

    void load(CompoundTag tag) {
        aggressive = tag.getBoolean("aggressive");
        activate(tag.getBoolean("active"));
    }

    private void charge(boolean value) {
        charging = value;
        mob.lootState().putBoolean("charging", value);
    }

    private final class Attack extends Goal {
        private int step;
        private int delay;
        @Override public boolean canUse() { return mob.getTarget() != null && mob.getTarget().isAlive(); }
        @Override public boolean requiresUpdateEveryTick() { return true; }
        @Override public void start() { step = 0; }
        @Override public void stop() { charge(false); }

        @Override
        public void tick() {
            delay--;
            var target = mob.getTarget();
            if (target == null) return;
            double distance = mob.distanceToSqr(target);
            if (distance < 4) {
                if (delay <= 0) {
                    delay = 20;
                    mob.doHurtTarget(target);
                }
                mob.getMoveControl().setWantedPosition(target.getX(), target.getY(), target.getZ(), 1);
            } else if (distance < 256) {
                if (delay <= 0) {
                    var random = mob.getRandom();
                    if (++step == 1) {
                        delay = 20 + random.nextInt(40);
                        charge(true);
                    } else if (step <= 4) {
                        delay = 6;
                        float spread = Mth.sqrt(Mth.sqrt((float) distance)) * 0.8F;
                        mob.playSound(SoundRegistry.PYRAD_SHOOT, 1, 0.8F + mob.level().random.nextFloat() * 0.4F);
                        Vec3 delta = target.getBoundingBox().getCenter().subtract(mob.getBoundingBox().getCenter());
                        for (int i = 0; i < random.nextInt(6) + 1; i++) {
                            EntityPyradFlame.fire(mob, delta.add(random.nextGaussian() * spread, 0, random.nextGaussian() * spread));
                        }
                    } else {
                        delay = 60 + random.nextInt(40);
                        step = 0;
                        charge(false);
                    }
                }
                mob.getLookControl().setLookAt(target, 10, 10);
            }
        }
    }
}

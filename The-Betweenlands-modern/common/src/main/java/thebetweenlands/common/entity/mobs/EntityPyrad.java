package thebetweenlands.common.entity.mobs;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MoveTowardsRestrictionGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.ai.EntityAIFlyRandomly;
import thebetweenlands.common.entity.ai.EntityAIMoveToDirect;
import thebetweenlands.common.entity.ai.EntityAINearestAttackableTargetNonCreature;
import thebetweenlands.common.entity.movement.FlightMoveHelper;
import thebetweenlands.common.entity.projectiles.EntityPyradFlame;
import thebetweenlands.common.registries.SoundRegistry;

public class EntityPyrad extends EntityModelMob {
    private Goal[] actions;
    private Goal[] targeting;
    private boolean aggressive;
    private boolean active;
    private boolean charging;
    private int hitTicks;
    private int activeTicks;
    private int glowTicks;

    public EntityPyrad(EntityType<? extends EntityPyrad> type, Level level) {
        super(type, level);
        moveControl = new FlightMoveHelper(this);
        setPathfindingMalus(PathType.WATER, -1);
        setPathfindingMalus(PathType.LAVA, 8);
        setPathfindingMalus(PathType.DANGER_FIRE, 0);
        setPathfindingMalus(PathType.DAMAGE_FIRE, 0);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.1)
                .add(Attributes.ATTACK_DAMAGE, 6)
                .add(Attributes.FOLLOW_RANGE, 28);
    }

    @Override
    protected void registerGoals() {
        actions = new Goal[] {
                new EntityAIMoveToDirect<>(this, 1) {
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
                new EntityAIFlyRandomly<>(this) {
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
                new Attack(), new MoveTowardsRestrictionGoal(this, 0.04),
                new LookAtPlayerGoal(this, Player.class, 8), new RandomLookAroundGoal(this)
        };
        targeting = new Goal[] {
                new HurtByTargetGoal(this) {
                    @Override protected void alertOther(Mob ally, net.minecraft.world.entity.LivingEntity attacker) {
                        if (ally.getType() == EntityPyrad.this.getType()) super.alertOther(ally, attacker);
                    }
                }.setAlertOthers(),
                new EntityAINearestAttackableTargetNonCreature<>(this, Player.class, true)
        };
    }

    private int ground() {
        var level = level();
        var pos = blockPosition();
        if (level.canSeeSky(pos)) return level.getHeight(Heightmap.Types.MOTION_BLOCKING, pos.getX(), pos.getZ());
        for (int i = 0; i < 16; i++) if (!level.isEmptyBlock(pos.below(i))) return pos.getY() - i;
        return pos.getY();
    }

    private void activate(boolean value) {
        if (value == active) return;
        active = value;
        setNoGravity(active);
        if (level().isClientSide) return;
        if (active) {
            for (int i = 0; i < actions.length; i++) goalSelector.addGoal(i, actions[i]);
            for (int i = 0; i < targeting.length; i++) targetSelector.addGoal(i, targeting[i]);
        } else {
            for (var action : actions) goalSelector.removeGoal(action);
            for (var goal : targeting) targetSelector.removeGoal(goal);
            getNavigation().stop();
        }
    }

    private boolean acceptsHit(float amount) {
        if (active || !isAlive()) return true;
        if (hitTicks > 0) return false;
        if (getRandom().nextInt(12) == 0 || amount > 3) {
            activate(true);
            return true;
        }
        playSound(SoundRegistry.PYRAD_HURT, 0.1F, 0.3F + getRandom().nextFloat() * 0.3F);
        hitTicks = 20;
        return false;
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || isNoAi()) return;
        if (!isAlive()) return;
        if (!active && (aggressive || !level().isDay() || isInWater())) activate(true);
        if (!aggressive && active && getTarget() == null && getRandom().nextInt(800) == 0) activate(false);
        if (active && isInWater()) getMoveControl().setWantedPosition(getX(), getY() + 1, getZ(), 1);
        if (!active) setDeltaMovement(0, getDeltaMovement().y, 0);
        if (!onGround() && getDeltaMovement().y < 0) setDeltaMovement(getDeltaMovement().multiply(1, 0.6, 1));
        if (hitTicks > 0) hitTicks--;
        activeTicks = Mth.clamp(activeTicks + (active ? 1 : onGround() ? -1 : 0), 0, 60);
        glowTicks = Mth.clamp(glowTicks + (charging ? 1 : -1), 0, 10);
        setAnimationValue("ActiveTicks", activeTicks);
        setAnimationValue("GlowTicks", glowTicks);
        setAnimationValue("HitTicks", hitTicks);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("active", active);
        tag.putBoolean("aggressive", aggressive);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        aggressive = tag.getBoolean("aggressive");
        activate(tag.getBoolean("active"));
    }

    private void charge(boolean value) {
        charging = value;
        lootState().putBoolean("charging", value);
    }

    private final class Attack extends Goal {
        private int step;
        private int delay;
        @Override public boolean canUse() { return getTarget() != null && getTarget().isAlive(); }
        @Override public boolean requiresUpdateEveryTick() { return true; }
        @Override public void start() { step = 0; }
        @Override public void stop() { charge(false); }

        @Override
        public void tick() {
            delay--;
            var target = getTarget();
            if (target == null) return;
            double distance = distanceToSqr(target);
            if (distance < 4) {
                if (delay <= 0) {
                    delay = 20;
                    doHurtTarget(target);
                }
                getMoveControl().setWantedPosition(target.getX(), target.getY(), target.getZ(), 1);
            } else if (distance < 256) {
                if (delay <= 0) {
                    var random = getRandom();
                    if (++step == 1) {
                        delay = 20 + random.nextInt(40);
                        charge(true);
                    } else if (step <= 4) {
                        delay = 6;
                        float spread = Mth.sqrt(Mth.sqrt((float) distance)) * 0.8F;
                        playSound(SoundRegistry.PYRAD_SHOOT, 1, 0.8F + level().random.nextFloat() * 0.4F);
                        Vec3 delta = target.getBoundingBox().getCenter().subtract(getBoundingBox().getCenter());
                        for (int i = 0; i < random.nextInt(6) + 1; i++) {
                            EntityPyradFlame.fire(EntityPyrad.this, delta.add(random.nextGaussian() * spread, 0, random.nextGaussian() * spread));
                        }
                    } else {
                        delay = 60 + random.nextInt(40);
                        step = 0;
                        charge(false);
                    }
                }
                getLookControl().setLookAt(target, 10, 10);
            }
        }
    }

    @Override
    public boolean hurt(DamageSource source, float damage) {
        return (level().isClientSide || acceptsHit(damage)) && super.hurt(source, damage);
    }

    @Override
    public boolean fireImmune() {
        return true;
    }
}

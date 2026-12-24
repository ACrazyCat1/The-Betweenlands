package thebetweenlands.common.entity.mobs;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.world.storage.location.LocationGuarded;

public class EntityBoulderSprite extends EntityModelMob {
    private int rollingDuration, rollingTicks, acceleration, deceleration;
    private float roll;
    private double rollingSpeed;
    private Vec3 rollDir = Vec3.ZERO;
    private BlockPos hideout;
    private Direction entrance = Direction.NORTH;
    private int pathingFails;
    private boolean hidden;

    public EntityBoulderSprite(EntityType<? extends EntityBoulderSprite> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.ATTACK_DAMAGE, 4)
                .add(Attributes.FOLLOW_RANGE, 28);
    }

    @Override
    protected void registerGoals() {
        targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(this, Player.class, false));
        targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers());
        goalSelector.addGoal(0, new AIRollTowardsTargetFromHideout());
        goalSelector.addGoal(1, new AIMoveToHideout());
        goalSelector.addGoal(2, new AIHide());
        goalSelector.addGoal(3, new AIFindRandomHideoutFlee());
        goalSelector.addGoal(4, new AIRollTowardsTarget());
        goalSelector.addGoal(5, new MeleeAttackGoal(this, 1, true));
        goalSelector.addGoal(6, new RandomStrollGoal(this, 0.9));
        goalSelector.addGoal(7, new AIFindRandomHideout());
    }

    @Override
    public void tick() {
        Vec3 before = getDeltaMovement();
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (hideout != null && !isValidHideoutBlock(hideout)) {
            hidden = false;
            hideout = null;
        }
        noPhysics = hidden;
        setNoGravity(hidden);
        if (hidden) {
            getNavigation().stop();
            setDeltaMovement(Vec3.ZERO);
            Vec3 offset = Vec3.atBottomCenterOf(hideout).subtract(position());
            double step = getAttributeValue(Attributes.MOVEMENT_SPEED) * 0.8;
            setPos(position().add(offset.length() <= step ? offset : offset.normalize().scale(step)));
        }
        setAnimationFlag("Hidden", hidden);
        var attack = getAttribute(Attributes.ATTACK_DAMAGE);
        var modifierId = BlockRegistry.id("rolling_attack");
        attack.removeModifier(modifierId);
        if (rollingTicks > 0) {
            int elapsed = rollingDuration - rollingTicks;
            double progress = Math.min(1, Math.min(elapsed / (double) acceleration, rollingTicks / (double) deceleration));
            double speed = (0.5 + (rollingSpeed - 0.5) * progress) * getAttributeValue(Attributes.MOVEMENT_SPEED);
            setDeltaMovement(rollDir.scale(speed).add(0, getDeltaMovement().y, 0));
            setAnimationValue("Roll", roll += (float) speed);
            setAnimationValue("RollWeight", (float) progress);
            setAnimationValue("AirWeight", onGround() ? 0 : 1);
            attack.addTransientModifier(new AttributeModifier(modifierId, Math.min(speed * 20, 10), AttributeModifier.Operation.ADD_VALUE));
            for (var other : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(0.35, 0, 0.35))) {
                if (other == this || !canAttack(other) || other.invulnerableTime > 0) continue;
                double dot = rollDir.dot(other.position().subtract(position()));
                if (dot < -0.5 || dot > getBbWidth() * 0.5) continue;
                if (doHurtTarget(other)) other.knockback(speed * 3, -rollDir.x, -rollDir.z);
            }
            if (horizontalCollision) {
                boolean cx = Math.abs(getX() - xo) < Math.abs(before.x) / 2;
                boolean cz = Math.abs(getZ() - zo) < Math.abs(before.z) / 2;
                onRollIntoWall(cx, cz, Math.clamp(before.x, -4, 4), Math.clamp(before.z, -4, 4));
                rollingTicks = 1;
            }
            if (--rollingTicks == 0) setAnimationValue("RollWeight", 0);
        }
    }

    @Override
    public void knockback(double strength, double x, double z) {}

    protected void onRollIntoWall(boolean cx, boolean cz, double mx, double mz) {
        if (!onGround()) return;
        Vec3 motion = getDeltaMovement();
        double dy = motion.y <= 3 ? Math.min(Math.sqrt(mx * mx + mz * mz) * 3, 0.7) : 0;
        setDeltaMovement(motion.add(cx && Math.abs(motion.x) <= 3 ? -mx * 4 : 0, dy,
                cz && Math.abs(motion.z) <= 3 ? -mz * 4 : 0));
        hasImpulse = true;
        if (cx) bumpWall(mx > 0 ? Direction.EAST : Direction.WEST);
        if (cz) bumpWall(mz > 0 ? Direction.SOUTH : Direction.NORTH);
    }

    protected void bumpWall(Direction direction) {
        if (!level().getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING)) return;
        for (int side = -1; side <= 1; side++) {
            for (int y = 0; y <= 1; y++) {
                BlockPos pos = blockPosition().relative(direction)
                        .offset(direction.getStepX() == 0 ? side : 0, y, direction.getStepZ() == 0 ? side : 0);
                if (LocationGuarded.isLocationGuarded(level(), pos) || !level().isEmptyBlock(pos.relative(direction.getOpposite()))) continue;
                var state = level().getBlockState(pos);
                float hardness = state.getDestroySpeed(level(), pos);
                if (!state.isAir() && !state.hasBlockEntity() && hardness >= 0 && hardness <= 2.5F
                        && random.nextInt(y + side + 2) == 0) level().destroyBlock(pos, false, this);
            }
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putDouble("rollingSpeed", rollingSpeed);
        tag.putInt("rollingTicks", rollingTicks);
        tag.putInt("rollingAccelerationTime", acceleration);
        tag.putInt("rollingDecelerationTime", deceleration);
        tag.putInt("rollingDuration", rollingDuration);
        tag.putDouble("rollingDirX", rollDir.x);
        tag.putDouble("rollingDirY", rollDir.y);
        tag.putDouble("rollingDirZ", rollDir.z);
        if (hideout != null) tag.putLong("hideout", hideout.asLong());
        tag.putInt("hideoutEntrance", entrance.get2DDataValue());
        tag.putBoolean("hidden", hidden);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        rollingSpeed = tag.getDouble("rollingSpeed");
        rollingTicks = tag.getInt("rollingTicks");
        acceleration = Math.max(1, tag.getInt("rollingAccelerationTime"));
        deceleration = Math.max(1, tag.getInt("rollingDecelerationTime"));
        rollingDuration = tag.getInt("rollingDuration");
        rollDir = new Vec3(tag.getDouble("rollingDirX"), tag.getDouble("rollingDirY"), tag.getDouble("rollingDirZ"));
        hideout = tag.contains("hideout") ? BlockPos.of(tag.getLong("hideout")) : null;
        entrance = Direction.from2DDataValue(tag.getInt("hideoutEntrance"));
        hidden = hideout != null && tag.getBoolean("hidden");
    }

    public void startRolling(int duration, int accelerate, int decelerate, Vec3 direction, double speed) {
        if (hidden && hideout != null) setPos(Vec3.atBottomCenterOf(hideout.relative(entrance)));
        noPhysics = false;
        setNoGravity(false);
        hidden = false;
        hideout = null;
        rollingDuration = rollingTicks = duration;
        acceleration = accelerate;
        deceleration = decelerate;
        rollDir = direction.multiply(1, 0, 1).normalize();
        rollingSpeed = speed + 1.5;
        getNavigation().stop();
    }

    private class AIRollTowardsTarget extends Goal {
        private int cooldown = 18;
        AIRollTowardsTarget() { setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK)); }
        @Override public boolean canUse() {
            return cooldown-- <= 0 && rollingTicks == 0 && !hidden && getTarget() != null && onGround() && hasLineOfSight(getTarget());
        }
        @Override public void start() {
            startRolling(160, 35, 15, getTarget().position().subtract(position()), 1.8);
        }
        @Override public boolean canContinueToUse() {
            if (rollingTicks <= 0) return false;
            if (getTarget() != null && rollDir.dot(position().subtract(getTarget().position())) >= 2)
                rollingTicks = Math.min(deceleration, rollingTicks);
            return true;
        }
        @Override public void stop() { cooldown = 20 + random.nextInt(26); }
    }

    private class AIRollTowardsTargetFromHideout extends AIRollTowardsTarget {
        @Override public boolean canUse() { return hidden && getTarget() != null && Math.abs(getTarget().getY() - getY()) <= 3
                    && level().isEmptyBlock(hideout.relative(entrance)) && random.nextInt(8) == 0; }
        @Override public void start() {
            startRolling(80, 10, 10, getTarget().position().subtract(position()), 1.2);
        }
    }

    @Override
    public boolean hurt(DamageSource source, float damage) {
        if (hidden && source.is(DamageTypes.IN_WALL)) return false;
        if (source.getDirectEntity() instanceof LivingEntity attacker && attacker.getMainHandItem().is(ItemTags.PICKAXES))
            damage *= 3;
        return super.hurt(source, damage);
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        return !hidden && !isInWall() && super.doHurtTarget(target);
    }

    protected boolean isValidHideoutBlock(BlockPos pos) {
        var id = BuiltInRegistries.BLOCK.getKey(level().getBlockState(pos).getBlock());
        return id.getNamespace().equals("thebetweenlands") && switch (id.getPath()) {
            case "betweenstone", "pitstone", "limestone", "octine_ore", "scabyst_ore", "slimy_bone_ore",
                    "sulfur_ore", "syrmorite_ore", "valonite_ore" -> true;
            default -> false;
        };
    }

    private class AIFindRandomHideout extends Goal {
        @Override public boolean canUse() {
            return hideout == null && getTarget() == null && onGround() && random.nextInt(10) == 0;
        }
        @Override public void start() {
            for (int i = 0; i < 8; i++) {
                var pos = blockPosition().offset(random.nextInt(16) - 8, random.nextInt(16) - 8, random.nextInt(16) - 8);
                if (!isValidHideoutBlock(pos) || level().isEmptyBlock(pos.above()) && random.nextInt(10) != 0) continue;
                double nearest = Double.MAX_VALUE;
                for (Direction side : Direction.Plane.HORIZONTAL) {
                    var entry = pos.relative(side);
                    double distance = distanceToSqr(Vec3.atBottomCenterOf(entry));
                    if (distance >= nearest || !level().isEmptyBlock(entry)) continue;
                    var path = getNavigation().createPath(entry, 0);
                    if (path == null || !path.canReach()) continue;
                    hideout = pos;
                    entrance = side;
                    pathingFails = 0;
                    nearest = distance;
                }
                if (hideout != null) break;
            }
        }
    }

    private class AIFindRandomHideoutFlee extends AIFindRandomHideout {
        @Override public boolean canUse() {
            return hideout == null && getLastHurtByMob() != null && random.nextInt(8) == 0 && rollingTicks == 0;
        }
    }

    private class AIMoveToHideout extends Goal {
        AIMoveToHideout() { setFlags(EnumSet.of(Flag.MOVE)); }
        @Override public boolean canUse() {
            return !hidden && hideout != null && distanceToSqr(Vec3.atCenterOf(hideout.relative(entrance))) > 0.33;
        }
        @Override public void start() {
            var pos = hideout.relative(entrance);
            if (++pathingFails > 3 || !level().isEmptyBlock(pos)) hideout = null;
            else getNavigation().moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 1.5);
        }
        @Override public boolean canContinueToUse() { return canUse() && !getNavigation().isDone(); }
        @Override public void tick() {
            if (hideout == null) return;
            var target = Vec3.atBottomCenterOf(hideout.relative(entrance));
            double distance = distanceToSqr(target);
            double range = getSpeed() * 25;
            if (distance < range) {
                double decay = (range - distance) / range * 0.33;
                double approach = getSpeed() * (1 - decay) + 0.15 * decay;
                getNavigation().setSpeedModifier(approach / getAttributeValue(Attributes.MOVEMENT_SPEED));
            }
        }
    }

    private class AIHide extends Goal {
        AIHide() { setFlags(EnumSet.of(Flag.MOVE)); }
        @Override public boolean canUse() {
            return hidden || hideout != null && distanceToSqr(Vec3.atCenterOf(hideout.relative(entrance))) <= 0.33;
        }
        @Override public void start() { hidden = true; }
        @Override public boolean canContinueToUse() { return hidden; }
    }
}

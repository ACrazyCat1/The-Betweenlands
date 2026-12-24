package thebetweenlands.common.entity.mobs;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.block.misc.BlockSludge;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.registries.BlockRegistry;

public class EntitySludge extends EntityModelMob {
    private boolean groundedLastTick;
    private float squish;
    private float previousSquish;
    private float squishAmount;
    private boolean active = true;
    private boolean initialized;
    private int jumpDelay;

    public EntitySludge(EntityType<? extends EntitySludge> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.6)
                .add(Attributes.ATTACK_DAMAGE, 1.5)
                .add(Attributes.FOLLOW_RANGE, 16);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new AISludgeFloat());
        goalSelector.addGoal(1, new AISludgeAttack());
        goalSelector.addGoal(2, new AISludgeFaceRandom());
        goalSelector.addGoal(3, new AISludgeHop());
        targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        previousSquish = squish;
        squish += (squishAmount - squish) * 0.5F;
        if (onGround() != groundedLastTick) {
            squishAmount = onGround() ? -0.5F : 1F;
        }
        groundedLastTick = onGround();
        squishAmount *= 0.8F;

        if (level().isClientSide || isNoAi()) return;
        BlockState floor = level().getBlockState(blockPosition().below());
        boolean canHide = floor.is(BlockTags.DIRT) || floor.is(BlockTags.SAND);
        if (!initialized) {
            initialized = true;
            active = random.nextInt(5) == 0 || !canHide;
        }
        if (!active && (getTarget() != null || getIsPlayerNearby() || random.nextInt(2200) == 0)) {
            active = true;
            setDeltaMovement(getDeltaMovement().add(0, 0.6, 0));
        }
        if (active) {
            if (!(this instanceof EntitySmollSludge) && level().isEmptyBlock(blockPosition())
                    && level().getNearestPlayer(this, 16) != null && level().getGameRules().getBoolean(net.minecraft.world.level.GameRules.RULE_MOBGRIEFING)
                    && BuiltInRegistries.BLOCK.get(BlockRegistry.id("sludge")) instanceof BlockSludge sludge) {
                sludge.generateBlockTemporary(level(), blockPosition());
            }
            if (getTarget() == null && onGround() && random.nextInt(350) == 0 && !isInWater() && canHide) active = false;
        } else if (isInWater() || !onGround()) {
            active = true;
        } else {
            getNavigation().stop();
            setDeltaMovement(0, getDeltaMovement().y - 0.1, 0);
        }
        setAnimationFlag("Hidden", !active);
        float emerge = animation().contains("EmergeTicks") ? animation().getFloat("EmergeTicks") : 0;
        setAnimationValue("EmergeTicks", Mth.clamp(emerge + (active ? 1 : -1), 0, 5));
    }

    private boolean getIsPlayerNearby() {
        return !level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(7, 3, 7),
                player -> !player.isCreative() && !player.isSpectator() && distanceToSqr(player) <= 49
                        && getSensing().hasLineOfSight(player)).isEmpty();
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (ANIMATION.equals(key)) refreshDimensions();
    }

    @Override
    public EntityDimensions getDefaultDimensions(Pose pose) {
        return animation().getBoolean("Hidden") ? EntityDimensions.scalable(0.5F, 0.6F) : super.getDefaultDimensions(pose);
    }

    public float squish(float partial) {
        return Mth.lerp(partial, previousSquish, squish);
    }

    @Override
    public boolean hurt(DamageSource source, float damage) {
        if (!active && !source.isCreativePlayer()) {
            active = true;
            return false;
        }
        return super.hurt(source, damage);
    }

    @Override
    public void playerTouch(Player player) {
        if (!level().isClientSide && active && canAttack(player) && hasLineOfSight(player) && distanceToSqr(player) < 2.5)
            doHurtTarget(player);
    }

    private class AISludgeFloat extends FloatGoal {
        AISludgeFloat() { super(EntitySludge.this); }
    }

    private class AISludgeAttack extends Goal {
        @Override public boolean canUse() { return active && getTarget() != null; }
        @Override public void tick() {
            if (getTarget() != null) lookAt(getTarget(), 10, 10);
        }
    }

    private class AISludgeFaceRandom extends Goal {
        private int delay;
        @Override public boolean canUse() { return active && getTarget() == null && onGround(); }
        @Override public void tick() {
            if (--delay <= 0) {
                delay = 40 + random.nextInt(60);
                setYRot(random.nextInt(360));
            }
        }
    }

    private class AISludgeHop extends Goal {
        @Override public boolean canUse() { return active; }
        @Override public boolean requiresUpdateEveryTick() { return true; }
        @Override public void tick() {
            if (onGround() && --jumpDelay <= 0) {
                jumpDelay = random.nextInt(20) + 10;
                if (getTarget() != null) jumpDelay /= 3;
                getJumpControl().jump();
                setSpeed((float) getAttributeValue(Attributes.MOVEMENT_SPEED));
                setZza(1);
            } else if (onGround()) setZza(0);
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (initialized) tag.putBoolean("active", active);
        tag.putBoolean("wasOnGround", groundedLastTick);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        initialized = tag.contains("active");
        if (initialized) {
            active = tag.getBoolean("active");
            setAnimationFlag("Hidden", !active);
        }
        if (tag.contains("wasOnGround")) groundedLastTick = tag.getBoolean("wasOnGround");
    }
}

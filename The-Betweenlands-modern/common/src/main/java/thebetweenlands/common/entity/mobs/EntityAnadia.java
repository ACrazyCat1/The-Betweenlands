package thebetweenlands.common.entity.mobs;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.MoveTowardsRestrictionGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.SoundRegistry;

public class EntityAnadia extends EntityModelMob {
    private int staminaTicks, escapeTicks, nettableTicks;

    public EntityAnadia(EntityType<? extends EntityAnadia> type, Level level) {
        super(type, level);
        navigation = new WaterBoundPathNavigation(this, level);
        moveControl = new SmoothSwimmingMoveControl(this, 85, 10, 0.1F, 0.5F, false);
        setPathfindingMalus(PathType.WATER, 0);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.FOLLOW_RANGE, 12);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new MeleeAttackGoal(this, 0.7, true));
        goalSelector.addGoal(1, new AvoidEntityGoal<>(this, EntityLurker.class, 8, 4, 8));
        goalSelector.addGoal(2, new MoveTowardsRestrictionGoal(this, 0.4));
        goalSelector.addGoal(3, new RandomSwimmingGoal(this, 0.5, 20));
        goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 6));
        goalSelector.addGoal(9, new RandomLookAroundGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (!lootState().contains("fishSize")) {
            randomiseAnadiaProperties(random);
            setHealth(getMaxHealth());
        }
        if (nettableTicks > 0) nettableTicks--;
        if (isPassenger() && staminaTicks > 0 && --staminaTicks == 0) nettableTicks = 20;

        if (isInWater()) {
            setAirSupply(300);
        } else if (onGround()) {
            setDeltaMovement(getDeltaMovement().add((random.nextFloat() * 2 - 1) * 0.075, 0.25,
                    (random.nextFloat() * 2 - 1) * 0.075));
            setYRot(random.nextFloat() * 360);
            setOnGround(false);
            if (level().getGameTime() % 5 == 0) playSound(SoundRegistry.FISH_FLOP, 1, 1);
            hurt(damageSources().drown(), 0.5F);
        }
    }

    @Override
    public boolean isPushedByFluid() {
        return false;
    }

    @Override
    public void travel(Vec3 input) {
        if (isEffectiveAi() && isInWater()) {
            moveRelative(0.1F, input);
            move(MoverType.SELF, getDeltaMovement());
            setDeltaMovement(getDeltaMovement().scale(0.75).add(0, getTarget() == null ? -0.003 : 0, 0));
        } else {
            super.travel(input);
        }
    }

    public void randomiseAnadiaProperties(RandomSource random) {
        var data = lootState();
        int head = random.nextInt(3);
        int body = random.nextInt(3);
        int tail = random.nextInt(3);
        float size = Math.round(Math.max(0.125F, random.nextFloat()) * 16F) / 16F;
        data.putByte("headType", (byte) head);
        data.putByte("bodyType", (byte) body);
        data.putByte("tailType", (byte) tail);
        data.putFloat("fishSize", size);
        var biome = level().getBiome(blockPosition());
        int color = biome.is(BlockRegistry.id("deep_waters")) ? 3 : biome.is(BlockRegistry.id("patchy_islands")) ? 5
                : biome.is(BlockRegistry.id("coarse_islands")) || biome.is(BlockRegistry.id("raised_isles")) ? 4 : 2;
        data.putByte("fishColour", (byte) color);
        float health = Math.round(size * (head + 1) + body + 1 + (tail + 1) * 2F) / 2F;
        float stamina = Math.max(health, 3.5F);
        data.putBoolean("isTreasureFish", color == 3 ? stamina >= 4.5F && size >= 0.5F : stamina >= 5 && size >= 0.875F);
        float speed = Math.round(size * 0.5F * (1 << head) / 8 + (1 << body) / 8F + (1 << tail) * 2F) / 16F;
        getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.2 + speed);
        getAttribute(Attributes.MAX_HEALTH).setBaseValue(5 + health);
        entityData.set(VARIANT, body * 6 + color - 2);
        setAnimationValue("Size", size);
        staminaTicks = (int) (stamina * 100);
        escapeTicks = 124 + staminaTicks;
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (ANIMATION.equals(key)) refreshDimensions();
    }

    @Override
    public EntityDimensions getDefaultDimensions(Pose pose) {
        float size = animation().getFloat("Size");
        return size > 0 ? EntityDimensions.scalable(size, size * 0.75F) : super.getDefaultDimensions(pose);
    }

    public boolean isNettable() {
        return nettableTicks > 0;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("staminaTicks", staminaTicks);
        tag.putInt("escapeTicks", escapeTicks);
        tag.putInt("nettableTicks", nettableTicks);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("staminaTicks")) staminaTicks = tag.getInt("staminaTicks");
        if (tag.contains("escapeTicks")) escapeTicks = tag.getInt("escapeTicks");
        if (tag.contains("nettableTicks")) nettableTicks = tag.getInt("nettableTicks");
    }
}

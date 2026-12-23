package thebetweenlands.common.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.Vec3;

/** Shared spawnable body until each species has its own behavior. Species goals are installed after the ID is available. */
public final class EntityModelMob extends PathfinderMob {
    private static final EntityDataAccessor<Integer> VARIANT =
            SynchedEntityData.defineId(EntityModelMob.class, EntityDataSerializers.INT);

    private static final EntityDataAccessor<CompoundTag> ANIMATION =
            SynchedEntityData.defineId(EntityModelMob.class, EntityDataSerializers.COMPOUND_TAG);

    private static final EntityDataAccessor<Float> GLOW =
            SynchedEntityData.defineId(EntityModelMob.class, EntityDataSerializers.FLOAT);

    private static final EntityDataAccessor<Boolean> VOLATILE =
            SynchedEntityData.defineId(EntityModelMob.class, EntityDataSerializers.BOOLEAN);
    static final byte VOLATILE_PARTICLES = 100;
    private final String modelId;
    private CompoundTag lootState = new CompoundTag();
    private final ModelMobGoals speciesGoals;
    boolean smallJump;
    boolean leader;
    private int glowTicks;
    private int previousGlowTicks;
    private int blinkTicks;
    private int armTicks;
    private int jumpTicks;
    private int previousJumpTicks;
    private boolean groundedLastTick;
    private float squish;
    private float previousSquish;
    private float squishAmount;
    private float pulsePhase;
    private float pulseSpeed = 1;

    public CompoundTag lootState() {
        return lootState;
    }

    public CompoundTag animation() {
        return entityData.get(ANIMATION);
    }

    public int variant() {
        return entityData.get(VARIANT);
    }

    public EntityModelMob(EntityType<? extends EntityModelMob> type, Level level, String id) {
        super(type, level);
        modelId = id;
        setPersistenceRequired();
        if (!level.isClientSide) {
            switch (id) {
                case "frog", "jellyfish" -> entityData.set(VARIANT, random.nextInt(5));
                case "greebling", "spirit_tree_face_small", "tamed_spirit_tree_face" ->
                        entityData.set(VARIANT, random.nextInt(2));
            }
        }
        switch (id) {
            case "firefly", "draeton_firefly", "dragonfly", "draeton_dragonfly", "ash_sprite",
                    "gas_cloud", "swarm", "fortress_boss", "fortress_boss_turret", "fortress_boss_spawner",
                    "fortress_boss_blockade", "wall_lamprey", "wall_living_root", "moving_spawner_hole",
                    "spirit_tree_face_small", "spirit_tree_face_large", "tamed_spirit_tree_face",
                    "chiromaw", "chiromaw_greebling_rider", "draeton_chiromaw_tamed",
                    "chiromaw_matriarch" -> setNoGravity(true);
        }
        switch (id) {
            case "cave_fish" -> {
                navigation = new WaterBoundPathNavigation(this, level);
                moveControl = new CaveFishGoals.Swim(this);
                setPathfindingMalus(PathType.WALKABLE, -8);
                setPathfindingMalus(PathType.BLOCKED, -8);
                setPathfindingMalus(PathType.WATER, 16);
            }
            case "pyrad" -> {
                moveControl = new FlightMoveControl(this, id);
                setPathfindingMalus(PathType.WATER, -1);
                setPathfindingMalus(PathType.LAVA, 8);
                setPathfindingMalus(PathType.DANGER_FIRE, 0);
                setPathfindingMalus(PathType.DAMAGE_FIRE, 0);
            }
            case "firefly", "chiromaw", "chiromaw_greebling_rider", "gas_cloud" -> {
                navigation = new FlyingPathNavigation(this, level);
                moveControl = new FlightMoveControl(this, id);
                if (id.equals("gas_cloud")) noPhysics = true;
            }
        }
        speciesGoals = level.isClientSide ? null : new ModelMobGoals(this, id, goalSelector, targetSelector);
    }

    public static AttributeSupplier.Builder createAttributes(String id, double health) {
        return ModelMobGoals.attributes(id, health);
    }

    String species() {
        return modelId;
    }

    public boolean isVolatile() {
        return entityData.get(VOLATILE);
    }

    @Override
    public EntityDimensions getDefaultDimensions(Pose pose) {
        return "wight".equals(modelId) && isVolatile() ? EntityDimensions.scalable(0.7F, 0.7F) : super.getDefaultDimensions(pose);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (VOLATILE.equals(key)) refreshDimensions();
    }

    void setVolatileFlight(boolean active) {
        entityData.set(VOLATILE, active);
        moveControl = active ? new FlightMoveControl(this, modelId) : new MoveControl(this);
        setNoGravity(active);
        noPhysics = false;
    }

    void markSchoolChild() {
        speciesGoals.markSchoolChild();
    }

    @Override
    public boolean hurt(DamageSource source, float damage) {
        if (isVolatile() && source.is(DamageTypes.IN_WALL)) return false;
        float before = getHealth();
        boolean hit = (speciesGoals == null || speciesGoals.acceptsHit(damage)) && super.hurt(source, damage);
        if (speciesGoals != null && speciesGoals.possession != null) {
            speciesGoals.possession.hurt(before - getHealth());
            if (getTarget() != null && source.getEntity() == getTarget()) speciesGoals.possession.fought();
        }
        return hit;
    }

    @Override
    public boolean fireImmune() {
        return "pyrad".equals(modelId) || super.fireImmune();
    }

    @Override
    public boolean isPushedByFluid() {
        return !"cave_fish".equals(modelId) && super.isPushedByFluid();
    }

    @Override
    public void travel(Vec3 input) {
        if ("cave_fish".equals(modelId) && isEffectiveAi() && isInWater()) {
            moveRelative(0.1F, input);
            move(MoverType.SELF, getDeltaMovement());
            setDeltaMovement(getDeltaMovement().scale(0.75).add(0, getTarget() == null ? -0.003 : 0, 0));
        } else {
            super.travel(input);
        }
    }

    void setAnimationValue(String key, float value) {
        if (animation().contains(key) && animation().getFloat(key) == value) return;
        var pose = animation().copy();
        pose.putFloat(key, value);
        entityData.set(ANIMATION, pose);
    }

    @Override
    protected float getJumpPower() {
        if (!smallJump) return super.getJumpPower();
        smallJump = false;
        return 0.2F;
    }

    @Override
    public void playerTouch(Player player) {
        super.playerTouch(player);
        if (speciesGoals != null && (modelId.equals("silt_crab") || modelId.equals("bubbler_crab"))
                && distanceTo(player) <= 1.5F) speciesGoals.flee();
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        if (isVolatile()) return false;
        boolean hit = (speciesGoals == null || speciesGoals.canHit()) && super.doHurtTarget(target);
        if (hit && speciesGoals != null && speciesGoals.possession != null && getTarget() == target) {
            speciesGoals.possession.fought();
        }
        return hit;
    }

    @Override
    public void handleEntityEvent(byte event) {
        if (event == VOLATILE_PARTICLES && modelId.equals("wight")) {
            for (int i = 0; i < 80; i++) {
                Vec3 offset = new Vec3(random.nextFloat() * 0.7F, random.nextFloat() * 2.2F, random.nextFloat() * 0.7F);
                Vec3 motion = offset.subtract(0.35, 1.1, 0.35).normalize().scale(0.25);
                level().addParticle(ParticleTypes.SMOKE, getX() + offset.x, getY() + offset.y, getZ() + offset.z,
                        motion.x, motion.y, motion.z);
            }
        } else {
            super.handleEntityEvent(event);
        }
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(VOLATILE, false);
        builder.define(VARIANT, 0);
        builder.define(GLOW, 1F);
        builder.define(ANIMATION, new CompoundTag());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        lootState = tag.getCompound("BetweenlandsLoot").copy();
        if (speciesGoals != null) speciesGoals.load(tag);
        if (tag.contains("glowStrength", 99)) {
            entityData.set(GLOW, Mth.clamp(tag.getFloat("glowStrength"), 0F, 8F));
        }
        entityData.set(ANIMATION, tag.getCompound("Animation").copy());
        if (tag.contains("Variant")) {
            entityData.set(VARIANT, tag.getInt("Variant"));
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (!lootState.isEmpty()) tag.put("BetweenlandsLoot", lootState.copy());
        if (speciesGoals != null) speciesGoals.save(tag);
        tag.putInt("Variant", variant());
        if (modelId.equals("firefly") || modelId.equals("draeton_firefly")) {
            tag.putFloat("glowStrength", entityData.get(GLOW));
        }
        if (!animation().isEmpty()) {
            tag.put("Animation", animation().copy());
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (speciesGoals != null && !isNoAi()) speciesGoals.tick();
        switch (modelId) {
            case "firefly", "draeton_firefly" -> tickGlow();
            case "chiromaw_hatchling" -> tickHatchling();
            case "flame_jet", "gas_cloud", "triggered_falling_block" -> EntityVisuals.tick(modelId, this);
            case "frog" -> {
                previousJumpTicks = jumpTicks;
                jumpTicks = onGround() || (isInWater() && getDeltaMovement().lengthSqr() < 1.0E-6) ? 0 : jumpTicks + 1;
            }
            case "sludge", "smoll_sludge" -> {
                previousSquish = squish;
                squish += (squishAmount - squish) * 0.5F;
                if (onGround() != groundedLastTick) {
                    squishAmount = onGround() ? -0.5F : 1F;
                }
                groundedLastTick = onGround();
                squishAmount *= 0.8F;
            }
            case "mire_snail_egg" -> {
                pulseSpeed = Math.max(0.3F, pulseSpeed) * 0.8F;
                pulsePhase += pulseSpeed * 0.5F;
            }
        }
    }

    private void tickHatchling() {
        if (!level().isClientSide || variant() == 1) return;
        CompoundTag pose = animation();
        if (!pose.getBoolean("Hungry") && !pose.getBoolean("Chewing")
                && (!pose.contains("Rise", 99) || pose.getFloat("Rise") >= 40)) {
            if (armTicks <= 0 && random.nextInt(200) == 0) armTicks = 30;
            if (blinkTicks <= 0 && random.nextInt(200) == 0) blinkTicks = random.nextBoolean() ? 10 : 5;
        }
        if (armTicks > 0) armTicks--;
        if (blinkTicks > 0) blinkTicks--;
    }

    public int armTicks() {
        return armTicks;
    }

    public int hatchlingSkin() {
        int skin = variant();
        if (skin != 0 && skin != 2) return skin;
        return switch (blinkTicks) {
            case 10, 9, 4, 3 -> skin + 3;
            case 8, 7, 2, 1 -> skin + 4;
            default -> skin;
        };
    }

    private void tickGlow() {
        previousGlowTicks = glowTicks;
        if (!isAlive()) {
            glowTicks = 0;
            return;
        }
        boolean active = entityData.get(GLOW) > 0;
        if (!level().isClientSide && random.nextDouble() < (active ? 0.00083D : 0.0025D)) {
            active = !active;
            entityData.set(GLOW, active ? 1F : 0F);
        }
        glowTicks = Mth.clamp(glowTicks + (active ? 1 : -1), 0, 20);
    }

    public float glow(float partial) {
        return Mth.lerp(partial, previousGlowTicks, glowTicks) * entityData.get(GLOW) / 20F;
    }

    public float jumpFrame(float partial) {
        return Mth.lerp(partial, previousJumpTicks, jumpTicks);
    }

    public float squish(float partial) {
        return Mth.lerp(partial, previousSquish, squish);
    }

    public float eggPulse() {
        return (Mth.sin(pulsePhase) + 0.5F) * 0.3F * 0.2F;
    }
}

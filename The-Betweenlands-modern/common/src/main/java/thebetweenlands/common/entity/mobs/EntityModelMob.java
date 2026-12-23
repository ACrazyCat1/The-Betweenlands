package thebetweenlands.common.entity.mobs;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityVisuals;

/** Shared spawnable body until each species has its own behavior. No goals or natural spawn rules. */
public final class EntityModelMob extends PathfinderMob {
    private static final EntityDataAccessor<Integer> VARIANT =
            SynchedEntityData.defineId(EntityModelMob.class, EntityDataSerializers.INT);

    private static final EntityDataAccessor<CompoundTag> ANIMATION =
            SynchedEntityData.defineId(EntityModelMob.class, EntityDataSerializers.COMPOUND_TAG);

    private static final EntityDataAccessor<Float> GLOW =
            SynchedEntityData.defineId(EntityModelMob.class, EntityDataSerializers.FLOAT);

    private final String modelId;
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
                    "chiromaw", "chiromaw_tame", "chiromaw_greebling_rider", "draeton_chiromaw_tamed",
                    "chiromaw_matriarch" -> setNoGravity(true);
        }
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(VARIANT, 0);
        builder.define(GLOW, 1F);
        builder.define(ANIMATION, new CompoundTag());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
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

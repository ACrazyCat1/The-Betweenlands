package thebetweenlands.common.entity.mobs;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.ai.EntityAIFlyingWander;
import thebetweenlands.common.entity.ai.EntityAISeekRainShelter;
import thebetweenlands.common.entity.movement.FlightMoveHelper;

public class EntityFirefly extends EntityModelMob {
    private static final EntityDataAccessor<Float> GLOW =
            SynchedEntityData.defineId(EntityFirefly.class, EntityDataSerializers.FLOAT);
    private int glowTicks;
    private int previousGlowTicks;

    public EntityFirefly(EntityType<? extends EntityFirefly> type, Level level) {
        super(type, level);
        setNoGravity(true);
        navigation = new FlyingPathNavigation(this, level);
        moveControl = new FlightMoveHelper(this);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.035);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new EntityAISeekRainShelter(this, 0.8));
        goalSelector.addGoal(2, new EntityAIFlyingWander(this, 0.5));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(GLOW, 1F);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putFloat("glowStrength", entityData.get(GLOW));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("glowStrength", 99)) {
            entityData.set(GLOW, Mth.clamp(tag.getFloat("glowStrength"), 0F, 8F));
        }
    }

    @Override
    public void tick() {
        super.tick();
        tickGlow();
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
}

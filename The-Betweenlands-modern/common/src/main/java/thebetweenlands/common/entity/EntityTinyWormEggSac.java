package thebetweenlands.common.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.SoundRegistry;

public class EntityTinyWormEggSac extends EntityProximitySpawner {
    private static final byte EVENT_GOOP_PARTICLES = 100;

    public EntityTinyWormEggSac(EntityType<? extends EntityTinyWormEggSac> type, Level level) {
        super(type, level);
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide && level().getGameTime() % 5 == 0) checkArea();
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public void push(double x, double y, double z) {
        setDeltaMovement(0, getDeltaMovement().y + y, 0);
    }

    @Override
    public boolean hurt(DamageSource source, float damage) {
        if (source.isCreativePlayer()) discard();
        return false;
    }

    @Override
    public void kill() {
        discard();
    }

    @Override
    protected void performPostSpawnaction(Entity target, Entity spawned) {
        level().broadcastEntityEvent(this, EVENT_GOOP_PARTICLES);
        playSound(getDeathSound(), 0.5F, 1);
    }

    @Override
    public void handleEntityEvent(byte event) {
        if (event != EVENT_GOOP_PARTICLES) {
            super.handleEntityEvent(event);
            return;
        }
        for (int i = 0; i <= 200; i++) {
            level().addParticle(ParticleTypes.ITEM_SNOWBALL, getRandomX(0.5), getY() + 0.25 + random.nextDouble(),
                    getRandomZ(0.5), 0, 0, 0);
        }
    }

    @Override protected SoundEvent getAmbientSound() { return SoundRegistry.WORM_EGG_SAC_LIVING; }
    @Override protected SoundEvent getDeathSound() { return SoundRegistry.WORM_EGG_SAC_SQUISH; }
    @Override protected float getProximityHorizontal() { return 3; }
    @Override protected float getProximityVertical() { return 1; }
    @Override protected boolean canSneakPast() { return true; }
    @Override protected boolean checkSight() { return true; }
    @Override protected int getEntitySpawnCount() { return 4; }
    @Override protected boolean isSingleUse() { return true; }
    @Override protected int maxUseCount() { return 0; }

    @Override
    protected Entity getEntitySpawned() {
        return BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("tiny_sludge_worm")).create(level());
    }
}

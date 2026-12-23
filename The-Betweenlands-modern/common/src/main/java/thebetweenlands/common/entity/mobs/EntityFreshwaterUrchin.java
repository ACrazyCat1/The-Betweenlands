package thebetweenlands.common.entity.mobs;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityProximitySpawner;
import thebetweenlands.common.registries.SoundRegistry;

public class EntityFreshwaterUrchin extends EntityProximitySpawner {
    private int spikeGrowTimer = 80;
    private int spikeBoxTimer;

    public EntityFreshwaterUrchin(EntityType<? extends EntityFreshwaterUrchin> type, Level level) {
        super(type, level);
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (level().getDifficulty() != Difficulty.PEACEFUL) checkAOEDamage();
        if (spikeGrowTimer < 80) setAnimationValue("SpikeTicks", ++spikeGrowTimer);
        if (spikeBoxTimer > 0 && ++spikeBoxTimer >= 10) spikeBoxTimer = 0;
        if (spikeGrowTimer >= 80 && level().getGameTime() % 5 == 0) checkAreaHere();
    }

    private boolean canHit(LivingEntity target) {
        return !(target instanceof EntityFreshwaterUrchin)
                && !(target instanceof Player player && (player.isCreative() || player.isSpectator()));
    }

    private void checkAOEDamage() {
        var victims = level().getEntitiesOfClass(LivingEntity.class, spikesBox(), this::canHit);
        if (!victims.isEmpty() && victims.getFirst().invulnerableTime == 0) {
            victims.getFirst().hurt(damageSources().mobAttack(this), 2);
            spikeBoxTimer = 0;
        }
    }

    public void checkAreaHere() {
        if (level().getDifficulty() == Difficulty.PEACEFUL || !isInWater()) return;
        for (var target : level().getEntitiesOfClass(LivingEntity.class, proximityBox(), this::canHit)) {
            if (target instanceof EntityAnadia) continue;
            if (canSneakPast() && target.isShiftKeyDown() || checkSight() && !hasLineOfSight(target)) return;
            playSound(SoundRegistry.URCHIN_SHOOT, 1, 1.5F + (random.nextFloat() - random.nextFloat()) * 0.5F);
            spikeGrowTimer = 0;
            spikeBoxTimer = 1;
            setAnimationValue("SpikeTicks", 0);
            return;
        }
    }

    @Override
    public AABB proximityBox() {
        return new AABB(getX() - 0.5, getY(), getZ() - 0.5, getX() + 0.5, getY() + 1, getZ() + 0.5)
                .inflate(getProximityHorizontal(), getProximityVertical(), getProximityHorizontal())
                .move(0, getProximityVertical() + getBbHeight(), 0);
    }

    public AABB spikesBox() {
        double x = getProximityHorizontal() * spikeBoxTimer / 10;
        double y = getProximityVertical() * spikeBoxTimer / 10;
        return new AABB(getX() - 0.5, getY(), getZ() - 0.5, getX() + 0.5, getY() + 0.5, getZ() + 0.5)
                .inflate(x, y, x).move(0, y, 0);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypes.DROWN)) return false;
        if (source.getDirectEntity() instanceof LivingEntity attacker && attacker.invulnerableTime <= 0
                && attacker.getMainHandItem().isEmpty() && !(attacker instanceof EntityFreshwaterUrchin)) {
            attacker.hurt(damageSources().mobAttack(this), 2);
        }
        return super.hurt(source, amount);
    }

    @Override
    public void travel(Vec3 input) {
        if (!isEffectiveAi()) {
            super.travel(input);
        } else if (isInWater()) {
            moveRelative(0.1F, input);
            move(MoverType.SELF, getDeltaMovement());
            setDeltaMovement(getDeltaMovement().scale(0.75).add(0, -0.006, 0));
        } else {
            move(MoverType.SELF, getDeltaMovement());
            setDeltaMovement(0, -0.2, 0);
        }
    }

    @Override protected float getProximityHorizontal() { return 2; }
    @Override protected float getProximityVertical() { return 1; }
    @Override protected boolean canSneakPast() { return true; }
    @Override protected boolean checkSight() { return true; }
    @Override protected Entity getEntitySpawned() { return null; }
    @Override protected int getEntitySpawnCount() { return 0; }
    @Override protected boolean isSingleUse() { return false; }
    @Override protected int maxUseCount() { return 0; }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("spikeGrowTimer", spikeGrowTimer);
        tag.putInt("spikeBoxTimer", spikeBoxTimer);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("spikeGrowTimer")) spikeGrowTimer = tag.getInt("spikeGrowTimer");
        if (tag.contains("spikeBoxTimer")) spikeBoxTimer = tag.getInt("spikeBoxTimer");
    }
}

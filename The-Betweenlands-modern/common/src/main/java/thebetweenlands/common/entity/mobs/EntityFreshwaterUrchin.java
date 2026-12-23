package thebetweenlands.common.entity.mobs;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import thebetweenlands.common.entity.EntityModelMob;

public class EntityFreshwaterUrchin extends EntityModelMob {
    private int spikeGrowTimer = 80;
    private int spikeBoxTimer;

    public EntityFreshwaterUrchin(EntityType<? extends EntityFreshwaterUrchin> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0);
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (spikeGrowTimer < 80) setAnimationValue("SpikeTicks", ++spikeGrowTimer);
        if (level().getDifficulty() == Difficulty.PEACEFUL) return;
        if (spikeGrowTimer >= 80 && level().getGameTime() % 5 == 0) {
            var area = new AABB(getX() - 2.5, getY() + getBbHeight(), getZ() - 2.5,
                    getX() + 2.5, getY() + getBbHeight() + 3, getZ() + 2.5);
            if (!level().getEntitiesOfClass(LivingEntity.class, area, target -> !(target instanceof EntityFreshwaterUrchin)
                    && !(target instanceof EntityAnadia) && canAttack(target) && hasLineOfSight(target)).isEmpty()) {
                spikeGrowTimer = 0;
                spikeBoxTimer = 1;
            }
        }
        if (spikeBoxTimer > 0) {
            double y = spikeBoxTimer * 0.1;
            var area = getBoundingBox().inflate(y * 2, y, y * 2).move(0, y, 0);
            for (var victim : level().getEntitiesOfClass(LivingEntity.class, area)) {
                if (!(victim instanceof EntityFreshwaterUrchin) && canAttack(victim) && victim.invulnerableTime == 0)
                    victim.hurt(damageSources().mobAttack(this), 2);
            }
            if (++spikeBoxTimer > 10) spikeBoxTimer = 0;
        }
    }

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

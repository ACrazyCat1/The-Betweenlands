package thebetweenlands.common.entity.mobs;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import thebetweenlands.common.capability.PlayerScent;
import thebetweenlands.common.capability.swarmed.SwarmedCapability;
import thebetweenlands.common.entity.ai.EntityAINearestAttackableTargetNonImmune;

public class EntitySwarm extends EntityClimberBase {
    private float swarmSize = 1;

    public EntitySwarm(EntityType<? extends EntitySwarm> type, Level level) {
        super(type, level);
        setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.FOLLOW_RANGE, 24).add(Attributes.ATTACK_DAMAGE, 2);
    }

    @Override
    protected void registerGoals() {
        targetSelector.addGoal(0, new EntityAINearestAttackableTargetNonImmune<>(this, Player.class,
                            1, false, false, null, PlayerScent::ignoresInfestation));
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (isOnFire() || isInWater()) swarmSize = Math.max(0.1F, swarmSize - 0.005F);
        float range = 3.25F;
        for (Player player : level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(range))) {
            float distance = distanceTo(player);
            if (distance < range && hasLineOfSight(player)) {
                SwarmedCapability.of(player).expose((1 - distance / range) * 0.03F * Math.min(swarmSize * 1.75F, 1));
            }
        }
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        if (!super.doHurtTarget(target)) return false;
        if (target instanceof Player player) SwarmedCapability.of(player).expose(0.33F);
        return true;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putFloat("SwarmSize", swarmSize);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("SwarmSize")) swarmSize = tag.getFloat("SwarmSize");
    }
}

package thebetweenlands.common.entity.mobs;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.ai.EntityAIHurtByTargetImproved;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.SoundRegistry;

public class EntityRockSnot extends EntityModelMob {
    private int spawnDelayCounter;

    public EntityRockSnot(EntityType<? extends EntityRockSnot> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.ATTACK_DAMAGE, 1)
                .add(Attributes.FOLLOW_RANGE, 20);
    }

    @Override
    protected void registerGoals() {
        targetSelector.addGoal(0, new EntityAIHurtByTargetImproved(this, true));
        goalSelector.addGoal(2, new EntityAIShootTendril());
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (spawnDelayCounter > 0) spawnDelayCounter--;
        if (isVehicle()) {
            if (tickCount % 20 == 0) getFirstPassenger().hurt(damageSources().mobAttack(this), 1);
            return;
        }
        if (getTarget() == null && tickCount % 5 == 0) {
            var targets = level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(4, 2, 4).move(0, 2, 0),
                    target -> !(target instanceof EntityRockSnot) && canAttack(target) && !target.isPassenger()
                            && !(target instanceof Player && lootState().getBoolean("placed_by_player")));
            if (!targets.isEmpty()) setTarget(targets.getFirst());
        }
    }

    private class EntityAIShootTendril extends Goal {
        @Override
        public boolean canUse() {
            return getTarget() != null && !isVehicle() && spawnDelayCounter == 0 && hasLineOfSight(getTarget())
                    && distanceToSqr(getTarget()) <= 36 && level().getEntitiesOfClass(EntityRockSnotTendril.class,
                    getBoundingBox().inflate(12), tendril -> tendril.belongsTo(EntityRockSnot.this)).size() < 4;
        }

        @Override
        public void start() {
            var tendril = (EntityRockSnotTendril) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("rock_snot_tendril")).create(level());
            tendril.shoot(EntityRockSnot.this, getTarget());
            level().addFreshEntity(tendril);
            spawnDelayCounter = 10;
            playSound(SoundRegistry.ROCK_SNOT_ATTACK);
        }
    }
}

package thebetweenlands.common.entity.mobs;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.MoveTowardsRestrictionGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityShock;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.SoundRegistry;

public class EntityJellyfishCave extends EntityJellyfish {
    public EntityJellyfishCave(EntityType<? extends EntityJellyfishCave> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.FOLLOW_RANGE, 12);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new MeleeAttackGoal(this, 0.5, false) {
            @Override protected void checkAndPerformAttack(LivingEntity enemy) {
                // Pursue the target. Contact stings and the shock handle damage.
            }
        });
        goalSelector.addGoal(1, new MoveTowardsRestrictionGoal(this, 0.4));
        goalSelector.addGoal(2, new RandomSwimmingGoal(this, 0.5, 20));
        targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        var target = getTarget();
        if (target == null || level().getDifficulty() == Difficulty.PEACEFUL) return;
        if (distanceToSqr(target) < 36 && random.nextInt(20) == 0 && level() instanceof ServerLevel server) {
            server.sendParticles(ParticleTypes.ELECTRIC_SPARK, getX(), getY(), getZ(), 6, 0.4, 0.4, 0.4, 0);
        }
        if (distanceToSqr(target) < 9 && tickCount % 20 == 0 && target.isInWater() && hasLineOfSight(target)) {
            var shock = (EntityShock) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("shock")).create(level());
            if (shock != null) {
                shock.start(this, this, (float) getAttributeValue(Attributes.ATTACK_DAMAGE) * 0.75F, true);
                level().addFreshEntity(shock);
                playSound(SoundRegistry.JELLYFISH_ZAP, 1, 0.8F + random.nextFloat());
            }
        }
    }
}

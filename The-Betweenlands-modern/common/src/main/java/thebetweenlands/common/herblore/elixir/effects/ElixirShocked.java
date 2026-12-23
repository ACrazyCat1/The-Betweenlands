package thebetweenlands.common.herblore.elixir.effects;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import thebetweenlands.common.registries.BlockRegistry;

public final class ElixirShocked extends MobEffect {
    public ElixirShocked() {
        super(MobEffectCategory.HARMFUL, 0x91DBFF);
        addAttributeModifier(Attributes.MOVEMENT_SPEED, BlockRegistry.id("shocked"), -0.95, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int ticks, int strength) {
        return true;
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int strength) {
        if (entity.level() instanceof ServerLevel server && entity.getRandom().nextInt(20) == 0) {
            server.sendParticles(ParticleTypes.ELECTRIC_SPARK, entity.getX(), entity.getY(0.5), entity.getZ(), 6, 0.3, 0.4, 0.3, 0);
        }
        return true;
    }
}

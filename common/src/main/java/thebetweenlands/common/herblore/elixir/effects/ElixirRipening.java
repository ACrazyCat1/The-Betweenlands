package thebetweenlands.common.herblore.elixir.effects;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import thebetweenlands.common.capability.decay.DecayStats;

public final class ElixirRipening extends MobEffect {
    public ElixirRipening() {
        super(MobEffectCategory.BENEFICIAL, 0x8DBDEE);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int ticks, int strength) {
        return ticks % Math.max(1, 100 >> strength) == 0;
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int strength) {
        if (entity instanceof Player player && DecayStats.isDecayEnabled(player)) {
            DecayStats.of(player).cure(1, 0.6F);
        }
        return true;
    }
}

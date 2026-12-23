package thebetweenlands.common.entity.mobs;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import thebetweenlands.common.capability.decay.DecayStats;
import thebetweenlands.common.entity.EntityModelObject;
import thebetweenlands.common.herblore.elixir.ElixirEffectRegistry;

public class EntitySludgeJet extends EntityModelObject {
    public EntitySludgeJet(EntityType<? extends EntitySludgeJet> type, Level level) {
        super(type, level, "sludge_jet");
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (tickCount > 20) {
            discard();
            return;
        }
        for (var player : level().getEntitiesOfClass(Player.class, getBoundingBox())) {
            if (!player.isSpectator()) {
                var decay = BuiltInRegistries.MOB_EFFECT.getHolderOrThrow(ElixirEffectRegistry.EFFECT_DECAY);
                if (player.hasEffect(decay)) player.addEffect(new MobEffectInstance(decay, 60, 3));
                DecayStats.of(player).addDecayAcceleration(0.1F);
                player.push(0, 0.2, 0);
                player.hurtMarked = true;
            }
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        return false;
    }
}

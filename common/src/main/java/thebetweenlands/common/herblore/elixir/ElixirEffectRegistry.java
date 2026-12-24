package thebetweenlands.common.herblore.elixir;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffect;
import thebetweenlands.common.herblore.elixir.effects.ElixirDecay;
import thebetweenlands.common.herblore.elixir.effects.ElixirRipening;
import thebetweenlands.common.herblore.elixir.effects.ElixirShocked;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.WorldgenRegistry;

public final class ElixirEffectRegistry {
    public static final ResourceKey<MobEffect> EFFECT_DECAY = ResourceKey.create(BuiltInRegistries.MOB_EFFECT.key(), BlockRegistry.id("decay"));
    public static final ResourceKey<MobEffect> EFFECT_RIPENING = ResourceKey.create(BuiltInRegistries.MOB_EFFECT.key(), BlockRegistry.id("ripening"));
    public static final ResourceKey<MobEffect> EFFECT_SHOCKED = ResourceKey.create(BuiltInRegistries.MOB_EFFECT.key(), BlockRegistry.id("shocked"));

    public static final ResourceKey<MobEffect> ROOT_BOUND = ResourceKey.create(BuiltInRegistries.MOB_EFFECT.key(), BlockRegistry.id("root_bound"));

    private ElixirEffectRegistry() {}

    public static void register(WorldgenRegistry.Registrar<MobEffect> entries) {
        entries.register(ROOT_BOUND.location().getPath(), PotionRootBound::new);
        entries.register(EFFECT_DECAY.location().getPath(), ElixirDecay::new);
        entries.register(EFFECT_RIPENING.location().getPath(), ElixirRipening::new);
        entries.register(EFFECT_SHOCKED.location().getPath(), ElixirShocked::new);
    }
}

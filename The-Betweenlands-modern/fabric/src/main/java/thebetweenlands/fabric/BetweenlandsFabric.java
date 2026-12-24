package thebetweenlands.fabric;

import net.minecraft.world.level.GameRules;
import thebetweenlands.common.capability.decay.DecayStats;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import thebetweenlands.common.network.clientbound.MobEffectPayload;
import thebetweenlands.common.network.serverbound.PlayerActionPayload;
import thebetweenlands.common.world.storage.location.AmbienceSnapshot;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.material.Fluid;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.EntityRegistry;
import thebetweenlands.common.registries.FluidRegistry;
import thebetweenlands.common.registries.Registries;
import thebetweenlands.common.registries.WorldgenRegistry;

public final class BetweenlandsFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        DecayStats.decayRule = net.fabricmc.fabric.api.gamerule.v1.GameRuleRegistry.register(
                "blDecay", GameRules.Category.PLAYER, net.fabricmc.fabric.api.gamerule.v1.GameRuleFactory.createBooleanRule(true));
        PayloadTypeRegistry.playC2S().register(PlayerActionPayload.TYPE, PlayerActionPayload.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(PlayerActionPayload.TYPE, (payload, context) -> payload.handle(context.player()));
        PayloadTypeRegistry.playS2C().register(AmbienceSnapshot.TYPE, AmbienceSnapshot.CODEC);
        PayloadTypeRegistry.playS2C().register(MobEffectPayload.TYPE, MobEffectPayload.CODEC);
        MobEffectPayload.registerSender(ServerPlayNetworking::send);
        AmbienceSnapshot.registerSender(ServerPlayNetworking::send);
        Registries.Side side = FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT
                ? Registries.Side.CLIENT : Registries.Side.SERVER;
        Registries.INSTANCE.preInit(side, FluidRegistry::vanillaFactories,
                BetweenlandsFabric::registerFluid,
                (name, factory) -> registerEntry(BuiltInRegistries.BLOCK, name, factory),
                (name, factory) -> registerEntry(BuiltInRegistries.ITEM, name, factory),
                (source, properties) -> new BucketItem(source.get(), properties),
                (name, factory) -> registerEntry(BuiltInRegistries.CHUNK_GENERATOR, name, factory));
        Registries.INSTANCE.init(BetweenlandsFabric::register);
        EntityRegistry.registerAttributes(FabricDefaultAttributeRegistry::register);
        BiomeModifications.addFeature(BiomeSelectors.tag(TagKey.create(net.minecraft.core.registries.Registries.BIOME,
                BlockRegistry.id("has_druid_circle"))), GenerationStep.Decoration.SURFACE_STRUCTURES,
                ResourceKey.create(net.minecraft.core.registries.Registries.PLACED_FEATURE, BlockRegistry.id("druid_circle")));
    }

    private static <T extends Fluid> Supplier<T> registerFluid(String name, Supplier<T> factory) {
        T fluid = Registry.register(BuiltInRegistries.FLUID, BlockRegistry.id(name), factory.get());
        return () -> fluid;
    }

    private static <T> Supplier<T> registerEntry(Registry<T> registry, String name, Supplier<? extends T> factory) {
        T entry = Registry.register(registry, BlockRegistry.id(name), factory.get());
        return () -> entry;
    }

    private static <T> void register(Registry<T> registry, Consumer<WorldgenRegistry.Registrar<T>> entries) {
        entries.accept((name, factory) -> registerEntry(registry, name, factory));
    }
}

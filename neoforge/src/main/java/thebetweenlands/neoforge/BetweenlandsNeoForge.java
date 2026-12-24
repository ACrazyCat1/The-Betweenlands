package thebetweenlands.neoforge;

import net.minecraft.world.level.GameRules;
import thebetweenlands.common.capability.decay.DecayStats;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import thebetweenlands.client.audio.ambience.AmbienceEnvironment;
import thebetweenlands.client.network.MobEffectHandler;
import thebetweenlands.common.network.clientbound.MobEffectPayload;
import thebetweenlands.common.network.serverbound.PlayerActionPayload;
import thebetweenlands.common.world.storage.location.AmbienceSnapshot;
import com.mojang.serialization.MapCodec;
import java.util.function.Consumer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.sounds.SoundEvents;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import net.minecraft.world.level.chunk.ChunkGenerator;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import thebetweenlands.common.block.terrain.BetweenlandsLiquidBlock;
import thebetweenlands.common.fluid.BetweenlandsLiquid;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.EntityRegistry;
import thebetweenlands.common.registries.ItemRegistry;
import thebetweenlands.common.registries.WorldgenRegistry;
import thebetweenlands.common.world.gen.BetweenlandsDebugLevelSource;

@Mod(BlockRegistry.MOD_ID)
public final class BetweenlandsNeoForge {
    private static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, BlockRegistry.MOD_ID);
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, BlockRegistry.MOD_ID);
    private static final DeferredRegister<MapCodec<? extends ChunkGenerator>> CHUNK_GENERATORS =
            DeferredRegister.create(Registries.CHUNK_GENERATOR, BlockRegistry.MOD_ID);

    private static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, BlockRegistry.MOD_ID);
    private static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID, BlockRegistry.MOD_ID);

    static {
        for (var liquid : BetweenlandsLiquid.values()) {
            var type = FLUID_TYPES.register(liquid.path(),
                    () -> new BetweenlandsFluidType(liquid, FluidType.Properties.create()
                            .descriptionId("block.thebetweenlands." + liquid.path())
                            .density(liquid.density()).viscosity(liquid.viscosity()).temperature(liquid.temperature())
                            .canPushEntity(liquid.isWater()).canSwim(liquid.isWater()).canDrown(liquid.isWater())
                            .fallDistanceModifier(liquid.isWater() ? 0 : 1).canExtinguish(liquid.isWater())
                            .canHydrate(liquid.isWater()).supportsBoating(liquid.isWater())
                            .canConvertToSource(liquid == BetweenlandsLiquid.SWAMP_WATER)
                            .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
                            .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)));
            var source = FLUIDS.register(liquid.path(), () -> new BetweenlandsFluidType.Source(liquid, type));
            FLUIDS.register(liquid.flowingPath(), () -> new BetweenlandsFluidType.Flowing(liquid, type));
            BLOCKS.register(liquid.path(), () -> new BetweenlandsLiquidBlock(liquid, source));
            ITEMS.register(liquid.bucketPath(),
                    () -> new BucketItem(source.get(), new Item.Properties().stacksTo(1).craftRemainder(Items.BUCKET)));
        }
        BlockRegistry.register((name, factory, itemName) -> {
            DeferredHolder<Block, Block> block = BLOCKS.register(name, factory);
            ITEMS.register(itemName, () -> new BlockItem(block.get(), new Item.Properties()));
            return block;
        });
        ItemRegistry.register(ITEMS::register);
        CHUNK_GENERATORS.register(BetweenlandsDebugLevelSource.ID.getPath(), () -> BetweenlandsDebugLevelSource.CODEC);
    }

    public BetweenlandsNeoForge(IEventBus modBus) {
        DecayStats.decayRule = GameRules.register(
                "blDecay", GameRules.Category.PLAYER, GameRules.BooleanValue.create(true));
        modBus.addListener((RegisterPayloadHandlersEvent event) -> event.registrar("5").playToClient(
                AmbienceSnapshot.TYPE, AmbienceSnapshot.CODEC, (snapshot, context) -> AmbienceEnvironment.receive(snapshot)));
        modBus.addListener((RegisterPayloadHandlersEvent event) -> event.registrar("1").playToClient(
                MobEffectPayload.TYPE, MobEffectPayload.CODEC, (payload, context) -> MobEffectHandler.receive(payload)));
        MobEffectPayload.registerSender(PacketDistributor::sendToPlayer);
        modBus.addListener((RegisterPayloadHandlersEvent event) -> event.registrar("1").playToServer(
                PlayerActionPayload.TYPE, PlayerActionPayload.CODEC, (payload, context) -> {
                    if (context.player() instanceof ServerPlayer player) payload.handle(player);
                }));
        PlayerActionPayload.registerSender(PacketDistributor::sendToServer);
        AmbienceSnapshot.registerSender(PacketDistributor::sendToPlayer);
        modBus.addListener((EntityAttributeCreationEvent event) -> {
            EntityRegistry.registerAttributes((type, attributes) -> event.put(type, attributes.build()));
        });
        FLUID_TYPES.register(modBus);
        FLUIDS.register(modBus);
        BLOCKS.register(modBus);
        ITEMS.register(modBus);
        CHUNK_GENERATORS.register(modBus);
        thebetweenlands.common.registries.Registries.INSTANCE.init(new WorldgenRegistry.RegistryRegistrar() {
            @Override
            public <T> void register(Registry<T> registry, Consumer<WorldgenRegistry.Registrar<T>> entries) {
                DeferredRegister<T> register = DeferredRegister.create(registry.key(), BlockRegistry.MOD_ID);
                entries.accept((name, factory) -> register.register(name, factory));
                register.register(modBus);
            }
        });
    }
}

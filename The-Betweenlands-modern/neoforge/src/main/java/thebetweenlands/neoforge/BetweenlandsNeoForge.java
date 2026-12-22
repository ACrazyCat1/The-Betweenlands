package thebetweenlands.neoforge;

import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import thebetweenlands.client.audio.ambience.AmbienceEnvironment;
import thebetweenlands.common.world.storage.location.AmbienceSnapshot;
import com.mojang.serialization.MapCodec;
import java.util.function.Consumer;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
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
import thebetweenlands.common.entity.mobs.EntityGecko;
import thebetweenlands.common.entity.mobs.EntitySwampHag;
import thebetweenlands.common.fluid.BetweenlandsLiquid;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.CreativeTabRegistry;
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
        modBus.addListener((RegisterPayloadHandlersEvent event) -> event.registrar("1").playToClient(
                AmbienceSnapshot.TYPE, AmbienceSnapshot.CODEC, (snapshot, context) -> AmbienceEnvironment.receive(snapshot)));
        AmbienceSnapshot.registerSender(PacketDistributor::sendToPlayer);
        modBus.addListener((EntityAttributeCreationEvent event) -> {
            event.put(EntityRegistry.gecko(), EntityGecko.createAttributes().build());
            event.put(EntityRegistry.swampHag(), EntitySwampHag.createAttributes().build());
        });
        FLUID_TYPES.register(modBus);
        FLUIDS.register(modBus);
        BLOCKS.register(modBus);
        ITEMS.register(modBus);
        CHUNK_GENERATORS.register(modBus);
        register(Registries.CREATIVE_MODE_TAB, CreativeTabRegistry::register, modBus);
        register(Registries.ENTITY_TYPE, EntityRegistry::register, modBus);
        register(Registries.DENSITY_FUNCTION_TYPE, WorldgenRegistry::registerDensityFunctions, modBus);
        register(Registries.CARVER, WorldgenRegistry::registerCarvers, modBus);
        register(Registries.FEATURE, WorldgenRegistry::registerFeatures, modBus);
        register(Registries.STRUCTURE_TYPE, WorldgenRegistry::registerStructures, modBus);
        register(Registries.STRUCTURE_PIECE, WorldgenRegistry::registerStructurePieces, modBus);
        register(Registries.BLOCK_ENTITY_TYPE, WorldgenRegistry::registerBlockEntities, modBus);
    }

    private static <T> void register(ResourceKey<? extends Registry<T>> registry,
                                     Consumer<WorldgenRegistry.Registrar<T>> entries, IEventBus bus) {
        DeferredRegister<T> register = DeferredRegister.create(registry, BlockRegistry.MOD_ID);
        entries.accept((name, factory) -> register.register(name, factory));
        register.register(bus);
    }
}

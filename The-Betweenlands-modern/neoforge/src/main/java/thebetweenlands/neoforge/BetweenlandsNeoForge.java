package thebetweenlands.neoforge;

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
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.sounds.SoundEvents;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import net.minecraft.world.level.chunk.ChunkGenerator;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.PlantItems;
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
    private static final DeferredHolder<FluidType, FluidType> SWAMP_WATER_TYPE = FLUID_TYPES.register("swamp_water",
            () -> new SwampWaterType(FluidType.Properties.create().descriptionId("block.thebetweenlands.swamp_water")
                    .density(1000).viscosity(1000).fallDistanceModifier(0).canExtinguish(true)
                    .canHydrate(true).supportsBoating(true).canConvertToSource(true)
                    .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
                    .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)));
    private static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID, BlockRegistry.MOD_ID);
    private static final DeferredHolder<Fluid, SwampWaterType.Source> SWAMP_WATER =
            FLUIDS.register("swamp_water", SwampWaterType.Source::new);

    static FluidType swampWaterType() {
        return SWAMP_WATER_TYPE.get();
    }

    static {
        FLUIDS.register("flowing_swamp_water", SwampWaterType.Flowing::new);
        BLOCKS.register("swamp_water", () -> new LiquidBlock(SWAMP_WATER.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.WATER)));
        ITEMS.register("swamp_water_bucket",
                () -> new BucketItem(SWAMP_WATER.get(), new Item.Properties().stacksTo(1).craftRemainder(Items.BUCKET)));
        PlantItems.register(ITEMS::register);
        BlockRegistry.register((name, factory, itemName) -> {
            DeferredHolder<Block, Block> block = BLOCKS.register(name, factory);
            ITEMS.register(itemName, () -> new BlockItem(block.get(), new Item.Properties()));
            return block;
        });
        CHUNK_GENERATORS.register(BetweenlandsDebugLevelSource.ID.getPath(), () -> BetweenlandsDebugLevelSource.CODEC);
    }

    public BetweenlandsNeoForge(IEventBus modBus) {
        FLUID_TYPES.register(modBus);
        FLUIDS.register(modBus);
        BLOCKS.register(modBus);
        ITEMS.register(modBus);
        CHUNK_GENERATORS.register(modBus);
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

package thebetweenlands.forge;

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
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.common.SoundActions;

import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.PlantItems;
import thebetweenlands.common.registries.WorldgenRegistry;
import thebetweenlands.common.world.gen.BetweenlandsDebugLevelSource;

@Mod(BlockRegistry.MOD_ID)
public final class BetweenlandsForge {
    private static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, BlockRegistry.MOD_ID);
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, BlockRegistry.MOD_ID);
    private static final DeferredRegister<MapCodec<? extends ChunkGenerator>> CHUNK_GENERATORS =
            DeferredRegister.create(Registries.CHUNK_GENERATOR, BlockRegistry.MOD_ID);

    private static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(ForgeRegistries.Keys.FLUID_TYPES, BlockRegistry.MOD_ID);
    private static final RegistryObject<FluidType> SWAMP_WATER_TYPE = FLUID_TYPES.register("swamp_water",
            () -> new SwampWaterType(FluidType.Properties.create().descriptionId("block.thebetweenlands.swamp_water")
                    .density(1000).viscosity(1000).fallDistanceModifier(0).canExtinguish(true)
                    .canHydrate(true).supportsBoating(true).canConvertToSource(true)
                    .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
                    .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)));
    private static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID, BlockRegistry.MOD_ID);
    private static final RegistryObject<SwampWaterType.Source> SWAMP_WATER = FLUIDS.register("swamp_water", SwampWaterType.Source::new);

    static FluidType swampWaterType() {
        return SWAMP_WATER_TYPE.get();
    }

    static {
        FLUIDS.register("flowing_swamp_water", SwampWaterType.Flowing::new);
        BLOCKS.register("swamp_water", () -> new LiquidBlock(SWAMP_WATER, BlockBehaviour.Properties.ofFullCopy(Blocks.WATER)));
        ITEMS.register("swamp_water_bucket",
                () -> new BucketItem(SWAMP_WATER, new Item.Properties().stacksTo(1).craftRemainder(Items.BUCKET)));
        PlantItems.register(ITEMS::register);
        BlockRegistry.register((name, factory, itemName) -> {
            RegistryObject<Block> block = BLOCKS.register(name, factory);
            ITEMS.register(itemName, () -> new BlockItem(block.get(), new Item.Properties()));
            return block;
        });
        CHUNK_GENERATORS.register(BetweenlandsDebugLevelSource.ID.getPath(), () -> BetweenlandsDebugLevelSource.CODEC);
    }

    public BetweenlandsForge(FMLJavaModLoadingContext context) {
        FLUID_TYPES.register(context.getModEventBus());
        FLUIDS.register(context.getModEventBus());
        BLOCKS.register(context.getModEventBus());
        ITEMS.register(context.getModEventBus());
        CHUNK_GENERATORS.register(context.getModEventBus());
        register(Registries.DENSITY_FUNCTION_TYPE, WorldgenRegistry::registerDensityFunctions, context.getModEventBus());
        register(Registries.CARVER, WorldgenRegistry::registerCarvers, context.getModEventBus());
        register(Registries.FEATURE, WorldgenRegistry::registerFeatures, context.getModEventBus());
        register(Registries.STRUCTURE_TYPE, WorldgenRegistry::registerStructures, context.getModEventBus());
        register(Registries.STRUCTURE_PIECE, WorldgenRegistry::registerStructurePieces, context.getModEventBus());
        register(Registries.BLOCK_ENTITY_TYPE, WorldgenRegistry::registerBlockEntities, context.getModEventBus());
    }

    private static <T> void register(ResourceKey<? extends Registry<T>> registry,
                                     Consumer<WorldgenRegistry.Registrar<T>> entries, IEventBus bus) {
        DeferredRegister<T> register = DeferredRegister.create(registry, BlockRegistry.MOD_ID);
        entries.accept((name, factory) -> register.register(name, factory));
        register.register(bus);
    }
}

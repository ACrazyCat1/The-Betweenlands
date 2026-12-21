package thebetweenlands.fabric;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.levelgen.GenerationStep;
import java.util.function.Consumer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import thebetweenlands.common.block.terrain.BetweenlandsLiquidBlock;
import thebetweenlands.common.fluid.BetweenlandsFluid;
import thebetweenlands.common.fluid.BetweenlandsLiquid;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.PlantItems;
import thebetweenlands.common.registries.WorldgenRegistry;
import thebetweenlands.common.world.gen.BetweenlandsDebugLevelSource;

public final class BetweenlandsFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        for (var liquid : BetweenlandsLiquid.values()) {
            var source = Registry.register(BuiltInRegistries.FLUID, BlockRegistry.id(liquid.path()),
                    new BetweenlandsFluid.Source(liquid));
            Registry.register(BuiltInRegistries.FLUID, BlockRegistry.id(liquid.flowingPath()),
                    new BetweenlandsFluid.Flowing(liquid));
            Registry.register(BuiltInRegistries.BLOCK, BlockRegistry.id(liquid.path()),
                    new BetweenlandsLiquidBlock(liquid, () -> source));
            Registry.register(BuiltInRegistries.ITEM, BlockRegistry.id(liquid.bucketPath()),
                    new BucketItem(source, new Item.Properties().stacksTo(1).craftRemainder(Items.BUCKET)));
        }
        BlockRegistry.register((name, factory, itemName) -> {
            Block block = Registry.register(BuiltInRegistries.BLOCK, BlockRegistry.id(name), factory.get());
            Registry.register(BuiltInRegistries.ITEM, BlockRegistry.id(itemName),
                    new BlockItem(block, new Item.Properties()));
            return () -> block;
        });
        PlantItems.register((name, factory) -> Registry.register(BuiltInRegistries.ITEM,
                BlockRegistry.id(name), factory.get()));
        Registry.register(BuiltInRegistries.CHUNK_GENERATOR, BetweenlandsDebugLevelSource.ID,
                BetweenlandsDebugLevelSource.CODEC);
        register(BuiltInRegistries.DENSITY_FUNCTION_TYPE, WorldgenRegistry::registerDensityFunctions);
        register(BuiltInRegistries.CARVER, WorldgenRegistry::registerCarvers);
        register(BuiltInRegistries.FEATURE, WorldgenRegistry::registerFeatures);
        register(BuiltInRegistries.STRUCTURE_TYPE, WorldgenRegistry::registerStructures);
        register(BuiltInRegistries.STRUCTURE_PIECE, WorldgenRegistry::registerStructurePieces);
        register(BuiltInRegistries.BLOCK_ENTITY_TYPE, WorldgenRegistry::registerBlockEntities);
        BiomeModifications.addFeature(BiomeSelectors.tag(TagKey.create(Registries.BIOME,
                BlockRegistry.id("has_druid_circle"))), GenerationStep.Decoration.SURFACE_STRUCTURES,
                ResourceKey.create(Registries.PLACED_FEATURE, BlockRegistry.id("druid_circle")));
    }

    private static <T> void register(Registry<T> registry, Consumer<WorldgenRegistry.Registrar<T>> entries) {
        entries.accept((name, factory) -> Registry.register(registry, BlockRegistry.id(name), factory.get()));
    }
}

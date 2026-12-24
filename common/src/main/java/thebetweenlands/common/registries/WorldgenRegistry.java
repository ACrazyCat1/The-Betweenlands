package thebetweenlands.common.registries;
import thebetweenlands.common.tile.TileEntityGeckoCage;
import thebetweenlands.common.tile.TileEntityWisp;
import thebetweenlands.common.tile.TileEntityStation;
import com.mojang.serialization.MapCodec;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import thebetweenlands.common.block.plant.HangingPlantBlock;
import thebetweenlands.common.block.terrain.BlockHanger;
import thebetweenlands.common.tile.TileEntityLootVessel;
import thebetweenlands.common.tile.TileEntityOfferingTable;
import thebetweenlands.common.tile.TileEntityWeedwoodChest;
import thebetweenlands.common.world.gen.BetweenlandsDebugLevelSource;
import thebetweenlands.common.world.gen.biome.decorator.BiomeDecoratorBetweenlands;
import thebetweenlands.common.world.gen.feature.MapGenRavineBetweenlands;
import thebetweenlands.common.world.gen.feature.WorldGenCaveGrass;
import thebetweenlands.common.world.gen.feature.WorldGenCaveHangers;
import thebetweenlands.common.world.gen.feature.WorldGenCaveMoss;
import thebetweenlands.common.world.gen.feature.WorldGenPlantCluster;
import thebetweenlands.common.world.gen.feature.structure.RuinFeatures;
import thebetweenlands.common.world.gen.feature.tree.GiantTreeStructure;
import thebetweenlands.worldgen.BetweenlandsCaveCarver;
import thebetweenlands.worldgen.TerrainDensity;

public final class WorldgenRegistry {
    private WorldgenRegistry() {
    }

    @FunctionalInterface
    public interface Registrar<T> {
        void register(String name, Supplier<? extends T> factory);
    }

    public interface RegistryRegistrar {
        <T> void register(Registry<T> registry, Consumer<Registrar<T>> entries);
    }

    static void preInit(Registrar<MapCodec<? extends ChunkGenerator>> chunkGenerators) {
        chunkGenerators.register(BetweenlandsDebugLevelSource.ID.getPath(), () -> BetweenlandsDebugLevelSource.CODEC);
    }

    static void init(RegistryRegistrar registrar) {
        registrar.register(BuiltInRegistries.DENSITY_FUNCTION_TYPE, WorldgenRegistry::registerDensityFunctions);
        registrar.register(BuiltInRegistries.CARVER, WorldgenRegistry::registerCarvers);
        registrar.register(BuiltInRegistries.FEATURE, WorldgenRegistry::registerFeatures);
        registrar.register(BuiltInRegistries.STRUCTURE_TYPE, WorldgenRegistry::registerStructures);
        registrar.register(BuiltInRegistries.STRUCTURE_PIECE, WorldgenRegistry::registerStructurePieces);
        registrar.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, WorldgenRegistry::registerBlockEntities);
    }

    public static Block block(String name) {
        return BuiltInRegistries.BLOCK.getOptional(BlockRegistry.id(name)).orElseThrow(
                () -> new IllegalStateException("Missing Betweenlands worldgen block " + name));
    }

    public static void registerDensityFunctions(Registrar<MapCodec<? extends DensityFunction>> types) {
        types.register("terrain", () -> TerrainDensity.CODEC);
    }

    public static void registerCarvers(Registrar<WorldCarver<?>> carvers) {
        carvers.register("caves", () -> new BetweenlandsCaveCarver(() -> block("swamp_water"),
                () -> block("coarse_swamp_dirt")));
        carvers.register("ravines", () -> new MapGenRavineBetweenlands(() -> block("swamp_water")));
    }

    public static void registerFeatures(Registrar<Feature<?>> features) {
        features.register("decorate_ores", () -> new BiomeDecoratorBetweenlands(BiomeDecoratorBetweenlands.Pass.ORES));
        features.register("decorate_underground", () -> new BiomeDecoratorBetweenlands(BiomeDecoratorBetweenlands.Pass.UNDERGROUND));
        features.register("decorate_surface", () -> new BiomeDecoratorBetweenlands(BiomeDecoratorBetweenlands.Pass.SURFACE));
        features.register("plant_cluster", WorldGenPlantCluster::new);
        features.register("cave_grass", () -> new WorldGenCaveGrass(() -> block("cave_grass")));
        features.register("cave_moss", () -> new WorldGenCaveMoss(() -> (HangingPlantBlock) block("cave_moss")));
        features.register("cave_hangers", () -> new WorldGenCaveHangers(() -> (BlockHanger) block("hanger")));
        RuinFeatures.register(features);
    }

    public static void registerStructures(Registrar<StructureType<?>> structures) {
        structures.register("giant_tree", () -> GiantTreeStructure.TYPE);
    }

    public static void registerStructurePieces(Registrar<StructurePieceType> pieces) {
        pieces.register("giant_tree", () -> GiantTreeStructure.PIECE);
    }

    public static void registerBlockEntities(Registrar<BlockEntityType<?>> blockEntities) {
        blockEntities.register("station", () -> BlockEntityType.Builder.of(TileEntityStation::new,
                block("weedwood_workbench"), block("druid_altar"), block("sulfur_furnace"), block("sulfur_furnace_dual"),
                block("sulfur_furnace_active"), block("sulfur_furnace_dual_active"), block("animator"), block("purifier"),
                block("mortar"), block("smoking_rack"), block("censer"), block("crab_pot_filter"), block("fishing_tackle_box"),
                block("fish_trimming_table"), block("weedwood_barrel"), block("syrmorite_barrel")).build(null));
        blockEntities.register("wisp", () -> BlockEntityType.Builder.of(TileEntityWisp::new, block("wisp")).build(null));
        blockEntities.register("gecko_cage", () -> BlockEntityType.Builder.of(TileEntityGeckoCage::new, block("gecko_cage")).build(null));
        blockEntities.register("present", () -> BlockEntityType.Builder.of(TileEntityLootVessel::present, block("present")).build(null));
        blockEntities.register("loot_vessel", () -> BlockEntityType.Builder.of(TileEntityLootVessel::new,
                block("loot_pot"), block("loot_urn"), block("mud_loot_pot"), block("tar_loot_pot"),
                block("mud_brick_alcove")).build(null));
        blockEntities.register("offering_table", () -> BlockEntityType.Builder.of(TileEntityOfferingTable::new,
                block("offering_table")).build(null));
        blockEntities.register("weedwood_chest", () -> BlockEntityType.Builder.of(TileEntityWeedwoodChest::new,
                block("weedwood_chest")).build(null));
    }
}

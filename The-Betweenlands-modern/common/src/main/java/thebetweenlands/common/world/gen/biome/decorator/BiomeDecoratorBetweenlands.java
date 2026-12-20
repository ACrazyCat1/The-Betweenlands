package thebetweenlands.common.world.gen.biome.decorator;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.world.gen.feature.OreGens;
import thebetweenlands.common.world.gen.feature.structure.LegacyStructureSites;

public final class BiomeDecoratorBetweenlands extends Feature<NoneFeatureConfiguration> {
    public enum Pass { ORES, UNDERGROUND, SURFACE }

    private static final ConcurrentHashMap<String, BlockState> STATES = new ConcurrentHashMap<>();
    private final Pass pass;

    public BiomeDecoratorBetweenlands(Pass pass) {
        super(NoneFeatureConfiguration.CODEC);
        this.pass = pass;
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        var world = context.level();
        var chunk = new ChunkPos(context.origin());
        var random = context.random();
        String biome;
        if (world instanceof WorldGenRegion region) {
            chunk = region.getCenter();
            var biomes = region.getBiomeManager().withDifferentSource(region::getUncachedNoiseBiome);
            biome = LegacyStructureSites.populationBiome(biomes, chunk);
            if (biome.isEmpty()) return false;
            random = LegacyStructureSites.random(region.getSeed(), chunk, pass.name().toLowerCase(java.util.Locale.ROOT));
        } else {
            biome = world.getBiome(context.origin()).unwrapKey().map(key -> key.location().getPath()).orElse("");
        }
        var decorator = new DecoratorPositionProvider(world, chunk, random);
        return switch (pass) {
            case ORES -> OreGens.generateOres(decorator);
            case UNDERGROUND -> decorator.generate(1, () -> CaveBiomeDecorator.populateCaves(decorator))
                    | decorator.generate(2, () -> DecorationHelper.generateStagnantWaterPool(decorator));
            case SURFACE -> SurfaceBiomeDecorator.decorate(decorator, biome);
        };
    }

    public static BlockState state(String path) {
        return STATES.computeIfAbsent(path, name -> {
            var id = BlockRegistry.id(name);
            return BuiltInRegistries.BLOCK.getOptional(id)
                    .orElseThrow(() -> new IllegalArgumentException("Unknown decoration block " + id)).defaultBlockState();
        });
    }
}

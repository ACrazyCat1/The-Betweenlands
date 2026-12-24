package thebetweenlands.worldgen;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.chunk.CarvingMask;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.Aquifer;
import net.minecraft.world.level.levelgen.carver.CarverConfiguration;
import net.minecraft.world.level.levelgen.carver.CarvingContext;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import thebetweenlands.common.registries.BlockRegistry;

public final class BetweenlandsCaveCarver extends WorldCarver<CarverConfiguration> {
    private static final Map<ResourceKey<Biome>, TerrainBiome> BIOMES = Stream.of(TerrainBiome.ALL)
            .collect(Collectors.toMap(b -> ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(
                    BlockRegistry.MOD_ID, b.name().toLowerCase(Locale.ROOT))), Function.identity()));
    private final Supplier<? extends Block> water, coarseDirt;

    public BetweenlandsCaveCarver(Supplier<? extends Block> water, Supplier<? extends Block> coarseDirt) {
        super(CarverConfiguration.CODEC.codec());
        this.water = water;
        this.coarseDirt = coarseDirt;
    }

    @Override
    public boolean isStartChunk(CarverConfiguration config, RandomSource random) {
        return random.nextFloat() < config.probability;
    }

    @Override
    public boolean carve(CarvingContext context, CarverConfiguration config, ChunkAccess chunk,
            Function<BlockPos, Holder<Biome>> biomes, RandomSource random, Aquifer aquifer,
            ChunkPos origin, CarvingMask mask) {
        // Vanilla visits a 17x17 neighborhood for tunnels. Our field only writes the target chunk.
        if (!origin.equals(chunk.getPos())) return false;
        var noise = TerrainDensity.seedNoise(context.randomState());
        var terrain = TerrainDensity.SAMPLERS.getUnchecked(noise);
        return terrain.caves.generate(chunk, mask, config.replaceable, terrain.biomeWeights(origin),
                pos -> BIOMES.get(biomes.apply(pos).unwrapKey().orElseThrow()),
                water.get().defaultBlockState(), coarseDirt.get().defaultBlockState());
    }
}

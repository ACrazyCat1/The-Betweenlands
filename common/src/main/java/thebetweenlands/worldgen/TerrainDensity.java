package thebetweenlands.worldgen;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.KeyDispatchDataCodec;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.synth.NormalNoise;
import thebetweenlands.common.registries.BlockRegistry;

/** Shares the same seeded layer map between the climate sampler and chunk density grid. */
public final class TerrainDensity implements DensityFunction.SimpleFunction {
    private static final ResourceKey<NormalNoise.NoiseParameters> SEED_NOISE = ResourceKey.create(
            Registries.NOISE, BlockRegistry.id("terrain_seed"));
    public static final MapCodec<TerrainDensity> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            NoiseHolder.CODEC.fieldOf("seed_noise").forGetter(d -> d.seedNoise),
            Codec.BOOL.fieldOf("biomes").forGetter(d -> d.biomes)
    ).apply(instance, TerrainDensity::new));
    private static final KeyDispatchDataCodec<TerrainDensity> KEY = KeyDispatchDataCodec.of(CODEC);

    // RandomState supplies one noise instance per world. Do not retain unloaded worlds.
    static final LoadingCache<NormalNoise, TerrainSampler> SAMPLERS = CacheBuilder.newBuilder()
            .weakKeys().build(new CacheLoader<>() {
                @Override
                public TerrainSampler load(NormalNoise noise) {
                    return new TerrainSampler(generationSeed(noise));
                }
            });

    static NormalNoise seedNoise(RandomState randomState) {
        return randomState.getOrCreateNoise(SEED_NOISE);
    }

    private static long generationSeed(NormalNoise noise) {
        return Double.doubleToLongBits(noise.getValue(0, 0, 0));
    }

    public static long generationSeed(RandomState randomState) {
        return generationSeed(seedNoise(randomState));
    }

    private final NoiseHolder seedNoise;
    private final boolean biomes;
    private final TerrainSampler sampler;

    private TerrainDensity(NoiseHolder seedNoise, boolean biomes) {
        this.seedNoise = seedNoise;
        this.biomes = biomes;
        sampler = seedNoise.noise() == null ? null : SAMPLERS.getUnchecked(seedNoise.noise());
    }

    @Override
    public DensityFunction mapAll(Visitor visitor) {
        return visitor.apply(new TerrainDensity(visitor.visitNoise(seedNoise), biomes));
    }

    @Override
    public double compute(FunctionContext point) {
        if (sampler == null) throw new IllegalStateException("Terrain noise has not been seeded");
        int x = point.blockX() >> 2;
        int z = point.blockZ() >> 2;
        if (biomes) return sampler.biome(x, z).ordinal() / 10.0;
        return sampler.density(x, point.blockY(), z);
    }

    @Override public double minValue() { return -1; }
    @Override public double maxValue() { return 1; }
    @Override public KeyDispatchDataCodec<TerrainDensity> codec() { return KEY; }
}

package thebetweenlands.worldgen;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import java.util.List;
import thebetweenlands.common.world.gen.feature.MapGenCavesBetweenlands;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.synth.ImprovedNoise;
import net.minecraft.world.level.levelgen.synth.PerlinSimplexNoise;

final class TerrainSampler {
    // Quart coordinates. Include the original 11x11 neighborhood across tile edges.
    private static final int SIZE = 64, BORDER = 5, STRIDE = SIZE + 2 * BORDER;
    private static final double SCALE = 684.412F * 8;
    private final LoadingCache<Long, int[]> tiles;
    private final ImprovedNoise[] lower, upper, selector, depth;
    private final PerlinSimplexNoise land, rivers, fuzz;

    final MapGenCavesBetweenlands caves;

    TerrainSampler(long seed) {
        caves = new MapGenCavesBetweenlands(seed);
        tiles = CacheBuilder.newBuilder().maximumSize(256).build(new CacheLoader<>() {
            @Override
            public int[] load(Long key) {
                int x = ChunkPos.getX(key) * SIZE - BORDER;
                int z = ChunkPos.getZ(key) * SIZE - BORDER;
                return BiomeLayers.create(seed).getInts(x, z, STRIDE, STRIDE);
            }
        });
        var random = new LegacyRandomSource(seed);
        lower = octaves(random, 16);
        upper = octaves(random, 16);
        selector = octaves(random, 8);
        // Preserve the surface and scale generator slots before the depth generator.
        octaves(random, 4 + 10);
        depth = octaves(random, 16);
        var features = new LegacyRandomSource(seed);
        land = new PerlinSimplexNoise(features, List.of(-3, -2, -1, 0));
        var channelRandom = new LegacyRandomSource(seed);
        octaves(channelRandom, 4);
        rivers = new PerlinSimplexNoise(channelRandom, List.of(-1, 0));
        fuzz = new PerlinSimplexNoise(features, List.of(-7, -6, -5, -4, -3, -2, -1, 0));
    }

    private static ImprovedNoise[] octaves(LegacyRandomSource random, int count) {
        var result = new ImprovedNoise[count];
        for (int i = 0; i < count; i++) result[i] = new ImprovedNoise(random);
        return result;
    }

    private static double noise(ImprovedNoise[] octaves, double x, double y, double z) {
        double sum = 0, scale = 1;
        for (var octave : octaves) {
            sum += octave.noise(x * scale % 16777216, y * scale, z * scale % 16777216) / scale;
            scale *= 0.5;
        }
        return sum;
    }

    private int[] tile(int x, int z) {
        return tiles.getUnchecked(ChunkPos.asLong(Math.floorDiv(x, SIZE), Math.floorDiv(z, SIZE)));
    }

    private static int index(int x, int z) {
        return Math.floorMod(x, SIZE) + BORDER + (Math.floorMod(z, SIZE) + BORDER) * STRIDE;
    }

    TerrainBiome biome(int x, int z) {
        return TerrainBiome.ALL[tile(x, z)[index(x, z)]];
    }

    // Same 11x11 biome boundary calculation used by the terrain grid.
    private static double edgeWeight(int[] ids, int center) {
        int nearest = 50;
        for (int dx = -5; dx <= 5; dx++) {
            for (int dz = -5; dz <= 5; dz++) {
                if (ids[center + dx + dz * STRIDE] != ids[center]) {
                    nearest = Math.min(nearest, dx * dx + dz * dz);
                }
            }
        }
        return Math.max(0, (nearest - 2) / 46.0);
    }

    float[] biomeWeights(ChunkPos chunk) {
        float[] grid = new float[25];
        for (int x = 0; x < 5; x++) {
            for (int z = 0; z < 5; z++) {
                int qx = chunk.x * 4 + x, qz = chunk.z * 4 + z;
                grid[x * 5 + z] = (float) edgeWeight(tile(qx, qz), index(qx, qz));
            }
        }
        float[] weights = new float[256];
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                int i = x / 4 * 5 + z / 4;
                float fx = x % 4 / 4F, fz = z % 4 / 4F;
                weights[x * 16 + z] = Mth.lerp(fz, Mth.lerp(fx, grid[i], grid[i + 5]),
                        Mth.lerp(fx, grid[i + 1], grid[i + 6]));
            }
        }
        return weights;
    }

    // ChunkGeneratorBetweenlands.generateHeightmap. Minecraft interpolates these
    // density samples over 4x8x4 cells, matching the legacy chunk primer.
    double density(int x, int y, int z) {
        if (y < 88 || y > 152) return (120 - y) / 256.0;
        int[] ids = tile(x, z);
        int origin = index(x, z);
        TerrainBiome center = TerrainBiome.ALL[ids[origin]];
        double height = 0, variation = 0, total = 0;
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                var neighbor = TerrainBiome.ALL[ids[origin + dx + dz * STRIDE]];
                int distance = dx * dx + dz * dz;
                double weight = 10 / Math.sqrt(distance + 0.2);
                if (neighbor.height > center.height) weight *= 0.5;
                height += neighbor.height * weight;
                variation += neighbor.variation * weight;
                total += weight;
            }
        }
        height /= total;
        variation /= total;
        double shift = noise(depth, x * 200.0, 10, z * 200.0) / 8000;
        shift = (shift < 0 ? -shift * 0.3 : shift) * 3 - 2;
        shift = shift < 0 ? Math.max(-1, shift / 2) / 2.8 : Math.min(1, shift) / 8;
        height += shift * variation / 256;
        double sx = x * SCALE, sy = y * SCALE / 8, sz = z * SCALE;
        double mix = noise(selector, sx / 80, sy / 160, sz / 80) / 127;
        double limit = Mth.clampedLerp(noise(lower, sx, sy, sz), noise(upper, sx, sy, sz), mix);
        height += limit * variation / 32767;
        double edge = edgeWeight(ids, origin);
        return (shape(center, x * 4, z * 4, height, edge) - y) / 256;
    }

    private double shape(TerrainBiome biome, int x, int z, double base, double edge) {
        // The old biome decorators filled columns after interpolation. Here their
        // profiles are blended into the density grid before surface replacement.
        double depth = 120 - base;
        double distance = edge * 34;
        return switch (biome) {
            case SWAMPLANDS, SLUDGE_PLAINS -> {
                int offset = biome == TerrainBiome.SWAMPLANDS ? 8 : 5;
                double hill = Math.ceil(Math.abs(land.getValue(x * 0.06, z * 0.06, true)
                        * (0.55 * 15 / 18) * (depth + offset)));
                double river = 25 * Math.pow(Math.abs(rivers.getValue(x * 0.032, z * 0.032, true)
                        * 0.55 * 3 * 4), 5);
                double threshold = 6 * (hill + 2);
                double channel = Math.max(0, 1 - river / threshold);
                double target = 120 + hill - channel * (hill + (threshold - river) / 16);
                yield Mth.lerp(Math.min(1, distance / 5), base, Math.max(base, target));
            }
            case DEEP_WATERS -> {
                double relief = land.getValue(x * 0.05, z * 0.05, true) * 0.55 * 15 / 12;
                yield Mth.lerp(edge, base, Math.max(base, 118 - depth / 2.5 + relief * depth));
            }
            case COARSE_ISLANDS, RAISED_ISLES -> {
                double weight = Mth.clamp((distance - 2) / 10, 0, 1);
                double island = land.getValue(x * 0.048, z * 0.048, true) * 0.55 * 15 / 0.9 * weight + 2.1;
                if (island <= 0) yield 121 + Math.ceil(-island);
                yield Mth.lerp(weight, base, 120 - depth / 3.5);
            }
            case MARSH_0, MARSH_1 -> {
                double scale = biome == TerrainBiome.MARSH_0 ? 0.16 : 0.5;
                double fine = biome == TerrainBiome.MARSH_0 ? 10.5 : 100.5;
                double island = 15 * land.getValue(x * scale, z * scale, true)
                        + 255 * fuzz.getValue(x * fine, z * fine, true);
                yield island * 0.55 / 1.4 * Math.pow(Math.min(1, distance / 5), 4) + 1.8 <= 0
                        ? Math.max(121, base) : base;
            }
            default -> base;
        };
    }
}

package thebetweenlands.common.world.gen.feature.structure;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.levelgen.Heightmap;
import thebetweenlands.common.registries.BlockRegistry;

/** Coordinates and attempt counts from the 1.12 Betweenlands biome decorators. */
public final class LegacyStructureSites {
    enum Site {
        SMALL_RUINS, SHACK, UNDERWATER_RUINS, UNDERGROUND_RUINS, TAR_POOL, TOWER, SMALL_DUNGEON,
        IDOL, NEST, FORTRESS, CAVE_SPAWNER, DRUID_CIRCLE, SPIRIT_TREE, SLUDGE_TOWER
    }

    private LegacyStructureSites() {}

    public static int attempts(float frequency, RandomSource random) {
        int guaranteed = Mth.floor(frequency);
        return guaranteed + (random.nextFloat() <= frequency - guaranteed ? 1 : 0);
    }

    public static RandomSource random(long seed, ChunkPos chunk, String feature) {
        var population = RandomSource.create(seed);
        long seedX = population.nextLong() / 2L * 2L + 1L;
        long seedZ = population.nextLong() / 2L * 2L + 1L;
        long chunkSeed = ((long) chunk.x * seedX + (long) chunk.z * seedZ) ^ seed;
        // Other 1.12 decorators are still being ported. Give each structure a stable stream.
        return RandomSource.create(chunkSeed ^ (long) feature.hashCode() * 31L);
    }

    public static String populationBiome(BiomeManager biomes, ChunkPos chunk) {
        var biome = biomes.getBiome(new BlockPos(chunk.getBlockX(16), 0, chunk.getBlockZ(16)));
        return biome.unwrapKey().map(key -> {
            var id = key.location();
            return id.getNamespace().equals(BlockRegistry.MOD_ID) ? id.getPath() : "";
        }).orElse("");
    }

    static float frequency(Site site, String biome) {
        if (biome.isEmpty()) return 0;
        return switch (site) {
            case SMALL_RUINS -> isMarsh(biome) ? 2.2F : 0;
            case SHACK -> isSludge(biome) ? 5 : 0;
            case UNDERWATER_RUINS -> biome.equals("patchy_islands") || biome.equals("deep_waters") ? 0.3F : 0;
            case UNDERGROUND_RUINS -> 200;
            case TAR_POOL, CAVE_SPAWNER -> 1;
            case TOWER -> biome.equals("coarse_islands") || biome.equals("raised_isles") ? 0.8F : 0;
            case SMALL_DUNGEON -> isMarsh(biome) ? 0.2F : isSludge(biome) ? 0.25F : 0;
            case IDOL -> biome.equals("patchy_islands") ? 0.3F : 0;
            case NEST -> biome.equals("raised_isles") ? 0.15F : 0;
            case FORTRESS -> isMarsh(biome) ? 0.05F : 0;
            case SPIRIT_TREE -> biome.equals("swamplands_clearing") ? 1 : 0;
            case SLUDGE_TOWER -> biome.equals("sludge_plains_clearing") ? 1 : 0;
            case DRUID_CIRCLE -> 0;
        };
    }

    static boolean isMarsh(String biome) {
        return biome.equals("marsh_0") || biome.equals("marsh_1");
    }

    private static boolean isSludge(String biome) {
        return biome.equals("sludge_plains") || biome.equals("sludge_plains_clearing");
    }

    static BlockPos candidate(Site site, ChunkPos chunk, int surface, int seaGround, RandomSource random) {
        int padding = switch (site) {
            case SHACK, UNDERGROUND_RUINS, TAR_POOL, TOWER -> 10;
            case CAVE_SPAWNER -> 13;
            case FORTRESS -> 1;
            case NEST -> 6;
            default -> 8;
        };
        int x = chunk.getBlockX(padding + random.nextInt(32 - padding * 2));
        int y = switch (site) {
            case UNDERGROUND_RUINS -> 15 + random.nextInt(20);
            case CAVE_SPAWNER, TAR_POOL -> random.nextInt(90);
            case TOWER -> seaGround + random.nextInt(16) - 8;
            default -> surface + random.nextInt(16) - 8;
        };
        int z = chunk.getBlockZ(padding + random.nextInt(32 - padding * 2));
        return new BlockPos(x, y, z);
    }

    static int surface(WorldGenRegion region, int x, int z) {
        var origin = region.getCenter();
        var chunk = new ChunkPos(new BlockPos(x, 0, z));
        if (origin.getChessboardDistance(chunk) <= 1) {
            return region.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z);
        }
        var chunks = region.getLevel().getChunkSource();
        return chunks.getGenerator().getBaseHeight(x, z, Heightmap.Types.WORLD_SURFACE_WG, region, chunks.randomState());
    }

    static int seaGround(StructurePlacement world, ChunkPos chunk, int surface) {
        int y = surface;
        if (y <= 120) {
            var origin = new BlockPos(chunk.getMinBlockX(), y, chunk.getMinBlockZ());
            while (y > 0 && !world.getBlockState(origin.atY(y)).getFluidState().isEmpty()) y--;
        }
        return y;
    }

    static ResourceKey<net.minecraft.world.level.biome.Biome> biome(String path) {
        return ResourceKey.create(Registries.BIOME, BlockRegistry.id(path));
    }
}

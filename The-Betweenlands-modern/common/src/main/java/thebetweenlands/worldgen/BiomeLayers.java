package thebetweenlands.worldgen;
import static thebetweenlands.worldgen.GenLayerZoomIncrement.magnify;
import static thebetweenlands.worldgen.TerrainBiome.*;

final class BiomeLayers extends GenLayer {
    private BiomeLayers() {
        super(100);
    }

    @Override
    int[] getInts(int x, int z, int width, int height) {
        int[] ids = new int[width * height];
        for (int dz = 0; dz < height; dz++) {
            for (int dx = 0; dx < width; dx++) {
                initChunkSeed(x + dx, z + dz);
                int roll = nextInt(TOTAL);
                for (TerrainBiome biome : ALL) {
                    if ((roll -= biome.weight) < 0) {
                        ids[dx + dz * width] = biome.ordinal();
                        break;
                    }
                }
            }
        }
        return ids;
    }

    // GenLayerBetweenlands.initializeAllBiomeGenerators, default biome size 4.
    static GenLayer create(long seed) {
        int swamp = SWAMPLANDS_CLEARING.ordinal();
        int sludge = SLUDGE_PLAINS_CLEARING.ordinal();
        GenLayer base = magnify(2000, new BiomeLayers(), false, 2);
        GenLayer a = new GenLayerSurrounded(102, base, SWAMPLANDS.ordinal(), swamp, 1, 1);
        a = GenLayerThinMask.thin(105, new GenLayerMask(a, swamp, swamp), swamp, 3, 0.25f, 10);
        base = magnify(2345, base, false, 1);
        a = magnify(2345, a, true, 1);
        GenLayer b = new GenLayerSurrounded(351, base, SLUDGE_PLAINS.ordinal(), sludge, 2, 1);
        b = GenLayerThinMask.thin(214, new GenLayerMask(b, sludge, sludge), sludge, 4, 0.15f, 20);
        base = magnify(2345, base, false, 3);
        a = new GenLayerCircleMask(103, magnify(2345, a, true, 3), swamp, 10);
        b = new GenLayerCircleMask(103, magnify(2345, b, true, 1), sludge, 3);
        b = magnify(2542, b, false, 2);
        GenLayer result = new GenLayerMixMask(new GenLayerMixMask(base, a), b);
        result.initWorldGenSeed(seed);
        return result;
    }
}

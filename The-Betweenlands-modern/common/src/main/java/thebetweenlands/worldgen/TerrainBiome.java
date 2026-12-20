package thebetweenlands.worldgen;
import java.util.Arrays;

// Order matches the continentalness points in dimension/betweenlands.json.
public enum TerrainBiome {
    PATCHY_ISLANDS(20, 118.75, 4.75),
    SWAMPLANDS(25, 118, 1),
    DEEP_WATERS(12, 108, 5),
    COARSE_ISLANDS(16, 115, 4),
    RAISED_ISLES(16, 115, 4),
    SLUDGE_PLAINS(5, 115, 3),
    MARSH_0(10, 119, 1.1),
    MARSH_1(4, 119, 1.1),
    SWAMPLANDS_CLEARING(0, 122, 1),
    SLUDGE_PLAINS_CLEARING(0, 124, 0.5);

    static final TerrainBiome[] ALL = values();
    static final int TOTAL = Arrays.stream(ALL).mapToInt(b -> b.weight).sum();
    final int weight;
    public final double height, variation;

    TerrainBiome(int weight, double height, double variation) {
        this.weight = weight;
        this.height = height;
        this.variation = variation;
    }
}

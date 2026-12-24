package thebetweenlands.common.world.gen.feature;
import java.util.function.Function;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderSet;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.CarvingMask;
import net.minecraft.world.level.chunk.ChunkAccess;
import thebetweenlands.util.OpenSimplexNoise;
import thebetweenlands.worldgen.TerrainBiome;

public final class MapGenCavesBetweenlands {
    private static final int CHUNK_SIZE = 16;

    private static final double XZ_CAVE_SCALE = 0.08;

    private static final double Y_CAVE_SCALE = 0.15;

    private static final double XZ_FORM_SCALE = 0.5;

    private static final double Y_FORM_SCALE = 0.3;

    private static final double FORM_SCALE = 0.4;

    private static final double XZ_BREAK_SCALE = 0.05;

    private static final double BREAK_SCALE = 0.85;

    private static final double BASE_LIMIT = -0.3;

    private static final int LOWER_BOUND = 10;

    private static final int UPPER_BOUND = 20;

    private static final double SHOULDNT_BREAK = 3.5;

    static final int CAVE_WATER_HEIGHT = 15;

    private final OpenSimplexNoise cave;

    private final OpenSimplexNoise seaLevelBreak;

    private final FractalOpenSimplexNoise form;

    public MapGenCavesBetweenlands(long seed) {
        cave = new OpenSimplexNoise(seed);
        seaLevelBreak = new OpenSimplexNoise(seed + 1);
        form = new FractalOpenSimplexNoise(seed + 2, 4, 0.1);
    }

    public boolean generate(ChunkAccess chunk, CarvingMask mask, HolderSet<Block> replaceable,
            float[] biomeWeights, Function<BlockPos, TerrainBiome> biomes, BlockState water, BlockState coarseDirt) {
        int cx = chunk.getPos().getMinBlockX();
        int cz = chunk.getPos().getMinBlockZ();
        // Local scratch storage allows one seeded generator to handle concurrent chunks.
        double[] noiseField = new double[9 * 9 * 129];
        for (int x = 0; x < 9; x++) {
            for (int z = 0; z < 9; z++) {
                for (int y = 1; y <= 128; y++) {
                    noiseField[(x * 9 + z) * 129 + y] = sampleNoise(cx + x * 2, y, cz + z * 2);
                }
            }
        }

        var pos = new BlockPos.MutableBlockPos();
        boolean changed = false;
        for (int x = 0; x < CHUNK_SIZE; x++) {
            for (int z = 0; z < CHUNK_SIZE; z++) {
                int bx = cx + x, bz = cz + z;
                TerrainBiome biome = biomes.apply(pos.set(bx, 0, bz));
                if (biome == null) continue;
                int level = (int) (biome.height - biome.variation);
                while (level <= (int) (biome.height + biome.variation)) {
                    BlockState state = chunk.getBlockState(pos.set(bx, level, bz));
                    if (state.isAir() || !state.getFluidState().isEmpty()) break;
                    level++;
                }

                // All original biomes except Swamplands suppress surface openings.
                double shouldntBreak = biome == TerrainBiome.SWAMPLANDS
                        ? (1 - biomeWeights[x * 16 + z]) * SHOULDNT_BREAK : SHOULDNT_BREAK;
                double seaBreak = seaLevelBreak.eval(bx * XZ_BREAK_SCALE, bz * XZ_BREAK_SCALE);
                double barrier = (shouldntBreak + Mth.clamp((seaBreak + 1) / 2, 0, 1)) * BREAK_SCALE;
                int column = ((x / 2) * 9 + z / 2) * 129;
                double fx = (x & 1) * 0.5, fz = (z & 1) * 0.5;
                for (int y = 0; y < 128; y++) {
                    // The legacy single vertical step evaluates the upper sample at y + 1.
                    int i = column + y + 1;
                    double noise = Mth.lerp2(fx, fz, noiseField[i], noiseField[i + 9 * 129],
                            noiseField[i + 129], noiseField[i + 10 * 129]);
                    double limit = y <= LOWER_BOUND ? (BASE_LIMIT + 1) / LOWER_BOUND * y - 1 : BASE_LIMIT;
                    int surfaceDist = level - y;
                    if (surfaceDist <= UPPER_BOUND) {
                        noise += barrier * (1 - surfaceDist / (float) UPPER_BOUND);
                    }
                    if (noise >= limit + 0.25) continue;
                    BlockState state = chunk.getBlockState(pos.set(bx, y, bz));
                    if (!state.is(replaceable)) continue;
                    if (state.is(water.getBlock()) && noise > limit) {
                        chunk.setBlockState(pos, coarseDirt, false);
                    } else if (noise < limit) {
                        chunk.setBlockState(pos, y > CAVE_WATER_HEIGHT ? Blocks.AIR.defaultBlockState() : water, false);
                        mask.set(x, y, z);
                    } else {
                        continue;
                    }
                    changed = true;
                }
            }
        }
        return changed;
    }

    private double sampleNoise(int x, int y, int z) {
        return cave.eval(x * XZ_CAVE_SCALE, y * Y_CAVE_SCALE, z * XZ_CAVE_SCALE)
                + form.eval(x * XZ_FORM_SCALE, y * Y_FORM_SCALE, z * XZ_FORM_SCALE) * FORM_SCALE;
    }
}

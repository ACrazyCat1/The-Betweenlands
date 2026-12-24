package thebetweenlands.common.world.gen.biome.decorator;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.world.gen.feature.structure.LegacyStructureSites;

public final class DecoratorPositionProvider {
    public static final int LAYER_HEIGHT = 120;
    public static final int CAVE_START = 110;
    public static final int PITSTONE_HEIGHT = 45;
    public static final int CAVE_WATER_HEIGHT = 15;

    private final WorldGenLevel world;
    private final ChunkPos chunk;
    private final RandomSource random;
    private final int surfaceY;
    private final int seaGroundY;

    DecoratorPositionProvider(WorldGenLevel world, ChunkPos chunk, RandomSource random) {
        this.world = world;
        this.chunk = chunk;
        this.random = random;
        this.surfaceY = height(chunk.getMinBlockX(), chunk.getMinBlockZ());
        int y = surfaceY;
        var origin = chunk.getWorldPosition();
        if (y <= LAYER_HEIGHT + 1 && !world.getFluidState(origin.atY(y - 1)).isEmpty()) {
            do {
                y--;
            } while (y > 0 && !world.getFluidState(origin.atY(y)).isEmpty());
        }
        this.seaGroundY = y;
    }

    public WorldGenLevel world() {
        return world;
    }

    public RandomSource random() {
        return random;
    }

    public ChunkPos chunk() {
        return chunk;
    }

    public int height(int x, int z) {
        return world.getHeight(world instanceof WorldGenRegion ? Heightmap.Types.WORLD_SURFACE_WG
                : Heightmap.Types.WORLD_SURFACE, x, z);
    }

    public int randomX(int padding) {
        return chunk.getBlockX(padding + random.nextInt(32 - padding * 2));
    }

    public int randomZ(int padding) {
        return chunk.getBlockZ(padding + random.nextInt(32 - padding * 2));
    }

    public BlockPos randomPos(int padding, boolean seaGround) {
        return new BlockPos(randomX(padding), (seaGround ? seaGroundY : surfaceY) + random.nextInt(16) - 8, randomZ(padding));
    }

    public BlockPos randomPos(int padding, int minY, int maxY) {
        return new BlockPos(randomX(padding), minY + random.nextInt(maxY - minY), randomZ(padding));
    }

    public BlockPos findClusterGround(BlockPos pos) {
        while (pos.getY() > 0) {
            var block = world.getBlockState(pos);
            if (!block.isAir() && !block.is(BlockTags.LEAVES)) break;
            pos = pos.below();
        }
        return pos;
    }

    public boolean canWrite(BlockPos pos) {
        if (world.isOutsideBuildHeight(pos)) return false;
        if (world instanceof WorldGenRegion region) return region.getCenter().getChessboardDistance(new ChunkPos(pos)) <= 1;
        return world.hasChunkAt(pos);
    }

    public boolean setBlock(BlockPos pos, BlockState state) {
        return canWrite(pos) && world.setBlock(pos, state, 2 | 16);
    }

    boolean generate(float frequency, java.util.function.BooleanSupplier generator) {
        boolean generated = false;
        int count = LegacyStructureSites.attempts(frequency, random);
        for (int i = 0; i < count; i++) generated |= generator.getAsBoolean();
        return generated;
    }
}

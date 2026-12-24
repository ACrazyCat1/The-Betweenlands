package thebetweenlands.common.world.gen.feature.tree;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.block.terrain.BetweenlandsLeavesBlock;
import thebetweenlands.common.block.terrain.RubberLogBlock;
import thebetweenlands.common.registries.BlockRegistry;

public final class RubberTree {
    private static final int CANOPY_RADIUS = 4;
    private static final Direction[] BRANCHES = {Direction.EAST, Direction.WEST, Direction.SOUTH, Direction.NORTH};

    private RubberTree() {
    }

    public static boolean grow(ServerLevel level, RandomSource random, BlockPos origin) {
        int height = random.nextInt(8) + 8;
        BlockPos min = origin.offset(-CANOPY_RADIUS, 2, -CANOPY_RADIUS);
        BlockPos max = origin.offset(CANOPY_RADIUS, height - 1, CANOPY_RADIUS);
        if (level.isOutsideBuildHeight(origin.above(height + CANOPY_RADIUS - 2)) || !level.hasChunksAt(min, max)) {
            return false;
        }
        for (BlockPos pos : BlockPos.betweenClosed(min, max)) {
            BlockState state = level.getBlockState(pos);
            if (!state.isAir() && !state.canBeReplaced()) {
                return false;
            }
        }
        RubberLogBlock rubberLog = (RubberLogBlock) BuiltInRegistries.BLOCK.get(BlockRegistry.id("log_rubber"));
        BlockState log = rubberLog.defaultBlockState().setValue(RubberLogBlock.NATURAL, true);
        BlockState leaves = BuiltInRegistries.BLOCK.get(BlockRegistry.id("leaves_rubber_tree")).defaultBlockState()
                .setValue(BetweenlandsLeavesBlock.CHECK_DECAY, false);

        for (int y = 0; y < height; y++) {
            BlockPos trunk = origin.above(y);
            level.setBlock(trunk, log, Block.UPDATE_CLIENTS);
            if (y == height - 2) {
                for (Direction direction : BRANCHES) {
                    level.setBlock(trunk.relative(direction), log, Block.UPDATE_CLIENTS);
                    level.setBlock(trunk.relative(direction, 2), log, Block.UPDATE_CLIENTS);
                    level.setBlock(trunk.above().relative(direction, 2), log, Block.UPDATE_CLIENTS);
                    level.setBlock(trunk.above().relative(direction, 3), log, Block.UPDATE_CLIENTS);
                }
            }
            if (y == height - 1) {
                placeCanopy(level, random, trunk, log, leaves);
            }
        }

        for (BlockPos pos : BlockPos.betweenClosed(origin.offset(-CANOPY_RADIUS - 1, -1, -CANOPY_RADIUS - 1),
                origin.offset(CANOPY_RADIUS + 1, height + CANOPY_RADIUS - 1, CANOPY_RADIUS + 1))) {
            if (level.hasChunkAt(pos)) {
                BlockState state = level.getBlockState(pos);
                if (state.is(rubberLog)) {
                    level.setBlock(pos, rubberLog.withConnections(state, level, pos), Block.UPDATE_CLIENTS);
                }
            }
        }
        return true;
    }

    private static void placeCanopy(ServerLevel level, RandomSource random, BlockPos origin, BlockState log, BlockState leaves) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int x = -CANOPY_RADIUS; x <= CANOPY_RADIUS; x++) {
            for (int z = -CANOPY_RADIUS; z <= CANOPY_RADIUS; z++) {
                for (int y = 0; y < CANOPY_RADIUS; y++) {
                    if (Math.round(Math.sqrt(x * x + z * z + y * y)) <= CANOPY_RADIUS
                            && !level.getBlockState(pos.setWithOffset(origin, x, y, z)).is(log.getBlock())
                            && random.nextInt(5) != 0) {
                        level.setBlock(pos, leaves, Block.UPDATE_CLIENTS);
                    }
                }
            }
        }
    }
}

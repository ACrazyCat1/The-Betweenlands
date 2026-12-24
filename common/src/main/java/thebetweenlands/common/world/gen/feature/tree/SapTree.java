package thebetweenlands.common.world.gen.feature.tree;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.block.terrain.BetweenlandsLeavesBlock;
import thebetweenlands.common.block.terrain.BetweenlandsLogBlock;
import thebetweenlands.common.block.terrain.BetweenlandsLogBlock.LogAxis;
import thebetweenlands.common.registries.BlockRegistry;

public final class SapTree {
    private static final int CLEARANCE_RADIUS = 6;
    private final BlockState trunk;
    private final BlockState leaves;

    private SapTree(BlockState trunk, BlockState leaves) {
        this.trunk = trunk;
        this.leaves = leaves;
    }

    public static boolean grow(ServerLevel level, RandomSource random, BlockPos origin) {
        int height = random.nextInt(3) + 16;
        BlockPos min = origin.offset(-CLEARANCE_RADIUS, 2, -CLEARANCE_RADIUS);
        BlockPos max = origin.offset(CLEARANCE_RADIUS, height - 1, CLEARANCE_RADIUS);
        if (level.isOutsideBuildHeight(origin.above(height)) || !level.hasChunksAt(min, max)) {
            return false;
        }
        for (BlockPos pos : BlockPos.betweenClosed(min, max)) {
            BlockState state = level.getBlockState(pos);
            if (!state.isAir() && !state.canBeReplaced()) {
                return false;
            }
        }

        BlockState trunk = BuiltInRegistries.BLOCK.get(BlockRegistry.id("log_sap")).defaultBlockState();
        BlockState leaves = BuiltInRegistries.BLOCK.get(BlockRegistry.id("leaves_sap_tree")).defaultBlockState()
                .setValue(BetweenlandsLeavesBlock.CHECK_DECAY, false);
        new SapTree(trunk, leaves).place(level, random, origin, height);
        return true;
    }

    private void place(ServerLevel level, RandomSource random, BlockPos origin, int height) {
        for (int y = 0; y < height; y++) {
            BlockPos segment = origin.above(y);
            level.setBlock(segment, trunk, Block.UPDATE_CLIENTS);
            if (y == 0) {
                placeCross(level, segment, trunk.setValue(BetweenlandsLogBlock.AXIS, LogAxis.NONE));
            }
            if (y == height - 1) {
                placeCross(level, segment, leaves);
                level.setBlock(segment.above(), leaves, Block.UPDATE_CLIENTS);
            }
            if (y == height - 8 || y == height - 12 || y == height - 4) {
                placeBranches(level, random, segment, y == height - 4 ? 1 : 2);
            }
        }
    }

    private void placeBranches(ServerLevel level, RandomSource random, BlockPos center, int length) {
        if (random.nextBoolean()) {
            placeBranch(level, center.offset(1, -random.nextInt(2), 0), length, 1, 0, 0, LogAxis.X);
            placeBranch(level, center.offset(-1, -random.nextInt(2), 0), length, -1, 0, 0, LogAxis.X);
            placeBranch(level, center.offset(0, -random.nextInt(2), 1), length, 0, 1, 0, LogAxis.Z);
            placeBranch(level, center.offset(0, -random.nextInt(2), -1), length, 0, -1, 0, LogAxis.Z);
        } else {
            placeBranch(level, center.offset(2, -random.nextInt(2), 2), length, 1, 1, -1, LogAxis.X);
            placeBranch(level, center.offset(-2, -random.nextInt(2), -2), length, -1, -1, -1, LogAxis.X);
            placeBranch(level, center.offset(-2, -random.nextInt(2), 2), length, -1, 1, -1, LogAxis.Z);
            placeBranch(level, center.offset(2, -random.nextInt(2), -2), length, 1, -1, -1, LogAxis.Z);
        }
    }

    private void placeBranch(ServerLevel level, BlockPos origin, int length, int dx, int dz,
                             int start, LogAxis firstAxis) {
        for (int i = 0; i <= length; i++) {
            BlockPos segment = origin.offset(dx * (i + start), i, dz * (i + start));
            level.setBlock(segment, i == 0 ? trunk.setValue(BetweenlandsLogBlock.AXIS, firstAxis) : trunk, Block.UPDATE_CLIENTS);
            if (i == length) {
                placeCross(level, segment, leaves);
                level.setBlock(segment.below(), leaves, Block.UPDATE_CLIENTS);
            }
        }
    }

    private static void placeCross(ServerLevel level, BlockPos origin, BlockState state) {
        level.setBlock(origin.south(), state, Block.UPDATE_CLIENTS);
        level.setBlock(origin.north(), state, Block.UPDATE_CLIENTS);
        level.setBlock(origin.east(), state, Block.UPDATE_CLIENTS);
        level.setBlock(origin.west(), state, Block.UPDATE_CLIENTS);
    }
}

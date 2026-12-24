package thebetweenlands.common.world.gen.feature.tree;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.block.terrain.BetweenlandsLeavesBlock;
import thebetweenlands.common.block.terrain.BetweenlandsLogBlock;
import thebetweenlands.common.block.terrain.BetweenlandsLogBlock.LogAxis;
import thebetweenlands.common.registries.BlockRegistry;

public final class NibbletwigTree {
    private static final Direction[] HORIZONTAL = {Direction.SOUTH, Direction.WEST, Direction.NORTH, Direction.EAST};
    private static final int WORLDGEN_UPDATE = Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE;
    private final ServerLevel level;
    private final RandomSource random;
    private final BlockState leaves;
    private final BlockState ivy;

    private NibbletwigTree(ServerLevel level, RandomSource random) {
        this.level = level;
        this.random = random;
        leaves = BuiltInRegistries.BLOCK.get(BlockRegistry.id("leaves_nibbletwig_tree")).defaultBlockState()
                .setValue(BetweenlandsLeavesBlock.CHECK_DECAY, false);
        ivy = BuiltInRegistries.BLOCK.get(BlockRegistry.id("poison_ivy")).defaultBlockState();
    }

    public static boolean grow(ServerLevel level, RandomSource random, BlockPos origin) {
        double foldedNormal = (Math.abs(random.nextGaussian()) + 0.2D) / 3.0D;
        int height = (int) (Math.pow(1 - Math.min(foldedNormal, 1), 1.5D) * 10) + 5;
        BlockPos min = origin.offset(-2, 2, -2);
        BlockPos max = origin.offset(2, height + 1, 2);
        if (level.isOutsideBuildHeight(origin.above(height + 2)) || !level.hasChunksAt(min, max)) {
            return false;
        }
        for (BlockPos pos : BlockPos.betweenClosed(min, max)) {
            if (!level.getBlockState(pos).canBeReplaced()) {
                return false;
            }
        }
        new NibbletwigTree(level, random).place(origin, height);
        return true;
    }

    private void place(BlockPos origin, int height) {
        int firstBend = random.nextInt(3) + 6;
        int secondBend = random.nextInt(2) == 0 ? random.nextInt(3) + 10 : -1;
        int lowerCanopyHeight = random.nextInt(3) + 3;
        BlockState log = BuiltInRegistries.BLOCK.get(BlockRegistry.id("log_nibbletwig")).defaultBlockState()
                .setValue(BetweenlandsLogBlock.AXIS, LogAxis.NONE);
        BlockPos[] trunk = new BlockPos[height + 1];
        BlockPos segment = origin;
        for (int y = 0; y <= height; y++) {
            if (y == firstBend || y == secondBend) {
                segment = segment.relative(randomHorizontal());
            }
            trunk[y] = segment;
            level.setBlock(segment, log, WORLDGEN_UPDATE);
            segment = segment.above();
        }

        BlockPos lowerCanopy = trunk[lowerCanopyHeight];
        placeLeaves(lowerCanopy.offset(-1, 0, -1), lowerCanopy.offset(1, 0, 1));
        for (Direction direction : HORIZONTAL) {
            BlockPos upperLeaf = lowerCanopy.relative(direction).above();
            placeLeaves(upperLeaf, upperLeaf);
            leafDroop(lowerCanopy.relative(direction, 2), random.nextInt(2) + 2);
            if (random.nextInt(3) == 0) {
                ivyDroop(lowerCanopy.relative(direction, 3), direction.getOpposite(), random.nextInt(5) + 3);
            }
        }

        BlockPos upperCanopy = trunk[height - 1];
        placeLeaves(upperCanopy.offset(-1, 0, -2), upperCanopy.offset(1, 1, 2));
        placeLeaves(upperCanopy.offset(-2, 0, -1), upperCanopy.offset(2, 1, 1));
        placeLeaves(upperCanopy.offset(-1, 2, 0), upperCanopy.offset(1, 2, 0));
        placeLeaves(upperCanopy.offset(0, 2, -1), upperCanopy.offset(0, 2, 1));
        placeLeaves(upperCanopy.above(3), upperCanopy.above(3));

        Set<BlockPos> droops = new HashSet<>();
        int attempts = 4 + random.nextInt(8);
        for (int i = 0; i < attempts; i++) {
            int x = random.nextInt(7) - 3;
            int z = Math.abs(x) <= 1 ? random.nextInt(7) - 3 : random.nextInt(3) - 1;
            BlockPos droop = upperCanopy.offset(x, 0, z);
            if (Math.abs(x) + Math.abs(z) > 1 && !droops.contains(droop)
                    && !droops.contains(droop.north()) && !droops.contains(droop.south())
                    && !droops.contains(droop.east()) && !droops.contains(droop.west())) {
                leafDroop(droop, random.nextInt(3) + 2);
                Direction direction = randomHorizontal();
                ivyDroop(droop.relative(direction), direction.getOpposite(), random.nextInt(9) + 3);
                droops.add(droop);
            }
        }
    }

    private Direction randomHorizontal() {
        return HORIZONTAL[random.nextInt(HORIZONTAL.length)];
    }

    private void placeLeaves(BlockPos min, BlockPos max) {
        for (BlockPos pos : BlockPos.betweenClosed(min, max)) {
            if (level.isEmptyBlock(pos)) {
                level.setBlock(pos, leaves, WORLDGEN_UPDATE);
            }
        }
    }

    private void leafDroop(BlockPos origin, int length) {
        for (int i = 0; i < length; i++) {
            BlockPos pos = origin.below(i);
            if (level.isEmptyBlock(pos)) {
                level.setBlock(pos, leaves, WORLDGEN_UPDATE);
            }
        }
    }

    private void ivyDroop(BlockPos origin, Direction face, int length) {
        BlockState attached = ivy.setValue(VineBlock.getPropertyForFace(face), true);
        for (int i = 0; i < length; i++) {
            BlockPos pos = origin.below(i);
            if (!level.isEmptyBlock(pos)) {
                break;
            }
            level.setBlock(pos, attached, WORLDGEN_UPDATE);
        }
    }
}

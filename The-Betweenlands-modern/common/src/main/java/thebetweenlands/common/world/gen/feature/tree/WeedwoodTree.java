package thebetweenlands.common.world.gen.feature.tree;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.block.terrain.BetweenlandsLeavesBlock;
import thebetweenlands.common.block.terrain.BetweenlandsLogBlock;
import thebetweenlands.common.block.terrain.BetweenlandsLogBlock.LogAxis;
import thebetweenlands.common.block.terrain.RubberLogBlock;
import thebetweenlands.common.registries.BlockRegistry;

public final class WeedwoodTree {
    private static final int CANOPY_RADIUS = 9;
    private static final Branch[] BRANCHES = {
            new Branch(1, 0, LogAxis.X, Direction.EAST),
            new Branch(-1, 0, LogAxis.X, Direction.WEST),
            new Branch(0, 1, LogAxis.Z, Direction.SOUTH),
            new Branch(0, -1, LogAxis.Z, Direction.NORTH),
            new Branch(1, 1, LogAxis.X, Direction.EAST),
            new Branch(-1, -1, LogAxis.X, Direction.WEST),
            new Branch(-1, 1, LogAxis.Z, Direction.SOUTH),
            new Branch(1, -1, LogAxis.Z, Direction.NORTH)
    };

    private final ServerLevel level;
    private final RandomSource random;
    private final BlockState verticalLog;
    private final BlockState bark;
    private final BlockState wood;
    private final BlockState leaves;
    private final BlockState ivy;

    private WeedwoodTree(ServerLevel level, RandomSource random) {
        this.level = level;
        this.random = random;
        verticalLog = state("log_weedwood");
        bark = verticalLog.setValue(BetweenlandsLogBlock.AXIS, LogAxis.NONE);
        wood = state("weedwood");
        leaves = state("leaves_weedwood_tree").setValue(BetweenlandsLeavesBlock.CHECK_DECAY, false);
        ivy = state("poison_ivy");
    }

    private static BlockState state(String name) {
        return BuiltInRegistries.BLOCK.get(BlockRegistry.id(name)).defaultBlockState();
    }

    public static boolean grow(ServerLevel level, RandomSource random, BlockPos origin) {
        int radius = random.nextInt(2) + 3;
        int height = random.nextInt(5) + 15;
        BlockPos min = origin.offset(-CANOPY_RADIUS, 2, -CANOPY_RADIUS);
        BlockPos max = origin.offset(CANOPY_RADIUS, height - 1, CANOPY_RADIUS);
        if (level.isOutsideBuildHeight(origin.above(height / 2 + 4 + CANOPY_RADIUS - 1)) || !level.hasChunksAt(min, max)) {
            return false;
        }
        boolean poisonIvy = random.nextInt(7) == 0;
        for (BlockPos pos : BlockPos.betweenClosed(min, max)) {
            BlockState state = level.getBlockState(pos);
            if (!state.isAir() && state.isRedstoneConductor(level, pos)) {
                return false;
            }
        }
        new WeedwoodTree(level, random).place(origin, radius, height, poisonIvy);
        return true;
    }

    private void place(BlockPos origin, int radius, int height, boolean poisonIvy) {
        for (int y = 0; y < height; y++) {
            if (y % 3 == 0 && radius > 1 && y > 3) {
                radius--;
            }
            BlockPos layer = origin.above(y);
            for (int x = -radius; x <= radius; x++) {
                for (int z = -radius; z <= radius; z++) {
                    long distance = Math.round(Math.sqrt(x * x + z * z));
                    if (distance <= radius) {
                        level.setBlock(layer.offset(x, 0, z), distance < radius ? wood : bark, Block.UPDATE_CLIENTS);
                    }
                }
            }
            if (y == 0 || y == height / 2 + 2) {
                for (Branch branch : BRANCHES) {
                    boolean root = y == 0;
                    BlockPos start = branch.start(layer, radius, random.nextInt(2));
                    int length = random.nextInt(2) + (root || branch.diagonal() ? 3 : 4);
                    placeMainBranch(start, branch, length, root, poisonIvy);
                }
            }
            if (y == height / 2 + 4 || y == height / 2 + 7) {
                boolean upper = y == height / 2 + 7;
                for (Branch branch : BRANCHES) {
                    int verticalOffset = random.nextInt(upper && branch.x() == 0 ? 3 : 2);
                    int length = upper ? 2 : (branch.diagonal() ? 3 : 4);
                    placeSmallBranch(branch.start(layer, radius, verticalOffset), branch, length);
                }
            }
        }
        placeCanopy(origin.above(height / 2 + 4));
    }

    private void placeMainBranch(BlockPos start, Branch branch, int length, boolean root, boolean poisonIvy) {
        BlockState horizontal = verticalLog.setValue(BetweenlandsLogBlock.AXIS, branch.axis());
        for (int i = 0; i <= length; i++) {
            int shift = branch.diagonal() ? i - 1 : i;
            int rise = Math.max(0, i - 2);
            BlockPos segment = start.offset(branch.x() * shift, root ? -rise : rise, branch.z() * shift);
            if (root) {
                level.setBlock(segment, bark, Block.UPDATE_CLIENTS);
                level.setBlock(segment.above(), bark, Block.UPDATE_CLIENTS);
            } else {
                level.setBlock(segment, rise == 0 ? horizontal : verticalLog, Block.UPDATE_CLIENTS);
                if (poisonIvy) {
                    addVines(segment.below(), branch.vineSide().getOpposite());
                }
            }
        }
    }

    private void placeSmallBranch(BlockPos start, Branch branch, int length) {
        BlockState horizontal = verticalLog.setValue(BetweenlandsLogBlock.AXIS, branch.axis());
        for (int i = 0; i <= length; i++) {
            int rise = Math.max(0, i - 1);
            level.setBlock(start.offset(branch.x() * i, rise, branch.z() * i),
                    rise == 0 ? horizontal : verticalLog, Block.UPDATE_CLIENTS);
        }
    }

    private void placeCanopy(BlockPos center) {
        for (int x = -CANOPY_RADIUS; x <= CANOPY_RADIUS; x++) {
            for (int z = -CANOPY_RADIUS; z <= CANOPY_RADIUS; z++) {
                for (int y = 1; y < CANOPY_RADIUS; y++) {
                    BlockPos target = center.offset(x, y, z);
                    if (canopyDistance(x, y, z) < CANOPY_RADIUS - 1 && !isLog(level.getBlockState(target))) {
                        level.setBlockAndUpdate(target, verticalLog);
                    }
                }
            }
        }
        for (int x = -CANOPY_RADIUS; x <= CANOPY_RADIUS; x++) {
            for (int z = -CANOPY_RADIUS; z <= CANOPY_RADIUS; z++) {
                for (int y = 0; y < CANOPY_RADIUS; y++) {
                    if (canopyDistance(x, y, z) > CANOPY_RADIUS) {
                        continue;
                    }
                    BlockPos target = center.offset(x, y, z);
                    if (!isLog(level.getBlockState(target)) && random.nextInt(5) != 0) {
                        level.setBlock(target, leaves, Block.UPDATE_CLIENTS);
                    }
                    if (random.nextInt(3) == 0 && y == 0 && level.getBlockState(target) == leaves) {
                        for (int depth = 1; depth < 1 + random.nextInt(3); depth++) {
                            BlockPos below = target.below(depth);
                            if (!isLog(level.getBlockState(below))) {
                                level.setBlock(below, leaves, Block.UPDATE_CLIENTS);
                            }
                        }
                    }
                }
            }
        }
    }

    private static boolean isLog(BlockState state) {
        Block block = state.getBlock();
        return block instanceof BetweenlandsLogBlock || block instanceof RubberLogBlock
                || block instanceof RotatedPillarBlock && state.is(BlockTags.LOGS);
    }

    private static long canopyDistance(int x, int y, int z) {
        return Math.round(Math.sqrt(x * x + z * z + Math.pow(y, 2.5D)));
    }

    private void addVines(BlockPos origin, Direction attachment) {
        if (random.nextInt(4) != 0) {
            int length = random.nextInt(4) + 4;
            BlockState attached = ivy.setValue(VineBlock.getPropertyForFace(attachment), true);
            for (int i = 0; i < length && level.isEmptyBlock(origin.below(i)); i++) {
                level.setBlock(origin.below(i), attached, Block.UPDATE_CLIENTS);
            }
        }
    }

    private record Branch(int x, int z, LogAxis axis, Direction vineSide) {
        boolean diagonal() {
            return x != 0 && z != 0;
        }

        BlockPos start(BlockPos layer, int radius, int verticalOffset) {
            return layer.offset(x * (radius + 1), -verticalOffset, z * (radius + 1));
        }
    }
}

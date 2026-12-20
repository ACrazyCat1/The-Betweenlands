package thebetweenlands.common.block.terrain;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import thebetweenlands.common.block.plant.FallenLeavesBlock;
import thebetweenlands.common.registries.BlockRegistry;

public final class BetweenlandsLeavesBlock extends Block {
    public static final BooleanProperty CHECK_DECAY = BooleanProperty.create("check_decay");
    private static final BooleanProperty DECAYABLE = BooleanProperty.create("decayable");
    private static final int LOG_REACH = 5;
    private static final Direction[] HORIZONTAL = {Direction.SOUTH, Direction.WEST, Direction.NORTH, Direction.EAST};

    public BetweenlandsLeavesBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(CHECK_DECAY, true).setValue(DECAYABLE, true));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(CHECK_DECAY, DECAYABLE);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(DECAYABLE, false);
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return state.getValue(CHECK_DECAY) && state.getValue(DECAYABLE);
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moving) {
        if (!replacement.is(this)) {
            markNearbyLeaves(level, pos, 1);
        }
        super.onRemove(state, level, pos, replacement, moving);
    }

    static void markNearbyLeaves(Level level, BlockPos pos, int radius) {
        int loadedRadius = radius + 1;
        if (level.isClientSide || !level.hasChunksAt(pos.offset(-loadedRadius, -loadedRadius, -loadedRadius),
                pos.offset(loadedRadius, loadedRadius, loadedRadius))) {
            return;
        }
        for (BlockPos nearby : BlockPos.betweenClosed(pos.offset(-radius, -radius, -radius), pos.offset(radius, radius, radius))) {
            BlockState state = level.getBlockState(nearby);
            if (state.hasProperty(CHECK_DECAY) && !state.getValue(CHECK_DECAY)) {
                level.setBlock(nearby, state.setValue(CHECK_DECAY, true), Block.UPDATE_INVISIBLE);
            }
        }
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int radius = LOG_REACH + 1;
        if (!level.hasChunksAt(pos.offset(-radius, -radius, -radius), pos.offset(radius, radius, radius))) {
            return;
        }
        if (hasSupportingLog(level, pos)) {
            level.setBlock(pos, state.setValue(CHECK_DECAY, false), Block.UPDATE_INVISIBLE);
            return;
        }
        level.destroyBlock(pos, true);
        BlockPos ground = findGround(level, pos, 12 + random.nextInt(13));
        if (ground != null) {
            formLeafPile(level, ground, random, 0);
        }
    }

    private static boolean hasSupportingLog(ServerLevel level, BlockPos origin) {
        Queue<BlockPos> frontier = new ArrayDeque<>();
        Set<BlockPos> visited = new HashSet<>();
        frontier.add(origin);
        visited.add(origin);
        for (int distance = 1; distance <= LOG_REACH; distance++) {
            int frontierSize = frontier.size();
            for (int i = 0; i < frontierSize; i++) {
                BlockPos pos = frontier.remove();
                for (Direction direction : Direction.values()) {
                    BlockPos next = pos.relative(direction);
                    if (visited.add(next)) {
                        BlockState state = level.getBlockState(next);
                        if (state.is(BlockTags.LOGS)) {
                            return true;
                        }
                        if (state.is(BlockTags.LEAVES)) {
                            frontier.add(next);
                        }
                    }
                }
            }
        }
        return false;
    }

    private static BlockPos findGround(ServerLevel level, BlockPos origin, int range) {
        boolean previousEmpty = false;
        for (int depth = 0; depth < range; depth++) {
            BlockPos pos = origin.below(depth);
            BlockState state = level.getBlockState(pos);
            if (state.isAir() || state.getBlock() instanceof FallenLeavesBlock || state.canBeReplaced()) {
                previousEmpty = true;
            } else {
                if (!state.is(BlockTags.LEAVES)) {
                    return previousEmpty && state.isFaceSturdy(level, pos, Direction.UP) ? pos.above() : null;
                }
                previousEmpty = false;
            }
        }
        return null;
    }

    private static boolean formLeafPile(ServerLevel level, BlockPos pos, RandomSource random, int depth) {
        BlockState state = level.getBlockState(pos);
        if (state.getBlock() instanceof FallenLeavesBlock) {
            if (state.getValue(FallenLeavesBlock.LAYERS) < 4) {
                level.setBlockAndUpdate(pos, state.setValue(FallenLeavesBlock.LAYERS, 1 + random.nextInt(4)));
            } else if (depth <= 3) {
                for (int i = 0; i < 2; i++) {
                    if (formLeafPile(level, pos.relative(HORIZONTAL[random.nextInt(4)]), random, depth + 1)) {
                        return true;
                    }
                }
                return false;
            }
        } else if (state.isAir() || state.canBeReplaced()) {
            BlockState pile = BuiltInRegistries.BLOCK.get(BlockRegistry.id("fallen_leaves")).defaultBlockState();
            if (pile.canSurvive(level, pos)) {
                level.setBlockAndUpdate(pos, pile.setValue(FallenLeavesBlock.LAYERS, 1 + random.nextInt(4)));
            }
        }
        return true;
    }
}

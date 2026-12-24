package thebetweenlands.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import thebetweenlands.common.world.event.BLEnvironmentEventRegistry;

import static net.minecraft.world.level.block.state.properties.BlockStateProperties.*;

public abstract class ConnectedSurfaceBlock extends Block {
    private static final BooleanProperty SOLID = BooleanProperty.create("solid");
    private static final IntegerProperty AMOUNT = IntegerProperty.create("amount", 0, 15);

    private ConnectedSurfaceBlock(Properties properties) {
        super(properties.noOcclusion());
        registerDefaultState(defaultBlockState().setValue(NORTH, false).setValue(SOUTH, false)
                .setValue(EAST, false).setValue(WEST, false));
    }

    private static final Direction[] SPREAD_ORDER = {Direction.WEST, Direction.NORTH, Direction.SOUTH, Direction.EAST};

    public void placePuddle(ServerLevel level, BlockPos pos) {
        BlockState state = defaultBlockState();
        if (state.hasProperty(AMOUNT) && level.getBlockState(pos).canBeReplaced()
                && level.getFluidState(pos).isEmpty() && state.canSurvive(level, pos)) {
            level.setBlockAndUpdate(pos, edges(state, level, pos));
        }
    }

    public static ConnectedSurfaceBlock puddle(Properties properties) {
        return new ConnectedSurfaceBlock(properties.noCollission().randomTicks()) {
            @Override
            protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
                return level.getBlockState(pos.below()).isFaceSturdy(level, pos.below(), Direction.UP);
            }

            @Override
            protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
                if (!BLEnvironmentEventRegistry.isHeavyRain(level)) {
                    level.removeBlock(pos, false);
                    return;
                }
                int amount = state.getValue(AMOUNT);
                if (level.canSeeSky(pos)) {
                    amount = Math.min(15, amount + random.nextInt(6));
                }
                boolean spread = amount > 2;
                if (spread) amount -= 3;
                level.setBlock(pos, state.setValue(AMOUNT, amount), UPDATE_CLIENTS);
                if (spread) {
                    for (Direction direction : SPREAD_ORDER) {
                        BlockPos next = pos.relative(direction);
                        BlockState neighbor = level.getBlockState(next);
                        if (neighbor.isAir()) {
                            placePuddle(level, next);
                        } else if (neighbor.is(this)) {
                            level.setBlock(next, neighbor.setValue(AMOUNT, Math.min(15, amount + random.nextInt(6))),
                                    UPDATE_CLIENTS);
                        }
                    }
                }
            }

            @Override
            protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
                builder.add(NORTH, SOUTH, EAST, WEST, AMOUNT);
            }

            @Override
            protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
                return Block.box(0, 0, 0, 16, 0.2, 16);
            }
        };
    }

    public static ConnectedSurfaceBlock bridge(Properties properties) {
        return new ConnectedSurfaceBlock(properties.dynamicShape()) {
            { registerDefaultState(defaultBlockState().setValue(SOLID, true)); }

            @Override
            protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
                builder.add(NORTH, SOUTH, EAST, WEST, SOLID);
            }

            @Override
            protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
                return state.getValue(SOLID) ? Shapes.block() : Shapes.empty();
            }
        };
    }

    private BlockState edges(BlockState state, BlockGetter level, BlockPos pos) {
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            BlockPos adjacent = pos.relative(direction);
            BlockPos below = adjacent.below();
            boolean edge = !level.getBlockState(adjacent).is(this)
                    && (state.hasProperty(SOLID) || level.getBlockState(below).isFaceSturdy(level, below, Direction.UP));
            state = state.setValue(PipeBlock.PROPERTY_BY_DIRECTION.get(direction), edge);
        }
        return state;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return edges(defaultBlockState(), context.getLevel(), context.getClickedPos());
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                     LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (state.hasProperty(AMOUNT) && side == Direction.DOWN && !state.canSurvive(level, pos)) {
            return Blocks.AIR.defaultBlockState();
        }
        return edges(state, level, pos);
    }
}

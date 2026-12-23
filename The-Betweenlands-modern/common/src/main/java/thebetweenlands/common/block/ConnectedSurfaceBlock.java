package thebetweenlands.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import static net.minecraft.world.level.block.state.properties.BlockStateProperties.*;

public abstract class ConnectedSurfaceBlock extends Block {
    private static final BooleanProperty SOLID = BooleanProperty.create("solid");
    private static final IntegerProperty AMOUNT = IntegerProperty.create("amount", 0, 15);

    private ConnectedSurfaceBlock(Properties properties) {
        super(properties.noOcclusion());
        registerDefaultState(defaultBlockState().setValue(NORTH, false).setValue(SOUTH, false)
                .setValue(EAST, false).setValue(WEST, false));
    }

    public static ConnectedSurfaceBlock puddle(Properties properties) {
        return new ConnectedSurfaceBlock(properties.noCollission()) {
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
        return edges(state, level, pos);
    }
}

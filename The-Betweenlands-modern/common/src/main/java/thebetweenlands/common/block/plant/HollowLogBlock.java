package thebetweenlands.common.block.plant;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class HollowLogBlock extends Block {
    private static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
    private static final VoxelShape TOP_AND_BOTTOM = Shapes.or(box(0, 0, 0, 16, 2, 16), box(0, 14, 0, 16, 16, 16));

    public HollowLogBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(FACING, Direction.NORTH));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        return rotate(state, mirror.getRotation(state.getValue(FACING)));
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        Direction.Axis axis = state.getValue(FACING).getAxis();
        VoxelShape shape = TOP_AND_BOTTOM;
        for (Direction side : Direction.Plane.HORIZONTAL) {
            if (side.getAxis() == axis) {
                continue;
            }
            BlockState adjacent = level.getBlockState(pos.relative(side));
            if (adjacent.is(this) && adjacent.getValue(FACING).getAxis() != side.getAxis()) {
                continue;
            }
            VoxelShape wall = switch (side) {
                case EAST -> box(14, 0, 0, 16, 16, 16);
                case WEST -> box(0, 0, 0, 2, 16, 16);
                case SOUTH -> box(0, 0, 14, 16, 16, 16);
                case NORTH -> box(0, 0, 0, 16, 16, 2);
                default -> Shapes.empty();
            };
            shape = Shapes.or(shape, wall);
        }
        return shape;
    }

    @Override
    protected boolean skipRendering(BlockState state, BlockState neighbor, Direction face) {
        return face.getAxis().isHorizontal() && neighbor.is(this)
                && neighbor.getValue(FACING).getAxis() != face.getAxis();
    }
}

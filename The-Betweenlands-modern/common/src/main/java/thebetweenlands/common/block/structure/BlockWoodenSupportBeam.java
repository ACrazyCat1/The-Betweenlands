package thebetweenlands.common.block.structure;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class BlockWoodenSupportBeam extends HorizontalDirectionalBlock {
    public static final BooleanProperty TOP = BooleanProperty.create("top");
    private static final MapCodec<BlockWoodenSupportBeam> CODEC = simpleCodec(BlockWoodenSupportBeam::new);
    private static final VoxelShape NORTH_SOUTH = box(4.48, 0, 0, 11.52, 16, 16);
    private static final VoxelShape EAST_WEST = box(0, 0, 4.48, 16, 16, 11.52);

    public BlockWoodenSupportBeam(Properties properties) {
        super(properties.noCollission());
        registerDefaultState(defaultBlockState().setValue(FACING, Direction.NORTH).setValue(TOP, false));
    }

    @Override
    protected MapCodec<BlockWoodenSupportBeam> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, TOP);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        var side = context.getClickedFace();
        if (!side.getAxis().isHorizontal()) return null;
        return defaultBlockState().setValue(FACING, side)
                .setValue(TOP, context.getClickLocation().y - context.getClickedPos().getY() > 0.5);
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
        var face = state.getValue(FACING);
        var support = pos.relative(face.getOpposite());
        return world.getBlockState(support).isFaceSturdy(world, support, face);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighbor,
            LevelAccessor world, BlockPos pos, BlockPos neighborPos) {
        return direction == state.getValue(FACING).getOpposite() && !canSurvive(state, world, pos)
                ? Blocks.AIR.defaultBlockState() : state;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return state.getValue(FACING).getAxis() == Direction.Axis.Z ? NORTH_SOUTH : EAST_WEST;
    }
}

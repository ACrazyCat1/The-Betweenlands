package thebetweenlands.common.block.structure;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import thebetweenlands.common.block.WaterloggableBlock;
import thebetweenlands.common.block.terrain.RubberLogBlock;

import static net.minecraft.world.level.block.state.properties.BlockStateProperties.HORIZONTAL_FACING;

public final class BlockRubberTap extends WaterloggableBlock {
    public static final IntegerProperty AMOUNT = IntegerProperty.create("amount", 0, 15);
    private final int ticksPerStep;

    public BlockRubberTap(Properties properties, int ticksPerStep) {
        super(properties.noOcclusion(), false);
        this.ticksPerStep = ticksPerStep;
        registerDefaultState(defaultBlockState().setValue(HORIZONTAL_FACING, Direction.NORTH).setValue(AMOUNT, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(HORIZONTAL_FACING, AMOUNT);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        if (state == null) return null;
        Direction face = context.getClickedFace();
        if (face.getAxis().isHorizontal()) {
            BlockState preferred = state.setValue(HORIZONTAL_FACING, face);
            if (preferred.canSurvive(context.getLevel(), context.getClickedPos())) return preferred;
        }
        for (Direction side : Direction.Plane.HORIZONTAL) {
            BlockState candidate = state.setValue(HORIZONTAL_FACING, side);
            if (candidate.canSurvive(context.getLevel(), context.getClickedPos())) return candidate;
        }
        return null;
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockState support = level.getBlockState(pos.relative(state.getValue(HORIZONTAL_FACING).getOpposite()));
        return support.getBlock() instanceof RubberLogBlock && support.getValue(RubberLogBlock.NATURAL);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                     LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        // A pending fill tick can delay the normal one-tick support check.
        if (side == state.getValue(HORIZONTAL_FACING).getOpposite() && !state.canSurvive(level, pos)) {
            return state.getFluidState().createLegacyBlock();
        }
        return super.updateShape(state, side, neighbor, level, pos, neighborPos);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean moving) {
        if (!level.isClientSide && !oldState.is(this) && state.getValue(AMOUNT) < 15) {
            level.scheduleTick(pos, this, ticksPerStep);
        }
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!state.canSurvive(level, pos)) {
            level.destroyBlock(pos, true);
            return;
        }
        int amount = state.getValue(AMOUNT);
        if (amount < 15) {
            level.setBlock(pos, state.setValue(AMOUNT, amount + 1), UPDATE_CLIENTS);
            if (amount + 1 < 15) level.scheduleTick(pos, this, ticksPerStep);
        }
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(HORIZONTAL_FACING, rotation.rotate(state.getValue(HORIZONTAL_FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(HORIZONTAL_FACING)));
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return switch (state.getValue(HORIZONTAL_FACING)) {
            case NORTH -> box(2.4, 0, 6.4, 13.6, 16, 16);
            case SOUTH -> box(2.4, 0, 0, 13.6, 16, 9.6);
            case WEST -> box(6.4, 0, 2.4, 16, 16, 13.6);
            case EAST -> box(0, 0, 2.4, 9.6, 16, 13.6);
            default -> throw new IllegalStateException("Rubber tap must face horizontally");
        };
    }
}

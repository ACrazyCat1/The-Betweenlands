package thebetweenlands.common.block.structure;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import thebetweenlands.common.block.BetweenlandsWaterlogging;
import thebetweenlands.common.block.WaterloggableBlock;

public final class BlockTemplePillar extends RotatedPillarBlock implements BetweenlandsWaterlogging {
    private static final VoxelShape SHAPE_X = box(0, 1, 1, 16, 15, 15);
    private static final VoxelShape SHAPE_Y = box(1, 0, 1, 15, 16, 15);
    private static final VoxelShape SHAPE_Z = box(1, 1, 0, 15, 15, 16);

    public BlockTemplePillar(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(BlockStateProperties.WATERLOGGED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(BlockStateProperties.WATERLOGGED);
        WaterloggableBlock.addWaterType(builder);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return fill(super.getStateForPlacement(context), context);
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return WaterloggableBlock.containedWater(state);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
            LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        scheduleWater(state, level, pos);
        return super.updateShape(state, side, neighbor, level, pos, neighborPos);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return switch (state.getValue(AXIS)) {
            case X -> SHAPE_X;
            case Y -> SHAPE_Y;
            case Z -> SHAPE_Z;
        };
    }
}

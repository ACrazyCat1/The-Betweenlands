package thebetweenlands.common.block.plant;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

public final class ShelfFungusBlock extends Block {
    private static final BooleanProperty TOP = BooleanProperty.create("is_top");

    public ShelfFungusBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(TOP, true));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(TOP);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return withTop(defaultBlockState(), context.getLevel(), context.getClickedPos().above());
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                     LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        return side == Direction.UP ? withTop(state, level, neighborPos) : state;
    }

    private BlockState withTop(BlockState state, BlockGetter level, BlockPos above) {
        BlockState upper = level.getBlockState(above);
        return state.setValue(TOP, !upper.is(this) && !isShapeFullBlock(upper.getShape(level, above)));
    }
}

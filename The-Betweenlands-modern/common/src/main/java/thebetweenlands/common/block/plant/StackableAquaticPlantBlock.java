package thebetweenlands.common.block.plant;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import thebetweenlands.common.registries.WorldgenRegistry;

public final class StackableAquaticPlantBlock extends BlockUnderwaterDecoration {
    public static final BooleanProperty TOP = BooleanProperty.create("is_top");
    private static final VoxelShape SHAPE = box(1.6, 0, 1.6, 14.4, 16, 14.4);

    private final String surfaceFlower;

    public StackableAquaticPlantBlock(Properties properties, String surfaceFlower) {
        super(properties.randomTicks());
        this.surfaceFlower = surfaceFlower;
        registerDefaultState(defaultBlockState().setValue(TOP, true).setValue(BlockStateProperties.AGE_15, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(TOP, BlockStateProperties.AGE_15);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        var state = super.getStateForPlacement(context);
        return state == null ? null : state.setValue(TOP, !context.getLevel().getBlockState(context.getClickedPos().above()).is(this));
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighbor,
                                     LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        state = super.updateShape(state, direction, neighbor, level, pos, neighborPos);
        return direction == Direction.UP ? state.setValue(TOP, !neighbor.is(this)) : state;
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return state.getValue(WATERLOGGED)
                && (level.getBlockState(pos.below()).is(this) || super.canSurvive(state, level, pos));
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!state.canSurvive(level, pos)) {
            level.destroyBlock(pos, true);
            return;
        }
        var above = pos.above();
        var target = level.getBlockState(above);
        var updated = state.setValue(TOP, !target.is(this));
        if (random.nextFloat() <= 0.5F) {
            int age = state.getValue(BlockStateProperties.AGE_15);
            if (age == 15) {
                if (target.getBlock() instanceof LiquidBlock && supportsWater(target.getFluidState())) {
                    var grown = withWater(defaultBlockState(), target.getFluidState())
                            .setValue(TOP, !level.getBlockState(above.above()).is(this));
                    if (level.setBlockAndUpdate(above, grown)) {
                        updated = updated.setValue(TOP, false);
                    }
                } else if (surfaceFlower != null && target.isAir()) {
                    level.setBlockAndUpdate(above, WorldgenRegistry.block(surfaceFlower).defaultBlockState());
                }
            }
            updated = updated.setValue(BlockStateProperties.AGE_15, age == 15 ? 0 : age + 1);
        }
        if (updated != level.getBlockState(pos)) {
            level.setBlock(pos, updated, UPDATE_CLIENTS);
        }
    }
}

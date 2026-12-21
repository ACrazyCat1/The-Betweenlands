package thebetweenlands.common.block.terrain;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import thebetweenlands.common.block.WaterloggableAttachmentBlock;
import thebetweenlands.common.registries.WorldgenRegistry;

public final class BarnacleBlock extends WaterloggableAttachmentBlock {
    public static final IntegerProperty STAGE = IntegerProperty.create("stage", 1, 4);

    public BarnacleBlock(Properties properties, int stage) {
        super(properties.randomTicks(), true);
        registerDefaultState(defaultBlockState().setValue(STAGE, stage));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(STAGE);
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return state.getValue(WATERLOGGED) && super.canSurvive(state, level, pos);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean moved) {
        super.onPlace(state, level, pos, oldState, moved);
        if (onTarredLog(state, level, pos)) {
            level.scheduleTick(pos, this, 100);
        }
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        super.tick(state, level, pos, random);
        if (level.getBlockState(pos).is(this) && onTarredLog(state, level, pos)) {
            randomTick(state, level, pos, random);
            if (level.getBlockState(pos).is(this)) {
                level.scheduleTick(pos, this, 100);
            }
        }
    }

    private static boolean onTarredLog(BlockState state, LevelReader level, BlockPos pos) {
        var support = level.getBlockState(pos.relative(state.getValue(BlockStateProperties.FACING).getOpposite()));
        return support.getBlock() instanceof BetweenlandsLogBlock.Hearthgrove
                && support.getValue(BetweenlandsLogBlock.Hearthgrove.TARRED);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!state.canSurvive(level, pos)) {
            level.destroyBlock(pos, true);
            return;
        }
        int stage = state.getValue(STAGE);
        if (stage < 4 && random.nextInt(4) == 0) {
            var advanced = stage == 2
                    ? withWater(WorldgenRegistry.block("barnacle_3_4").defaultBlockState(), state.getFluidState())
                            .setValue(BlockStateProperties.FACING, state.getValue(BlockStateProperties.FACING))
                    : state;
            level.setBlock(pos, advanced.setValue(STAGE, stage + 1), UPDATE_CLIENTS);
        }
    }
}

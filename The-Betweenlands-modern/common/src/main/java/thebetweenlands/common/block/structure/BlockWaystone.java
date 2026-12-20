package thebetweenlands.common.block.structure;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

public final class BlockWaystone extends Block {
    public static final IntegerProperty PART = IntegerProperty.create("part", 0, 2);

    public BlockWaystone(Properties properties) {
        super(properties.noOcclusion());
        registerDefaultState(stateDefinition.any().setValue(PART, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(PART);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        var pos = context.getClickedPos();
        var level = context.getLevel();
        if (level.isOutsideBuildHeight(pos.above(2))
                || !level.getBlockState(pos.above()).canBeReplaced()
                || !level.getBlockState(pos.above(2)).canBeReplaced()) return null;
        return defaultBlockState();
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        if (!level.isClientSide && state.getValue(PART) == 0) {
            level.setBlock(pos.above(), state.setValue(PART, 1), UPDATE_ALL);
            level.setBlock(pos.above(2), state.setValue(PART, 2), UPDATE_ALL);
        }
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moving) {
        super.onRemove(state, level, pos, replacement, moving);
        if (level.isClientSide || state.is(replacement.getBlock())) return;
        var base = pos.below(state.getValue(PART));
        for (int part = 0; part < 3; part++) {
            var segment = base.above(part);
            var other = level.getBlockState(segment);
            if (other.is(this) && other.getValue(PART) == part) level.removeBlock(segment, moving);
        }
    }
}

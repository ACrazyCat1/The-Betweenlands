package thebetweenlands.common.block.terrain;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class SpiritTreeLeavesBlock extends BetweenlandsLeavesBlock {
    private static final VoxelShape SHAPE = box(6.4, 6.4, 6.4, 9.6, 9.6, 9.6);
    private final Segment segment;

    public SpiritTreeLeavesBlock(Properties properties, Segment segment) {
        super(properties);
        this.segment = segment;
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return segment != Segment.TOP || super.isRandomlyTicking(state);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (segment == Segment.TOP) {
            super.randomTick(state, level, pos, random);
        } else {
            dropIfUnsupported(state, level, pos);
        }
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        if (segment == Segment.TOP) {
            return true;
        }
        return level.getBlockState(pos.above()).getBlock() instanceof SpiritTreeLeavesBlock above
                && (above.segment == Segment.MIDDLE || segment == Segment.MIDDLE && above.segment == Segment.TOP);
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighbor,
                                   BlockPos neighborPos, boolean moved) {
        super.neighborChanged(state, level, pos, neighbor, neighborPos, moved);
        if (!level.isClientSide) {
            dropIfUnsupported(state, level, pos);
        }
    }

    private void dropIfUnsupported(BlockState state, Level level, BlockPos pos) {
        if (!canSurvive(state, level, pos)) {
            level.destroyBlock(pos, true);
        }
    }

    public enum Segment { TOP, MIDDLE, BOTTOM }
}

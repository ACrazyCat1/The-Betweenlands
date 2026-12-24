package thebetweenlands.common.block.terrain;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SnowLayerBlock;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.world.event.BLEnvironmentEventRegistry;

public final class BlockSnowBetweenlands extends SnowLayerBlock {
    public BlockSnowBetweenlands(Properties properties) {
        super(properties.randomTicks());
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        var below = level.getBlockState(pos.below());
        if (below.getBlock() instanceof BlockBlackIce || below.is(Blocks.ICE)
                || below.is(Blocks.PACKED_ICE) || below.is(Blocks.BARRIER)) return false;
        return below.isFaceSturdy(level, pos.below(), Direction.UP) || below.is(BlockTags.LEAVES)
                || (below.is(this) && below.getValue(LAYERS) == 8);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!BLEnvironmentEventRegistry.isWinter(level) || level.getBrightness(LightLayer.BLOCK, pos) > 11) {
            int layers = state.getValue(LAYERS);
            if (layers > 1) level.setBlockAndUpdate(pos, state.setValue(LAYERS, layers - 1));
            else level.removeBlock(pos, false);
        }
    }
}

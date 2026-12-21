package thebetweenlands.common.block.plant;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import thebetweenlands.common.block.WaterloggableBlock;
import thebetweenlands.common.block.terrain.BlockCragrock;

public class BlockUnderwaterDecoration extends WaterloggableBlock {
    private static final VoxelShape SHAPE = box(1.6, 0, 1.6, 14.4, 12.8, 14.4);

    public BlockUnderwaterDecoration(Properties properties) {
        super(properties.noCollission(), true);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        var below = level.getBlockState(pos.below());
        return state.getValue(WATERLOGGED) && (below.is(BetweenlandsPlantBlock.PLANT_SOIL)
                || below.getBlock() instanceof BlockCragrock && below.getValue(BlockCragrock.VARIANT) != 0);
    }
}

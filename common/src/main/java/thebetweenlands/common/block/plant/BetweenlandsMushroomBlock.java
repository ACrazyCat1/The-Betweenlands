package thebetweenlands.common.block.plant;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;

public final class BetweenlandsMushroomBlock extends BetweenlandsPlantBlock {
    public BetweenlandsMushroomBlock(Properties properties) {
        super(properties, PLANT_SOIL);
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return state.isSolidRender(level, pos);
    }
}

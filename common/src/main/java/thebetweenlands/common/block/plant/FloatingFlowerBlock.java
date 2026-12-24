package thebetweenlands.common.block.plant;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.registries.WorldgenRegistry;

public final class FloatingFlowerBlock extends BetweenlandsPlantBlock {
    private final String stalk;

    public FloatingFlowerBlock(Properties properties, String stalk) {
        super(properties, PLANT_SOIL);
        this.stalk = stalk;
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return state.is(WorldgenRegistry.block(stalk));
    }
}

package thebetweenlands.common.block.terrain;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.block.WaterloggableBlock;

public final class BlockLifeCrystalStalactite extends WaterloggableBlock {
    public static final BooleanProperty ORE = BooleanProperty.create("ore");

    public BlockLifeCrystalStalactite(Properties properties) {
        super(properties.lightLevel(state -> state.getValue(ORE) ? 6 : 0), true);
        registerDefaultState(defaultBlockState().setValue(ORE, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(ORE);
    }
}

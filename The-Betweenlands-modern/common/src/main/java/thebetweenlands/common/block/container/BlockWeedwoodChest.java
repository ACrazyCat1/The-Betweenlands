package thebetweenlands.common.block.container;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.tile.TileEntityWeedwoodChest;

public final class BlockWeedwoodChest extends ChestBlock {
    public BlockWeedwoodChest(Properties properties) {
        super(properties, TileEntityWeedwoodChest::type);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new TileEntityWeedwoodChest(pos, state);
    }
}

package thebetweenlands.common.tile;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.registries.BlockRegistry;

public final class TileEntityWeedwoodChest extends ChestBlockEntity {

    @SuppressWarnings("unchecked")
    public static BlockEntityType<TileEntityWeedwoodChest> type() {
        return (BlockEntityType<TileEntityWeedwoodChest>) BuiltInRegistries.BLOCK_ENTITY_TYPE.get(BlockRegistry.id("weedwood_chest"));
    }

    public TileEntityWeedwoodChest(BlockPos pos, BlockState state) {
        super(type(), pos, state);
    }
}

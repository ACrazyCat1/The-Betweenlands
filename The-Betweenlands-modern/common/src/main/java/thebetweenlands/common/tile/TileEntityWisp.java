package thebetweenlands.common.tile;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.registries.BlockRegistry;

public final class TileEntityWisp extends BlockEntity {

    @SuppressWarnings("unchecked")
    public static BlockEntityType<TileEntityWisp> type() {
        return (BlockEntityType<TileEntityWisp>) BuiltInRegistries.BLOCK_ENTITY_TYPE.get(BlockRegistry.id("wisp"));
    }

    public TileEntityWisp(BlockPos pos, BlockState state) {
        super(type(), pos, state);
    }
}

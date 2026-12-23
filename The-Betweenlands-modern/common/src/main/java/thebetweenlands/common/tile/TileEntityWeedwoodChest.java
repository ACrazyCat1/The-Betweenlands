package thebetweenlands.common.tile;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootTable;
import thebetweenlands.common.loot.shared.SharedLootContainer;
import thebetweenlands.common.registries.BlockRegistry;

public final class TileEntityWeedwoodChest extends ChestBlockEntity implements SharedLootContainer {
    private Link sharedLoot;

    @SuppressWarnings("unchecked")
    public static BlockEntityType<TileEntityWeedwoodChest> type() {
        return (BlockEntityType<TileEntityWeedwoodChest>) BuiltInRegistries.BLOCK_ENTITY_TYPE.get(BlockRegistry.id("weedwood_chest"));
    }

    public TileEntityWeedwoodChest(BlockPos pos, BlockState state) {
        super(type(), pos, state);
    }

    @Override
    public Link sharedLootLink() {
        return sharedLoot;
    }

    @Override
    public void setSharedLootLink(Link link) {
        sharedLoot = link;
    }

    @Override
    public void setLootTable(ResourceKey<LootTable> table) {
        super.setLootTable(table);
        sharedLoot = null;
    }
}

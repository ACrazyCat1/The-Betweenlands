package thebetweenlands.common.tile;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootTable;
import thebetweenlands.common.loot.shared.SharedLootContainer;
import thebetweenlands.common.registries.BlockRegistry;

public final class TileEntityLootVessel extends RandomizableContainerBlockEntity implements SharedLootContainer {
    private Link sharedLoot;
    private static final int SLOT_COUNT = 3;
    private NonNullList<ItemStack> items = NonNullList.withSize(SLOT_COUNT, ItemStack.EMPTY);


    public TileEntityLootVessel(BlockPos pos, BlockState state) {
        this("loot_vessel", pos, state);
    }

    public static TileEntityLootVessel present(BlockPos pos, BlockState state) {
        return new TileEntityLootVessel("present", pos, state);
    }

    private TileEntityLootVessel(String type, BlockPos pos, BlockState state) {
        super(BuiltInRegistries.BLOCK_ENTITY_TYPE.get(BlockRegistry.id(type)), pos, state);
    }

    @Override
    protected Component getDefaultName() {
        return getBlockState().getBlock().getName();
    }

    @Override
    protected NonNullList<ItemStack> getItems() {
        return items;
    }

    @Override
    protected void setItems(NonNullList<ItemStack> items) {
        this.items = items;
    }

    @Override
    public int getContainerSize() {
        return SLOT_COUNT;
    }

    @Override
    protected AbstractContainerMenu createMenu(int id, Inventory inventory) {
        return null;
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        items = NonNullList.withSize(SLOT_COUNT, ItemStack.EMPTY);
        if (!tryLoadLootTable(tag)) ContainerHelper.loadAllItems(tag, items, registries);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        if (!trySaveLootTable(tag)) ContainerHelper.saveAllItems(tag, items, registries);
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

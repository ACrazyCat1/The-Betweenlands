package thebetweenlands.common.tile;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.registries.BlockRegistry;

public final class TileEntityGeckoCage extends BlockEntity {

    @SuppressWarnings("unchecked")
    public static BlockEntityType<TileEntityGeckoCage> type() {
        return (BlockEntityType<TileEntityGeckoCage>) BuiltInRegistries.BLOCK_ENTITY_TYPE.get(BlockRegistry.id("gecko_cage"));
    }

    public TileEntityGeckoCage(BlockPos pos, BlockState state) {
        super(type(), pos, state);
    }

    private int usages;
    private Component name;

    public int usages() {
        return usages;
    }

    public Component geckoName() {
        return name;
    }

    public void setGecko(int health, Component customName) {
        usages = health;
        name = customName;
        setChanged();
        if (level != null) level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 2);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("GeckoUsages", usages);
        if (name != null) tag.putString("GeckoNameJson", Component.Serializer.toJson(name, registries));
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        usages = tag.getInt("GeckoUsages");
        name = tag.contains("GeckoNameJson") ? Component.Serializer.fromJson(tag.getString("GeckoNameJson"), registries)
                : tag.contains("GeckoName") ? Component.literal(tag.getString("GeckoName")) : null;
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}

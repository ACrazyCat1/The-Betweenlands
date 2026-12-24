package thebetweenlands.common.tile;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.registries.BlockRegistry;


public final class TileEntityOfferingTable extends BlockEntity {

    private ItemStack offering = ItemStack.EMPTY;

    public TileEntityOfferingTable(BlockPos pos, BlockState state) {
        super(BuiltInRegistries.BLOCK_ENTITY_TYPE.get(BlockRegistry.id("offering_table")), pos, state);
    }

    public void setOffering(ItemStack stack) {
        offering = stack;
        setChanged();
    }

    public ItemStack takeOffering() {
        ItemStack stack = offering;
        setOffering(ItemStack.EMPTY);
        return stack;
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        if (!offering.isEmpty()) tag.put("Offering", offering.save(registries));
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        offering = ItemStack.parseOptional(registries, tag.getCompound("Offering"));
    }
}

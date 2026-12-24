package thebetweenlands.common.inventory.container;

import java.util.function.Predicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.item.LegacyItem;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.ItemRegistry;
import thebetweenlands.util.InventoryUtils;

public final class StationInventory extends SimpleContainer implements ContainerData {
    public final StationMenu kind;
    private final int[] fields;
    private final Predicate<Player> valid;

    public StationInventory(StationMenu kind) {
        this(kind, p -> true);
    }

    public StationInventory(StationMenu kind, Predicate<Player> valid) {
        super(kind.size);
        this.kind = kind;
        this.valid = valid;
        fields = new int[kind.fields];
    }

    public static StationInventory of(AbstractContainerMenu menu) {
        return (StationInventory) ((BetweenlandsMenu) menu).contents;
    }

    @Override
    public boolean stillValid(Player player) {
        return valid.test(player);
    }

    @Override
    public int getMaxStackSize() {
        return kind == StationMenu.DRUID_ALTAR ? 1 : super.getMaxStackSize();
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        if (kind == StationMenu.FISHING_TACKLE_BOX) return !InventoryUtils.isDisallowedInInventories(stack);
        if (kind != StationMenu.CRAB_POT_FILTER || slot != 1) return super.canPlaceItem(slot, stack);
        if (stack.is(ItemRegistry.ITEMS_MISC.get())) return LegacyItem.metadata(stack) == 44;
        var id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        return id.getNamespace().equals(BlockRegistry.MOD_ID) && switch (id.getPath()) {
            case "mud", "swamp_dirt", "moss", "filtered_silt", "log_weedwood", "sap_ball", "silt",
                 "crimson_middle_gem_ore", "aqua_middle_gem_ore", "green_middle_gem_ore", "sludge_ball", "root_pod" -> true;
            default -> false;
        };
    }

    @Override
    public int getCount() {
        return fields.length;
    }

    @Override
    public int get(int index) {
        return fields[index];
    }

    @Override
    public void set(int index, int value) {
        if (fields[index] != value) {
            fields[index] = value;
            setChanged();
        }
    }

    public void save(CompoundTag tag, HolderLookup.Provider registries) {
        ContainerHelper.saveAllItems(tag, getItems(), registries);
        tag.putIntArray("Progress", fields);
    }

    public void load(CompoundTag tag, HolderLookup.Provider registries) {
        getItems().clear();
        ContainerHelper.loadAllItems(tag, getItems(), registries);
        int[] saved = tag.getIntArray("Progress");
        System.arraycopy(saved, 0, fields, 0, Math.min(saved.length, fields.length));
    }
}

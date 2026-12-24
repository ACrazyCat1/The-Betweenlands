package thebetweenlands.common.inventory.container;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.inventory.InventorySilkBundle;
import thebetweenlands.common.inventory.slot.SlotSizeRestriction;
import thebetweenlands.common.item.LegacyItem;
import thebetweenlands.common.registries.BlockRegistry;

import static thebetweenlands.common.registries.ItemRegistry.*;

public final class ContainerSilkBundle extends ItemInventoryMenu {
    public ContainerSilkBundle(MenuType<?> type, int id, Inventory inventory, InventorySilkBundle bundle) {
        super(type, id, inventory, bundle);
        int[] x = {78, 42, 114, 78};
        int[] y = {15, 33, 33, 51};
        for (int i = 0; i < 4; i++) {
            addSlot(new SlotSizeRestriction(bundle, i, x[i], y[i], 1) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    return bundle.canPlaceItem(getContainerSlot(), stack) && accepts(stack);
                }
            });
        }
        playerSlots(inventory, 7, 83);
    }

    // Union of the ingredient stacks in RecipeRegistry's built-in steeping recipes.
    static boolean accepts(ItemStack stack) {
        int meta = LegacyItem.metadata(stack);
        if (stack.is(ITEMS_CRUSHED.get())) return switch (meta) {
            case 4, 5, 6, 7, 10, 12, 13, 18, 19, 21, 29, 31, 35, 36, 37, 43, 51, 58 -> true;
            default -> false;
        };
        if (stack.is(ITEMS_MISC.get())) return meta == 44 || meta == 56 || meta == 65;
        if (stack.is(ITEMS_PLANT_DROP.get())) return meta == 21;
        var id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        if (meta != 0 || !id.getNamespace().equals(BlockRegistry.MOD_ID)) return false;
        return switch (id.getPath()) {
            case "nettle", "nettle_flowered", "wisp", "anadia_meat_raw", "barnacle", "black_hat_mushroom_item",
                 "bulb_capped_mushroom_item", "chiromaw_wing", "flat_head_mushroom_item", "frog_legs_raw",
                 "middle_fruit", "sap_ball", "sap_spit", "silt_crab_claw", "sludge_ball", "snail_flesh_raw",
                 "tiny_sludge_worm", "yellow_dotted_fungus" -> true;
            default -> false;
        };
    }
}

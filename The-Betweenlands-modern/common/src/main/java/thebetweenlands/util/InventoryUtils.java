package thebetweenlands.util;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;

public class InventoryUtils {
    private static final TagKey<Item> POUCH_BLACKLIST = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("thebetweenlands", "pouch_blacklist"));
    private static final ResourceLocation POUCH = ResourceLocation.fromNamespaceAndPath("thebetweenlands", "lurker_skin_pouch");
    private static final ResourceLocation TACKLE_BOX = ResourceLocation.fromNamespaceAndPath("thebetweenlands", "fishing_tackle_box");

    public static boolean isDisallowedInInventories(ItemStack stack) {
        if (stack.isEmpty()) return false;
        Item item = stack.getItem();
        if (stack.is(POUCH_BLACKLIST) || POUCH.equals(BuiltInRegistries.ITEM.getKey(item))) return true;
        if (item instanceof BlockItem blockItem) {
            Block block = blockItem.getBlock();
            return block instanceof ShulkerBoxBlock || TACKLE_BOX.equals(BuiltInRegistries.BLOCK.getKey(block));
        }
        return false;
    }
}

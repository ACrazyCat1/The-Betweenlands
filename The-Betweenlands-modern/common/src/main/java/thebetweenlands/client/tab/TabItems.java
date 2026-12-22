package thebetweenlands.client.tab;

import java.util.Set;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

final class TabItems extends CreativeTabBetweenlands {
    private static final Set<String> PLACEABLE_ITEMS = Set.of(
            "barnacle_1_2", "betweenstone_pebble", "flat_head_mushroom_item", "bulb_capped_mushroom_item");

    TabItems() {
        super("item", "swamp_talisman_0", () -> Items.PRISMARINE_SHARD);
    }

    @Override
    boolean matches(String path, Item item) {
        return !(item instanceof BlockItem) || PLACEABLE_ITEMS.contains(path);
    }
}

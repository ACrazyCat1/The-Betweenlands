package thebetweenlands.client.tab;

import java.util.List;
import java.util.Set;
import net.minecraft.world.item.Item;
import thebetweenlands.common.registries.ItemRegistry;

public final class BLCreativeTabs {
    private static final CreativeTabBetweenlands BLOCKS = new TabBlocks();
    private static final CreativeTabBetweenlands ITEMS = new TabItems();
    private static final CreativeTabBetweenlands GEARS = new TabGears();
    private static final CreativeTabBetweenlands SPECIALS = new TabSpecialItems();
    private static final CreativeTabBetweenlands PLANTS = new TabPlants();
    private static final CreativeTabBetweenlands HERBLORE = new TabHerblore();

    // Check specific assignments before the general item and block tabs.
    private static final List<CreativeTabBetweenlands> ASSIGNMENT_ORDER =
            List.of(GEARS, SPECIALS, PLANTS, HERBLORE, ITEMS, BLOCKS);
    private static final Set<String> HIDDEN = Set.of(
            "barnacle_3_4", "bog_bean_stalk", "golden_club_stalk", "marsh_marigold_stalk", "middle_fruit_bush", "rope",
            "swamp_kelp", "swamp_reed", "swamp_reed_underwater");

    private BLCreativeTabs() {
    }

    public static List<CreativeTabBetweenlands> tabs() {
        return List.of(BLOCKS, ITEMS, GEARS, SPECIALS, PLANTS, HERBLORE);
    }

    static CreativeTabBetweenlands category(String path, Item item) {
        if (!HIDDEN.contains(path)) {
            var tabId = ItemRegistry.tab(path);
            if (tabId != null) {
                return switch (tabId) {
                    case BLOCKS -> BLOCKS;
                    case ITEMS -> ITEMS;
                    case GEARS -> GEARS;
                    case SPECIALS -> SPECIALS;
                    case PLANTS -> PLANTS;
                    case HERBLORE -> HERBLORE;
                    case HIDDEN -> null;
                };
            }
            for (CreativeTabBetweenlands tab : ASSIGNMENT_ORDER) {
                if (tab.matches(path, item)) {
                    return tab;
                }
            }
        }
        return null;
    }
}

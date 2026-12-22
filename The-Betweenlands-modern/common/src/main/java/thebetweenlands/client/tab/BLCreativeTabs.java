package thebetweenlands.client.tab;

import java.util.List;
import java.util.Set;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import thebetweenlands.common.registries.WorldgenRegistry;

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

    public static void register(WorldgenRegistry.Registrar<CreativeModeTab> registrar) {
        for (CreativeTabBetweenlands tab : List.of(BLOCKS, ITEMS, GEARS, SPECIALS, PLANTS, HERBLORE)) {
            registrar.register(tab.path(), tab::build);
        }
    }

    static CreativeTabBetweenlands category(String path, Item item) {
        if (!HIDDEN.contains(path)) {
            for (CreativeTabBetweenlands tab : ASSIGNMENT_ORDER) {
                if (tab.matches(path, item)) {
                    return tab;
                }
            }
        }
        return null;
    }
}

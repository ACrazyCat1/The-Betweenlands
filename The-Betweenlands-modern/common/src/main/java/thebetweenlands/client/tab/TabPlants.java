package thebetweenlands.client.tab;

import java.util.Set;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

final class TabPlants extends CreativeTabBetweenlands {
    private static final Set<String> PLANTS = Set.of(
            "arrow_arum", "black_hat_mushroom", "bladderwort_flower", "bladderwort_stalk", "blue_eyed_grass",
            "blue_iris", "bog_bean_flower", "boneset", "bottle_brush_grass", "broomsedge", "bulb_capped_mushroom",
            "button_bush", "cardinal_flower", "cattail", "cave_grass", "cave_moss", "copper_iris", "cryptweed",
            "dead_lichen", "dead_moss", "dead_weedwood_bush", "deep_water_coral", "edge_leaf", "edge_moss",
            "edge_shroom", "fallen_leaves", "flat_head_mushroom", "golden_club_flower", "hanger", "lichen",
            "marsh_hibiscus", "marsh_mallow", "marsh_marigold_flower", "middle_fruit_bush_seeds",
            "milkweed", "mire_coral", "moss", "nesting_block_bones", "nesting_block_sticks", "nettle",
            "nettle_flowered", "pale_grass", "phragmites", "pickerel_weed", "pitcher_plant", "poison_ivy",
            "rotbulb", "shoots", "sludgecreep", "soft_rush", "string_roots", "sundew", "swamp_double_tallgrass",
            "swamp_kelp_item", "swamp_plant", "swamp_reed_item", "swamp_tallgrass", "tall_cattail",
            "tall_sludgecreep", "thorns", "venus_fly_trap", "volarpad", "water_weeds", "weedwood_bush",
            "weeping_blue");

    TabPlants() {
        super("plants", "mire_coral", () -> Items.TUBE_CORAL);
    }

    @Override
    boolean matches(String path, Item item) {
        return PLANTS.contains(path) || path.startsWith("sapling_");
    }
}

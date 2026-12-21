package thebetweenlands.common.registries;

import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import thebetweenlands.common.block.terrain.BlockLifeCrystalStalactite;

public final class CreativeTabRegistry {
    private static final Set<String> PLANTS = Set.of(
            "arrow_arum", "black_hat_mushroom", "bladderwort_flower", "bladderwort_stalk", "blue_eyed_grass",
            "blue_iris", "bog_bean_flower", "boneset", "bottle_brush_grass", "broomsedge", "bulb_capped_mushroom",
            "button_bush", "cardinal_flower", "cattail", "cave_grass", "cave_moss", "copper_iris", "cryptweed",
            "dead_lichen", "dead_moss", "dead_weedwood_bush", "deep_water_coral", "edge_leaf", "edge_moss",
            "edge_shroom", "fallen_leaves", "flat_head_mushroom", "golden_club_flower", "hanger", "lichen",
            "log_rotten_bark", "marsh_hibiscus", "marsh_mallow", "marsh_marigold_flower", "middle_fruit_bush_seeds",
            "milkweed", "mire_coral", "moss", "nesting_block_bones", "nesting_block_sticks", "nettle",
            "nettle_flowered", "pale_grass", "phragmites", "pickerel_weed", "pitcher_plant", "poison_ivy",
            "rotbulb", "shoots", "sludgecreep", "soft_rush", "string_roots", "sundew", "swamp_double_tallgrass",
            "swamp_kelp_item", "swamp_plant", "swamp_reed_item", "swamp_tallgrass", "tall_cattail",
            "tall_sludgecreep", "thorns", "venus_fly_trap", "volarpad", "water_weeds", "weedwood_bush",
            "weeping_blue");
    private static final Set<String> HIDDEN = Set.of(
            "barnacle_3_4", "bog_bean_stalk", "golden_club_stalk", "marsh_marigold_stalk", "rope",
            "swamp_kelp", "swamp_reed", "swamp_reed_underwater");

    private CreativeTabRegistry() {
    }

    public static void register(WorldgenRegistry.Registrar<CreativeModeTab> registrar) {
        for (Tab tab : Tab.values()) {
            registrar.register(tab.path, () -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
                    .title(Component.translatable("itemGroup.thebetweenlands." + tab.path))
                    .icon(() -> BuiltInRegistries.ITEM.getOptional(BlockRegistry.id(tab.icon))
                            .orElseGet(() -> tab.fallback.get().asItem()).getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        for (Item item : BuiltInRegistries.ITEM) {
                            ResourceLocation id = BuiltInRegistries.ITEM.getKey(item);
                            if (id.getNamespace().equals(BlockRegistry.MOD_ID)
                                    && item.isEnabled(parameters.enabledFeatures())
                                    && category(id.getPath(), item) == tab) {
                                output.accept(item);
                                if (id.getPath().equals("life_crystal_stalactite")) {
                                    output.accept(BlockLifeCrystalStalactite.oreStack(item));
                                }
                            }
                        }
                    })
                    .build());
        }
    }

    private static Tab category(String path, Item item) {
        if (HIDDEN.contains(path)) {
            return null;
        }
        if (PLANTS.contains(path) || path.startsWith("sapling_") || path.startsWith("log_")
                && !path.startsWith("log_rotten_bark_carved_")) {
            return Tab.PLANTS;
        }
        return switch (path) {
            case "sickle", "syrmorite_shears", "valonite_pickaxe" -> Tab.GEAR;
            case "astatos" -> Tab.SPECIAL;
            case "items_plant_drop", "items_crushed", "ground_generic_leaf" -> Tab.HERBLORE;
            case "barnacle_1_2", "betweenstone_pebble", "flat_head_mushroom_item", "bulb_capped_mushroom_item" ->
                    Tab.ITEMS;
            default -> item instanceof BucketItem ? Tab.GEAR : item instanceof BlockItem ? Tab.BLOCKS : Tab.ITEMS;
        };
    }

    private enum Tab {
        BLOCKS("block", "swamp_grass", () -> Items.GRASS_BLOCK),
        ITEMS("item", "swamp_talisman_0", () -> Items.PRISMARINE_SHARD),
        GEAR("gear", "valonite_pickaxe", () -> BuiltInRegistries.ITEM.get(BlockRegistry.id("sickle"))),
        SPECIAL("special", "astatos", () -> Items.MUSIC_DISC_13),
        PLANTS("plants", "mire_coral", () -> Items.TUBE_CORAL),
        HERBLORE("herblore", "ground_generic_leaf", () -> BuiltInRegistries.ITEM.get(BlockRegistry.id("items_plant_drop")));

        private final String path;
        private final String icon;
        private final Supplier<ItemLike> fallback;

        Tab(String path, String icon, Supplier<ItemLike> fallback) {
            this.path = path;
            this.icon = icon;
            this.fallback = fallback;
        }
    }
}

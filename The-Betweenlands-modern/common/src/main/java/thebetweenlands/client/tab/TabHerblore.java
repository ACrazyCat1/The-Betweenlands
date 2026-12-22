package thebetweenlands.client.tab;

import java.util.Set;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import thebetweenlands.common.registries.BlockRegistry;

final class TabHerblore extends CreativeTabBetweenlands {
    private static final Set<String> INGREDIENTS = Set.of("items_plant_drop", "items_crushed", "ground_generic_leaf");

    TabHerblore() {
        super("herblore", "ground_generic_leaf",
                () -> BuiltInRegistries.ITEM.get(BlockRegistry.id("items_plant_drop")));
    }

    @Override
    boolean matches(String path, Item item) {
        return INGREDIENTS.contains(path);
    }
}

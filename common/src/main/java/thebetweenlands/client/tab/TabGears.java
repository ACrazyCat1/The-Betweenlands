package thebetweenlands.client.tab;

import java.util.Set;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import thebetweenlands.common.registries.BlockRegistry;

final class TabGears extends CreativeTabBetweenlands {
    private static final Set<String> TOOLS = Set.of("sickle", "syrmorite_shears", "valonite_pickaxe");

    TabGears() {
        super("gear", "valonite_pickaxe", () -> BuiltInRegistries.ITEM.get(BlockRegistry.id("sickle")));
    }

    @Override
    boolean matches(String path, Item item) {
        return item instanceof BucketItem || TOOLS.contains(path);
    }
}

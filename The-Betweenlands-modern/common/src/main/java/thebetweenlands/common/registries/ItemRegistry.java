package thebetweenlands.common.registries;

import java.util.function.BiConsumer;
import java.util.function.Supplier;
import net.minecraft.world.item.Item;

public final class ItemRegistry {
    private ItemRegistry() {
    }

    public static void register(BiConsumer<String, Supplier<Item>> registrar) {
        PlantItems.register(registrar);
        registrar.accept("slimy_bone", () -> new Item(new Item.Properties()));
    }
}

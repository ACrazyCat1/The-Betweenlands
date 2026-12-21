package thebetweenlands.common.registries;

import java.util.function.BiConsumer;
import java.util.function.Supplier;
import net.minecraft.world.item.Item;

final class ItemRegistry {
    private ItemRegistry() {
    }

    static void preInit(BiConsumer<String, Supplier<Item>> registrar) {
        PlantItems.register(registrar);
    }
}

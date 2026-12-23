package thebetweenlands.common.registries;

import java.util.function.BiConsumer;
import java.util.function.Supplier;
import net.minecraft.world.item.Item;
import thebetweenlands.common.item.ItemCritter;
import thebetweenlands.common.item.ItemNet;

public final class ItemRegistry {
    private ItemRegistry() {
    }

    public static void register(BiConsumer<String, Supplier<Item>> registrar) {
        PlantItems.register(registrar);
        EntityRegistry.registerEggs(registrar);
        registrar.accept("net", ItemNet::new);
        registrar.accept("critter", ItemCritter::new);
        registrar.accept("sap_spit", () -> new Item(new Item.Properties()));
        registrar.accept("life_crystal", () -> new Item(new Item.Properties().durability(128)));
        registrar.accept("slimy_bone", () -> new Item(new Item.Properties()));
    }
}

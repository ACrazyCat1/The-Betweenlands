package thebetweenlands.common.registries;

import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.level.block.Block;
import thebetweenlands.common.item.SickleItem;
import thebetweenlands.common.item.SiltCrabClawItem;

public final class PlantItems {
    private PlantItems() {
    }

    public static void register(BiConsumer<String, Supplier<Item>> registrar) {
        registrar.accept("swamp_reed", () -> new BlockItem(WorldgenRegistry.block("swamp_reed"), new Item.Properties()) {
            @Override
            public void registerBlocks(Map<Block, Item> blockItems, Item item) {
                // Preserve existing stacks without replacing the block's primary item.
            }
        });
        registrar.accept("items_plant_drop", () -> new Item(new Item.Properties()));
        registrar.accept("items_misc", () -> new Item(new Item.Properties()));
        registrar.accept("sap_ball", () -> new Item(new Item.Properties()
                .food(new FoodProperties.Builder().alwaysEdible().build())));
        registrar.accept("sickle", () -> new SickleItem(new Item.Properties().durability(2500)));
        registrar.accept("syrmorite_shears", () -> new ShearsItem(new Item.Properties().durability(238)));
        registrar.accept("silt_crab_claw", () -> new SiltCrabClawItem(new Item.Properties()
                .food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.6F).build())));
    }
}

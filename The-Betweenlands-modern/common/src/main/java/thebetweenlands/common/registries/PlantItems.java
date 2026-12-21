package thebetweenlands.common.registries;

import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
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
        registerBlockAlias(registrar, "swamp_reed");
        registerBlockAlias(registrar, "swamp_kelp");
        registrar.accept("betweenstone_pebble", () -> new BlockItem(WorldgenRegistry.block("betweenstone_pebble_pile"), new Item.Properties()) {
            @Override
            public String getDescriptionId() {
                return "item.thebetweenlands.betweenstone_pebble";
            }

            @Override
            public void registerBlocks(Map<Block, Item> blockItems, Item item) {
                // Pebbles place piles without replacing the existing pile item ID.
            }
        });
        registrar.accept("tangled_root", () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                .alwaysEdible().build())) {
            @Override
            public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity consumer) {
                if (!level.isClientSide) {
                    consumer.removeAllEffects();
                }
                return super.finishUsingItem(stack, level, consumer);
            }
        });
        registrar.accept("barnacle", () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                .nutrition(1).saturationModifier(0.2F).build())));
        registrar.accept("items_plant_drop", () -> new Item(new Item.Properties()));
        registrar.accept("items_misc", () -> new Item(new Item.Properties()));
        registrar.accept("sap_ball", () -> new Item(new Item.Properties()
                .food(new FoodProperties.Builder().alwaysEdible().build())));
        registrar.accept("sickle", () -> new SickleItem(new Item.Properties().durability(2500)));
        registrar.accept("syrmorite_shears", () -> new ShearsItem(new Item.Properties().durability(238)));
        registrar.accept("silt_crab_claw", () -> new SiltCrabClawItem(new Item.Properties()
                .food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.6F).build())));
    }

    private static void registerBlockAlias(BiConsumer<String, Supplier<Item>> registrar, String name) {
        registrar.accept(name, () -> new BlockItem(WorldgenRegistry.block(name), new Item.Properties()) {
            @Override
            public void registerBlocks(Map<Block, Item> blockItems, Item item) {
                // Preserve existing stacks without replacing the block's primary item.
            }
        });
    }
}

package thebetweenlands.common.registries;

import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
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
        registrar.accept("flat_head_mushroom_item", () -> mushroomFood("flat_head_mushroom", new FoodProperties.Builder()
                .effect(new MobEffectInstance(MobEffects.HUNGER, 500, 1), 1)));
        registrar.accept("bulb_capped_mushroom_item", () -> mushroomFood("bulb_capped_mushroom", new FoodProperties.Builder()
                .effect(new MobEffectInstance(MobEffects.CONFUSION, 200, 1), 1)
                .effect(new MobEffectInstance(MobEffects.NIGHT_VISION, 200, 1), 1)));
        registrar.accept("middle_fruit", () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                .nutrition(6).saturationModifier(0.6F).build())));
        registrar.accept("middle_fruit_bush_seeds", () -> new Item(new Item.Properties()));
        registrar.accept("weeping_blue_petal", () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                .nutrition(1).saturationModifier(1.0F).alwaysEdible().build())));
        registrar.accept("spirit_fruit", () -> new Item(new Item.Properties().rarity(Rarity.RARE).food(new FoodProperties.Builder()
                .nutrition(4).saturationModifier(1.2F).alwaysEdible()
                .effect(new MobEffectInstance(MobEffects.REGENERATION, 100, 1), 1)
                .effect(new MobEffectInstance(MobEffects.ABSORPTION, 2400), 1).build())) {
            @Override
            public boolean isFoil(ItemStack stack) {
                return true;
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

    private static BlockItem mushroomFood(String block, FoodProperties.Builder food) {
        return new BlockItem(WorldgenRegistry.block(block), new Item.Properties().food(food
                .nutrition(3).saturationModifier(0.6F).build())) {
            @Override
            public String getDescriptionId() {
                return "item.thebetweenlands." + block + "_item.name";
            }

            @Override
            public void registerBlocks(Map<Block, Item> blockItems, Item item) {
                // Keep the separate block item for pick-block and the creative inventory.
            }
        };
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

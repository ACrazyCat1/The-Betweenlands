package thebetweenlands.common.tile;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import thebetweenlands.common.inventory.container.StationInventory;
import thebetweenlands.common.item.LegacyItem;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.ItemRegistry;

public final class FurnaceProcessing {
    private FurnaceProcessing() {}

    public static int fuel(ItemStack stack) {
        if (stack.isEmpty()) return 0;
        if (stack.is(ItemRegistry.ITEMS_MISC.get())) return switch (LegacyItem.metadata(stack)) {
            case 18 -> 1600;
            case 20 -> 100;
            case 45 -> 20000;
            default -> 0;
        };
        if (BuiltInRegistries.ITEM.getKey(stack.getItem()).equals(BlockRegistry.id("log_hearthgrove"))) {
            return LegacyItem.metadata(stack) == 1 ? 4800 : 800;
        }
        return AbstractFurnaceBlockEntity.getFuel().getOrDefault(stack.getItem(), 0);
    }

    // Per chamber, synchronize cook ticks, remaining burn ticks and original burn duration.
    public static void tick(ServerLevel level, StationInventory furnace) {
        for (int chamber = 0; chamber < furnace.getContainerSize() / 4; chamber++) {
            int slot = chamber * 4;
            int field = chamber * 3;
            int burn = Math.max(0, furnace.get(field + 1) - 1);
            furnace.set(field + 1, burn);
            ItemStack input = furnace.getItem(slot);
            ItemStack fuel = furnace.getItem(slot + 1);
            ItemStack output = furnace.getItem(slot + 2);
            if (input.isEmpty() || burn == 0 && fuel.isEmpty()) {
                furnace.set(field, 0);
                continue;
            }
            var ingredient = new SingleRecipeInput(input);
            var recipe = level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, ingredient, level);
            ItemStack result = recipe.map(r -> r.value().assemble(ingredient, level.registryAccess())).orElse(ItemStack.EMPTY);
            if (result.isEmpty() || !output.isEmpty() && (!ItemStack.isSameItemSameComponents(result, output)
                    || output.getCount() + result.getCount() > output.getMaxStackSize())) {
                furnace.set(field, 0);
                continue;
            }
            if (burn == 0) {
                burn = fuel(fuel);
                furnace.set(field + 1, burn);
                furnace.set(field + 2, burn);
                if (burn <= 0) {
                    furnace.set(field, 0);
                    continue;
                }
                var remainder = fuel.getItem().getCraftingRemainingItem();
                fuel.shrink(1);
                if (fuel.isEmpty() && remainder != null) furnace.setItem(slot + 1, new ItemStack(remainder));
            }
            int cook = furnace.get(field) + 1;
            if (cook < 200) {
                furnace.set(field, cook);
                continue;
            }
            furnace.set(field, 0);
            if (output.isEmpty()) furnace.setItem(slot + 2, result);
            else output.grow(result.getCount());
            ItemStack flux = furnace.getItem(slot + 3);
            if (!flux.isEmpty() && ItemRegistry.isIngotFromOre(input, result)) {
                var product = furnace.getItem(slot + 2);
                if (level.random.nextInt(3) == 0 && product.getCount() < product.getMaxStackSize()) product.grow(1);
                flux.shrink(1);
            }
            input.shrink(1);
            furnace.setChanged();
        }
    }
}

package thebetweenlands.common.registries;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import thebetweenlands.common.item.LegacyItem;
import thebetweenlands.common.registries.WorldgenRegistry.Registrar;

final class RecipeRegistry {
    private RecipeRegistry() {}

    // Vanilla ingredients only test item IDs. Keep the slot constraints alongside
    // the standard recipe so vanilla still handles patterns, results and categories.
    private static final RecipeSerializer<VariantCraft> SHAPED = serializer(
            RecipeSerializer.SHAPED_RECIPE, VariantCraft::new, r -> (ShapedRecipe) r.base, VariantCraft::variants);
    private static final RecipeSerializer<VariantCraft> SHAPELESS = serializer(
            RecipeSerializer.SHAPELESS_RECIPE, VariantCraft::new, r -> (ShapelessRecipe) r.base, VariantCraft::variants);
    // The vanilla furnace codec decodes a single item even when the JSON has a count.
    private static final MapCodec<VariantSmelting> FURNACE = RecordCodecBuilder.mapCodec(builder -> builder.group(
            Ingredient.CODEC_NONEMPTY.fieldOf("ingredient").forGetter(r -> r.getIngredients().getFirst()),
            ItemStack.STRICT_CODEC.fieldOf("result").forGetter(r -> r.getResultItem(net.minecraft.core.RegistryAccess.EMPTY)),
            Codec.FLOAT.fieldOf("experience").forGetter(VariantSmelting::getExperience),
            Codec.INT.fieldOf("cookingtime").forGetter(VariantSmelting::getCookingTime),
            Codec.STRING.listOf().fieldOf("variants").forGetter(r -> r.variants)
    ).apply(builder, VariantSmelting::new));
    private static final RecipeSerializer<VariantSmelting> SMELTING =
            new Serializer<>(FURNACE, ByteBufCodecs.fromCodecWithRegistries(FURNACE.codec()));

    static void register(Registrar<RecipeSerializer<?>> registrar) {
        SpecialCrafting.register(registrar);
        registrar.register("crafting_shaped", () -> SHAPED);
        registrar.register("crafting_shapeless", () -> SHAPELESS);
        registrar.register("smelting", () -> SMELTING);
    }

    private record Serializer<R extends Recipe<?>>(MapCodec<R> codec,
            StreamCodec<RegistryFriendlyByteBuf, R> streamCodec) implements RecipeSerializer<R> {}

    private static <B extends Recipe<?>, R extends Recipe<?>> RecipeSerializer<R> serializer(
            RecipeSerializer<B> vanilla, BiFunction<B, List<String>, R> create,
            Function<R, B> base, Function<R, List<String>> variants) {
        MapCodec<R> codec = RecordCodecBuilder.mapCodec(builder -> builder.group(
                vanilla.codec().forGetter(base),
                Codec.STRING.listOf().fieldOf("variants").forGetter(variants)
        ).apply(builder, create));
        return new Serializer<>(codec, StreamCodec.composite(vanilla.streamCodec(), base,
                ByteBufCodecs.STRING_UTF8.apply(ByteBufCodecs.list()), variants, create));
    }

    private static boolean accepts(ItemStack stack, String variant) {
        return switch (variant) {
            case "*", "oil_bucket" -> true;
            case "firefly" -> stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY)
                    .copyTag().getCompound("Entity").getString("id").equals("thebetweenlands:firefly");
            case "fish_oil" -> {
                var tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
                yield tag.getString("FluidName").equals("fish_oil") && tag.getInt("Amount") == 1000;
            }
            default -> {
                String meta = Integer.toString(LegacyItem.metadata(stack));
                if (!variant.contains("=")) yield variant.equals(meta);
                String prefix = net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(stack.getItem()) + "=";
                List<String> options = List.of(variant.split("[|]"));
                yield options.contains(prefix + meta) || options.contains(prefix + "*");
            }
        };
    }

    private record VariantCraft(CraftingRecipe base, List<String> variants) implements CraftingRecipe {
        VariantCraft {
            if (variants.size() != base.getIngredients().size()) throw new IllegalArgumentException("Wrong variant count");
        }

        @Override
        public boolean matches(CraftingInput input, Level level) {
            if (!base.matches(input, level)) return false;
            if (base instanceof ShapedRecipe) return shaped(input, false) || shaped(input, true);
            return shapeless(input, 0, 0);
        }

        private boolean shaped(CraftingInput input, boolean mirror) {
            for (int i = 0; i < variants.size(); i++) {
                int slot = mirror ? i + input.width() - 1 - 2 * (i % input.width()) : i;
                if (!matchesSlot(input.getItem(slot), i)) return false;
            }
            return true;
        }

        // Try alternative assignments when both a wildcard and a specific variant fit.
        private boolean shapeless(CraftingInput input, int index, int used) {
            if (index == variants.size()) return true;
            for (int i = 0; i < input.size(); i++) {
                int bit = 1 << i;
                if ((used & bit) == 0 && matchesSlot(input.getItem(i), index)
                        && shapeless(input, index + 1, used | bit)) return true;
            }
            return false;
        }

        private boolean matchesSlot(ItemStack stack, int index) {
            return getIngredients().get(index).test(stack) && accepts(stack, variants.get(index));
        }

        @Override
        public NonNullList<ItemStack> getRemainingItems(CraftingInput input) {
            var remaining = base.getRemainingItems(input);
            for (int i = 0; i < input.size(); i++) {
                ItemStack stack = input.getItem(i);
                if (stack.is(ItemRegistry.BL_BUCKET_FISH_OIL.get())) {
                    remaining.set(i, LegacyItem.setMetadata(new ItemStack(ItemRegistry.BL_BUCKET.get()), LegacyItem.metadata(stack)));
                }
            }
            return remaining;
        }

        public RecipeSerializer<?> getSerializer() { return base instanceof ShapedRecipe ? SHAPED : SHAPELESS; }
        public CraftingBookCategory category() { return base.category(); }
        public NonNullList<Ingredient> getIngredients() { return base.getIngredients(); }
        public boolean canCraftInDimensions(int width, int height) { return base.canCraftInDimensions(width, height); }
        public ItemStack getResultItem(HolderLookup.Provider lookup) { return base.getResultItem(lookup); }
        public ItemStack assemble(CraftingInput input, HolderLookup.Provider lookup) { return base.assemble(input, lookup); }
    }

    private static final class VariantSmelting extends SmeltingRecipe {
        private final List<String> variants;

        VariantSmelting(Ingredient input, ItemStack output, float experience, int time, List<String> variants) {
            super("", CookingBookCategory.MISC, input, output, experience, time);
            if (variants.size() != 1) throw new IllegalArgumentException("Expected one furnace variant");
            this.variants = variants;
        }

        public RecipeSerializer<?> getSerializer() { return SMELTING; }

        @Override
        public boolean matches(SingleRecipeInput input, Level level) {
            return super.matches(input, level) && accepts(input.item(), variants.getFirst());
        }
    }
}

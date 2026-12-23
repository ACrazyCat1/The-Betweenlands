package thebetweenlands.common.registries;

import java.util.Locale;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import thebetweenlands.common.registries.WorldgenRegistry.Registrar;

import static thebetweenlands.common.item.LegacyItem.metadata;
import static thebetweenlands.common.item.LegacyItem.setMetadata;
import static thebetweenlands.common.registries.ItemRegistry.*;

final class SpecialCrafting extends CustomRecipe {
    private enum Kind {
        RECIPE_CIRCLE_GEMS, RECIPE_COATING, RECIPE_PLANT_TONIC, RECIPE_MUMMY_BAIT, RECIPE_MARSH_RUNNER_BOOTS,
        RECIPE_BOOK_MERGE, HEARTHGROVE_LOG_TARRING, SAP_SPIT_CLEAN_TOOL, RECIPE_FISH_BAIT,
        RECIPE_STAINED_GLASS, RECIPE_STAINED_SHINGLES, RECIPE_STAINED_SAMITE, RECIPE_REED_MAT_COLORED,
        RECIPE_COLORED_ITEM_FRAME, RECIPE_COLORED_LURKER_SKIN_POUCH, RECIPE_LURKER_SKIN_POUCH_UPGRADE,
        RECIPE_LIFE_CRYSTAL, RECIPE_ASPECT_VIAL, RECIPE_RENAME_ITEMS, CLEAR_BONE_WAYFINDER,
        FISHING_ROD_WORM_ADD, OLMLETTE_MIXTURE, GRAPPLING_HOOK_UPGRADE;

        final SimpleCraftingRecipeSerializer<SpecialCrafting> serializer =
                new SimpleCraftingRecipeSerializer<>(category -> new SpecialCrafting(category, this));
    }

    static void register(Registrar<RecipeSerializer<?>> registrar) {
        for (Kind kind : Kind.values()) {
            registrar.register(kind.name().toLowerCase(Locale.ROOT), () -> kind.serializer);
        }
    }

    private final Kind kind;

    private SpecialCrafting(CraftingBookCategory category, Kind kind) {
        super(category);
        this.kind = kind;
    }

    @Override
    public RecipeSerializer<?> getSerializer() { return kind.serializer; }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return switch (kind) {
            case RECIPE_STAINED_GLASS, RECIPE_STAINED_SHINGLES, RECIPE_STAINED_SAMITE,
                 RECIPE_REED_MAT_COLORED, RECIPE_LURKER_SKIN_POUCH_UPGRADE -> width >= 3 && height >= 3;
            case CLEAR_BONE_WAYFINDER, RECIPE_ASPECT_VIAL -> width * height >= 1;
            case OLMLETTE_MIXTURE -> width * height >= 6;
            case GRAPPLING_HOOK_UPGRADE -> width * height >= 4;
            default -> width * height >= 2;
        };
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        return !assemble(input, level.registryAccess()).isEmpty();
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider lookup) {
        if (!canCraftInDimensions(input.width(), input.height())) return ItemStack.EMPTY;
        return switch (kind) {
            case RECIPE_STAINED_GLASS -> stain(input, "filtered_silt_glass", "filtered_silt_glass_stained");
            case RECIPE_STAINED_SHINGLES -> stain(input, "mud_brick_shingles", "mud_brick_shingle_stained");
            case RECIPE_STAINED_SAMITE -> stain(input, "samite", "samite");
            case RECIPE_REED_MAT_COLORED -> stain(input, "reed_mat", "reed_mat_colored");
            case RECIPE_LURKER_SKIN_POUCH_UPGRADE -> upgradePouch(input);
            case RECIPE_LIFE_CRYSTAL, GRAPPLING_HOOK_UPGRADE -> adjustDamage(input, null);
            case RECIPE_CIRCLE_GEMS -> ComponentCrafting.gem(input);
            case RECIPE_BOOK_MERGE -> ComponentCrafting.books(input);
            case RECIPE_FISH_BAIT -> ComponentCrafting.bait(input);
            case RECIPE_COATING, SAP_SPIT_CLEAN_TOOL -> ComponentCrafting.treat(input, kind == Kind.RECIPE_COATING, null);
            case RECIPE_MUMMY_BAIT, RECIPE_MARSH_RUNNER_BOOTS -> ComponentCrafting.aspect(input, kind == Kind.RECIPE_MARSH_RUNNER_BOOTS, null);
            case RECIPE_PLANT_TONIC, HEARTHGROVE_LOG_TARRING -> ComponentCrafting.bucket(input, kind == Kind.HEARTHGROVE_LOG_TARRING, null);
            case OLMLETTE_MIXTURE -> mixture(input);
            case CLEAR_BONE_WAYFINDER, RECIPE_ASPECT_VIAL -> empty(input);
            default -> combine(input);
        };
    }

    private static ItemStack stain(CraftingInput input, String from, String to) {
        if (input.size() != 9 || !input.getItem(4).is(DYE.get())) return ItemStack.EMPTY;
        Item block = BuiltInRegistries.ITEM.get(BlockRegistry.id(from));
        for (int i = 0; i < 9; i++) {
            if (i != 4 && !input.getItem(i).is(block)) return ItemStack.EMPTY;
        }
        return setMetadata(new ItemStack(BuiltInRegistries.ITEM.get(BlockRegistry.id(to)), 8), metadata(input.getItem(4)));
    }

    static boolean misc(ItemStack stack, int id) {
        return stack.is(ITEMS_MISC.get()) && metadata(stack) == id;
    }

    private static ItemStack upgradePouch(CraftingInput input) {
        if (input.size() != 9) return ItemStack.EMPTY;
        ItemStack pouch = input.getItem(4).copyWithCount(1);
        if (!pouch.is(LURKER_SKIN_POUCH.get()) || pouch.getDamageValue() >= pouch.getMaxDamage()) return ItemStack.EMPTY;
        for (int i = 0; i < 9; i++) {
            if (i != 4 && !misc(input.getItem(i), 4)) return ItemStack.EMPTY;
        }
        pouch.setDamageValue(pouch.getDamageValue() + 1);
        return pouch;
    }

    private ItemStack empty(CraftingInput input) {
        if (input.ingredientCount() != 1) return ItemStack.EMPTY;
        ItemStack stack = input.getItem(0).copyWithCount(1);
        if (kind == Kind.RECIPE_ASPECT_VIAL && stack.is(ASPECT_VIAL.get())) {
            return setMetadata(new ItemStack(DENTROTHYST_VIAL.get()), metadata(stack) == 1 ? 2 : 0);
        }
        if (kind != Kind.CLEAR_BONE_WAYFINDER || !stack.is(BONE_WAYFINDER.get())) return ItemStack.EMPTY;
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.remove("link"));
        return stack;
    }

    private ItemStack combine(CraftingInput input) {
        if (input.ingredientCount() != 2) return ItemStack.EMPTY;
        ItemStack target = ItemStack.EMPTY;
        ItemStack addition = ItemStack.EMPTY;
        for (ItemStack stack : input.items()) {
            if (stack.isEmpty()) continue;
            boolean additive = switch (kind) {
                case RECIPE_RENAME_ITEMS -> stack.is(BL_NAME_TAG.get());
                case FISHING_ROD_WORM_ADD -> stack.is(TINY_SLUDGE_WORM.get()) || stack.is(TINY_SLUDGE_WORM_HELPER.get());
                default -> stack.is(DYE.get());
            };
            if (additive) addition = stack;
            else target = stack.copyWithCount(1);
        }
        if (target.isEmpty() || addition.isEmpty()) return ItemStack.EMPTY;
        var tag = target.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        int color = metadata(addition);
        switch (kind) {
            case RECIPE_RENAME_ITEMS -> {
                if (!addition.has(DataComponents.CUSTOM_NAME)) return ItemStack.EMPTY;
                target.set(DataComponents.CUSTOM_NAME, addition.getHoverName());
            }
            case FISHING_ROD_WORM_ADD -> {
                if (!target.is(WEEDWOOD_FISHING_ROD.get()) || tag.getBoolean("baited")) return ItemStack.EMPTY;
                CustomData.update(DataComponents.CUSTOM_DATA, target, data -> data.putBoolean("baited", true));
            }
            case RECIPE_COLORED_ITEM_FRAME -> {
                if (!target.is(ITEM_FRAME.get()) || metadata(target) != 7) return ItemStack.EMPTY;
                return setMetadata(new ItemStack(ITEM_FRAME.get()), color);
            }
            case RECIPE_COLORED_LURKER_SKIN_POUCH -> {
                if (!target.is(LURKER_SKIN_POUCH.get()) || (!tag.isEmpty() && tag.getInt("type") != 7)) return ItemStack.EMPTY;
                CustomData.update(DataComponents.CUSTOM_DATA, target, data -> data.putInt("type", color));
            }
            default -> throw new IllegalStateException(kind.name());
        }
        return target;
    }

    private static ItemStack mixture(CraftingInput input) {
        int eggs = 0;
        boolean flat = false, black = false, stick = false, bowl = false;
        for (ItemStack stack : input.items()) {
            if (stack.is(OLM_EGG_RAW.get())) eggs++;
            flat |= stack.is(FLAT_HEAD_MUSHROOM_ITEM.get());
            black |= stack.is(BLACK_HAT_MUSHROOM_ITEM.get());
            stick |= misc(stack, 20);
            bowl |= misc(stack, 22);
        }
        return eggs >= 2 && flat && black && stick && bowl
                ? setMetadata(new ItemStack(ITEMS_MISC.get()), 61) : ItemStack.EMPTY;
    }

    private ItemStack adjustDamage(CraftingInput input, NonNullList<ItemStack> remaining) {
        boolean crystal = kind == Kind.RECIPE_LIFE_CRYSTAL;
        ItemStack tool = ItemStack.EMPTY;
        int units = 0, teeth = 0;
        for (ItemStack stack : input.items()) {
            if (stack.isEmpty()) continue;
            if (stack.is((crystal ? LIFE_CRYSTAL : GRAPPLING_HOOK).get()) && tool.isEmpty()) tool = stack.copyWithCount(1);
            else if (stack.is((crystal ? WIGHT_HEART : SHAMBLER_TONGUE).get())) units++;
            else if (!crystal && misc(stack, 21)) teeth++;
            else return ItemStack.EMPTY;
        }
        if (tool.isEmpty()) return ItemStack.EMPTY;
        int damage = tool.getDamageValue(), max = tool.getMaxDamage();
        int used = crystal ? Math.min(units, Math.ceilDiv(damage * 8, max))
                : Math.min(Math.min(units, teeth / 2), Math.ceilDiv(max - damage, 3));
        if (used <= 0) return ItemStack.EMPTY;
        tool.setDamageValue(crystal ? Math.max(0, damage - Math.ceilDiv(used * max, 8)) : Math.min(max, damage + used * 3));
        if (remaining != null) {
            int usedTeeth = used * 2;
            for (int i = 0; i < input.size(); i++) {
                ItemStack stack = input.getItem(i);
                if (stack.is((crystal ? WIGHT_HEART : SHAMBLER_TONGUE).get()) && used-- <= 0
                        || misc(stack, 21) && usedTeeth-- <= 0) remaining.set(i, stack.copyWithCount(1));
            }
        }
        return tool;
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(CraftingInput input) {
        var remaining = super.getRemainingItems(input);
        switch (kind) {
            case RECIPE_COATING, SAP_SPIT_CLEAN_TOOL -> ComponentCrafting.treat(input, kind == Kind.RECIPE_COATING, remaining);
            case RECIPE_MUMMY_BAIT, RECIPE_MARSH_RUNNER_BOOTS -> ComponentCrafting.aspect(input, kind == Kind.RECIPE_MARSH_RUNNER_BOOTS, remaining);
            case RECIPE_PLANT_TONIC, HEARTHGROVE_LOG_TARRING -> ComponentCrafting.bucket(input, kind == Kind.HEARTHGROVE_LOG_TARRING, remaining);
            default -> {}
        }
        if (kind == Kind.RECIPE_LIFE_CRYSTAL || kind == Kind.GRAPPLING_HOOK_UPGRADE) adjustDamage(input, remaining);
        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);
            if (kind == Kind.OLMLETTE_MIXTURE && (misc(stack, 20) || misc(stack, 22))) {
                remaining.set(i, stack.copyWithCount(1));
            } else if (stack.is(DYE.get()) && kind.name().startsWith("RECIPE_") && kind != Kind.RECIPE_RENAME_ITEMS) {
                remaining.set(i, setMetadata(new ItemStack(ITEMS_MISC.get()), 22));
            }
        }
        return remaining;
    }
}

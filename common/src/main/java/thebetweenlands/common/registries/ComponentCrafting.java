package thebetweenlands.common.registries;

import java.util.LinkedHashMap;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.crafting.CraftingInput;

import static thebetweenlands.common.item.LegacyItem.metadata;
import static thebetweenlands.common.item.LegacyItem.setMetadata;
import static thebetweenlands.common.registries.ItemRegistry.*;
import static thebetweenlands.common.registries.SpecialCrafting.misc;

final class ComponentCrafting {
    private ComponentCrafting() {}

    private static CompoundTag data(ItemStack stack) {
        return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
    }

    private static ItemStack withData(ItemStack stack, CompoundTag tag) {
        ItemStack result = stack.copyWithCount(1);
        result.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
        return result;
    }

    static ItemStack bucket(CraftingInput input, boolean tar, NonNullList<ItemStack> remaining) {
        Item bucket = BuiltInRegistries.ITEM.get(BlockRegistry.id(tar ? "tar_bucket" : "swamp_water_bucket"));
        Item log = BuiltInRegistries.ITEM.get(BlockRegistry.id("log_hearthgrove"));
        int filled = -1, count = 0;
        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);
            if (stack.isEmpty()) continue;
            if (tar ? stack.is(log) && (metadata(stack) & 4) == 0 : stack.is(SAP_BALL.get())) {
                count++;
            } else if (filled == -1 && (stack.is(bucket) || stack.is(BL_BUCKET.get())
                    && data(stack).getString("FluidName").equals(tar ? "tar" : "swamp_water")
                    && data(stack).getInt("Amount") == 1000)) {
                filled = i;
            } else return ItemStack.EMPTY;
        }
        if (filled < 0 || count < 1 || count > (tar ? 8 : 1)) return ItemStack.EMPTY;
        ItemStack container = input.getItem(filled);
        if (remaining != null) {
            remaining.set(filled, !tar ? ItemStack.EMPTY : container.is(bucket) ? new ItemStack(Items.BUCKET)
                    : setMetadata(new ItemStack(BL_BUCKET.get()), metadata(container)));
        }
        return tar ? setMetadata(new ItemStack(log, count), 5)
                : setMetadata(new ItemStack(BL_BUCKET_PLANT_TONIC.get()), metadata(container));
    }

    static ItemStack bait(CraftingInput input) {
        ItemStack bait = ItemStack.EMPTY;
        int speed = 0, time = 0, range = 0;
        boolean glow = false, dim = false;
        for (ItemStack stack : input.items()) {
            if (stack.isEmpty()) continue;
            if (stack.is(FISH_BAIT.get()) && bait.isEmpty()) bait = stack;
            else if (misc(stack, 26)) time += 20;
            else if (stack.is(CRAB_STICK.get())) range++;
            else if (stack.is(SAP_SPIT.get())) range--;
            else if (stack.is(SLUDGE_BALL.get())) dim = true;
            else if (stack.is(ITEMS_CRUSHED.get())) {
                switch (metadata(stack)) {
                    case 61 -> speed++;
                    case 24 -> glow = true;
                    case 53 -> speed--;
                    case 10 -> time -= 20;
                    default -> { return ItemStack.EMPTY; }
                }
            } else return ItemStack.EMPTY;
        }
        if (bait.isEmpty() || glow && dim) return ItemStack.EMPTY;
        CompoundTag tag = data(bait);
        boolean glowing = tag.getBoolean("glowing");
        if (glow && glowing || dim && !glowing) return ItemStack.EMPTY;
        speed += tag.contains("sink_speed") ? tag.getInt("sink_speed") : 3;
        time += tag.contains("dissolve_time") ? tag.getInt("dissolve_time") : 200;
        range += tag.contains("range") ? tag.getInt("range") : 1;
        if (speed < 0 || time < 0 || range < 0) return ItemStack.EMPTY;
        tag.putInt("sink_speed", speed);
        tag.putInt("dissolve_time", time);
        tag.putInt("range", range);
        tag.putBoolean("glowing", glow || glowing && !dim);
        return withData(bait, tag);
    }

    static ItemStack books(CraftingInput input) {
        if (input.ingredientCount() < 2) return ItemStack.EMPTY;
        var discoveries = new LinkedHashMap<CompoundTag, ListTag>();
        for (ItemStack stack : input.items()) {
            if (stack.isEmpty()) continue;
            if (!stack.is(MANUAL_HL.get())) return ItemStack.EMPTY;
            for (Tag entry : data(stack).getList("discoveries", Tag.TAG_COMPOUND)) {
                CompoundTag key = (CompoundTag) entry;
                ListTag aspects = key.getList("aspects", Tag.TAG_COMPOUND);
                key.remove("aspects");
                ListTag merged = discoveries.computeIfAbsent(key, ignored -> new ListTag());
                for (Tag aspect : aspects) if (!merged.contains(aspect)) merged.add(aspect);
            }
        }
        ListTag list = new ListTag();
        discoveries.forEach((key, aspects) -> {
            CompoundTag entry = key.copy();
            entry.put("aspects", aspects);
            list.add(entry);
        });
        ItemStack result = new ItemStack(MANUAL_HL.get(), input.ingredientCount());
        CustomData.update(DataComponents.CUSTOM_DATA, result, tag -> tag.put("discoveries", list));
        return result;
    }

    static ItemStack aspect(CraftingInput input, boolean boots, NonNullList<ItemStack> remaining) {
        if (input.ingredientCount() != (boots ? 2 : 4)) return ItemStack.EMPTY;
        int vial = -1;
        boolean rubber = false, shimmer = false, heart = false, sludge = false;
        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);
            if (stack.is(ASPECT_VIAL.get())) vial = i;
            rubber |= stack.is(RUBBER_BOOTS.get());
            shimmer |= stack.is(SHIMMER_STONE.get());
            heart |= misc(stack, 25);
            sludge |= stack.is(SLUDGE_BALL.get());
        }
        if (vial < 0 || !(boots ? rubber : shimmer && heart && sludge)) return ItemStack.EMPTY;
        ItemStack stack = input.getItem(vial);
        CompoundTag tag = data(stack);
        for (Tag entry : tag.getCompound("blHerbloreAspects").getList("container", Tag.TAG_COMPOUND)) {
            CompoundTag aspect = (CompoundTag) entry;
            if (!aspect.getCompound("aspect").getString("type").equals(boots ? "Byrginaz" : "Armaniis")) continue;
            CompoundTag storage = aspect.getCompound("storage");
            int left = storage.getInt("dynamic") - 1000;
            if (left < 0) return ItemStack.EMPTY;
            if (remaining != null) {
                storage.putInt("dynamic", left);
                remaining.set(vial, left == 0 ? setMetadata(new ItemStack(DENTROTHYST_VIAL.get()), metadata(stack) == 1 ? 2 : 0)
                        : withData(stack, tag));
            }
            return new ItemStack((boots ? MARSH_RUNNER_BOOTS : MUMMY_BAIT).get());
        }
        return ItemStack.EMPTY;
    }

    // Most legacy gear still has a plain Item factory in the modern registry.
    private static boolean corrodible(ItemStack stack) {
        var id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        return id.getNamespace().equals("thebetweenlands") && id.getPath().matches(
                "(weedwood|bone|octine|valonite)_(sword|shovel|axe|pickaxe|greataxe)|sickle|simple_slingshot|"
                + "weedwood_bow|predator_bow|shockwave_sword|ancient_greatsword|ancient_battle_axe");
    }

    static ItemStack treat(CraftingInput input, boolean coat, NonNullList<ItemStack> remaining) {
        ItemStack tool = ItemStack.EMPTY;
        int count = 0;
        for (ItemStack stack : input.items()) {
            if (stack.isEmpty()) continue;
            if (coat ? misc(stack, 39) : stack.is(SAP_SPIT.get())) count++;
            else if (tool.isEmpty() && corrodible(stack)) tool = stack;
            else return ItemStack.EMPTY;
        }
        if (tool.isEmpty() || count == 0) return ItemStack.EMPTY;
        CompoundTag tag = data(tool);
        String key = coat ? "Coating" : "Corrosion";
        int old = tag.getInt(key);
        int needed = coat ? Math.ceilDiv(600 - old, 75) : Math.ceilDiv(old, 85);
        if (needed <= 0) return ItemStack.EMPTY;
        tag.putInt(key, coat ? Math.min(600, old + 75 * count) : Math.max(0, old - 85 * count));
        if (remaining != null) {
            for (int i = 0; i < input.size(); i++) {
                ItemStack stack = input.getItem(i);
                if ((coat ? misc(stack, 39) : stack.is(SAP_SPIT.get())) && needed-- <= 0) {
                    remaining.set(i, stack.copyWithCount(1));
                }
            }
        }
        return withData(tool, tag);
    }

    static ItemStack gem(CraftingInput input) {
        if (input.ingredientCount() != 2) return ItemStack.EMPTY;
        int gem = 0;
        ItemStack tool = ItemStack.EMPTY;
        for (ItemStack stack : input.items()) {
            if (stack.isEmpty()) continue;
            if (stack.is(AQUA_MIDDLE_GEM.get())) gem = 1;
            else if (stack.is(CRIMSON_MIDDLE_GEM.get())) gem = 2;
            else if (stack.is(GREEN_MIDDLE_GEM.get())) gem = 3;
            else tool = stack;
        }
        if (gem == 0 || tool.isEmpty()) return ItemStack.EMPTY;
        Item item = tool.getItem();
        var id = BuiltInRegistries.ITEM.getKey(item);
        boolean gear = id.getNamespace().equals("thebetweenlands") && !id.getPath().startsWith("amphibious_")
                && (corrodible(tool) || id.getPath().matches(".*_(helmet|chestplate|leggings|boots|mask|hat)|.*shield.*|amulet"));
        if (!gear && !(item instanceof ArmorItem || item instanceof SwordItem || item instanceof DiggerItem
                || item instanceof BowItem || item instanceof ShieldItem)) return ItemStack.EMPTY;
        CompoundTag tag = data(tool);
        int old = tag.getInt("Gem");
        if (old == gem) return ItemStack.EMPTY;
        tag.putInt("Gem", old != 0 && old % 3 + 1 == gem ? 0 : gem);
        return withData(tool, tag);
    }
}

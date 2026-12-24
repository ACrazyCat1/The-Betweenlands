package thebetweenlands.common.inventory;

import static net.minecraft.world.entity.EquipmentSlot.*;
import static thebetweenlands.common.registries.ItemRegistry.*;

import java.util.Set;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import thebetweenlands.common.item.LegacyItem;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.ItemRegistry;

public final class InventoryAmphibiousArmor extends InventoryItem {
    private static final String PREFIX = "thebetweenlands.amphibious_armor_";
    private final EquipmentSlot armorType;
    private final HolderLookup.Provider registries;
    private boolean pauseUpgradeDamageUpdates;
    private boolean useUpgradeFilter;

    public InventoryAmphibiousArmor(ItemStack armor, HolderLookup.Provider registries) {
        this(armor, registries, armorType(armor));
    }

    private InventoryAmphibiousArmor(ItemStack armor, HolderLookup.Provider registries, EquipmentSlot type) {
        super(armor, type == HEAD || type == FEET ? 3 : 5, armor.getHoverName());
        this.armorType = type;
        this.registries = registries;
    }

    private static EquipmentSlot armorType(ItemStack armor) {
        if (armor.is(AMPHIBIOUS_HELMET.get())) return HEAD;
        if (armor.is(AMPHIBIOUS_CHESTPLATE.get())) return CHEST;
        if (armor.is(AMPHIBIOUS_LEGGINGS.get())) return LEGS;
        if (armor.is(AMPHIBIOUS_BOOTS.get())) return FEET;
        throw new IllegalArgumentException("Expected amphibious armor");
    }

    private enum Upgrade {
        VISIBILITY(52, HEAD),
        THORNS(59, HEAD, CHEST, LEGS, FEET),
        DECAY_DECREASE(SAP_SPIT, 64, HEAD, CHEST, LEGS, FEET),
        MINING_SPEED(58, CHEST),
        BREATHING(53, HEAD, CHEST),
        MOVEMENT_SPEED(57, CHEST, LEGS, FEET),
        TOUGHNESS(55, HEAD, CHEST, LEGS, FEET),
        KNOCKBACK_RESISTANCE(4, CHEST, LEGS),
        BUOYANCY(51, CHEST, LEGS),
        FISH_SIGHT(null, 64, HEAD),
        ARMOR(54, HEAD, CHEST, LEGS, FEET),
        ASCENT_BOOST(AA_UPGRADE_LEAP, 64, LEGS),
        FISH_VORTEX(AA_UPGRADE_VORTEX, 256, CHEST),
        ELECTRIC(AA_UPGRADE_ELECTRIC, 256, CHEST),
        URCHIN(AA_UPGRADE_URCHIN, 256, CHEST),
        GLIDE(AA_UPGRADE_GLIDE, 256, CHEST),
        AQUA_GEM(AQUA_MIDDLE_GEM, 64, HEAD, CHEST, LEGS, FEET),
        GREEN_GEM(GREEN_MIDDLE_GEM, 64, HEAD, CHEST, LEGS, FEET),
        CRIMSON_GEM(CRIMSON_MIDDLE_GEM, 64, HEAD, CHEST, LEGS, FEET);

        final ItemRegistry item;
        final int metadata;
        final int maxDamage;
        final Set<EquipmentSlot> types;

        Upgrade(int metadata, EquipmentSlot... types) {
            this(ITEMS_MISC, metadata, 64, types);
        }

        Upgrade(ItemRegistry item, int maxDamage, EquipmentSlot... types) {
            this(item, -1, maxDamage, types);
        }

        Upgrade(ItemRegistry item, int metadata, int maxDamage, EquipmentSlot... types) {
            this.item = item;
            this.metadata = metadata;
            this.maxDamage = maxDamage;
            this.types = Set.of(types);
        }

        boolean matches(ItemStack stack) {
            if (this == FISH_SIGHT) return BuiltInRegistries.ITEM.getKey(stack.getItem()).equals(BlockRegistry.id("glowing_goop"));
            return stack.is(item.get()) && (metadata < 0 || LegacyItem.metadata(stack) == metadata);
        }

        boolean gem() {
            return this == AQUA_GEM || this == GREEN_GEM || this == CRIMSON_GEM;
        }
    }

    private Upgrade upgrade(ItemStack stack) {
        if (!stack.isEmpty()) {
            for (var upgrade : Upgrade.values()) {
                if (upgrade.types.contains(armorType) && upgrade.matches(stack)) return upgrade;
            }
        }
        return null;
    }

    @Override
    public int getMaxStackSize() {
        return 3;
    }

    private static CompoundTag data(ItemStack stack) {
        return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
    }

    private static void clearStoredDamage(ItemStack stack) {
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> {
            tag.remove(PREFIX + "upgrade_damage");
            tag.remove(PREFIX + "upgrade_max_damage");
            tag.remove(PREFIX + "upgrade_damage_uid");
            tag.remove(PREFIX + "upgrade_had_no_nbt");
        });
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        var incoming = upgrade(stack);
        if (incoming == null || slot < 0 || slot >= getContainerSize()) return false;
        var current = getItem(slot);
        if (!current.isEmpty() && (!ItemStack.isSameItemSameComponents(current, stack)
                || data(stack).getInt(PREFIX + "upgrade_damage") != 0)) return false;
        if (useUpgradeFilter) {
            var filter = filter(slot);
            if (!filter.isEmpty()) {
                var copy = stack.copyWithCount(1);
                clearStoredDamage(copy);
                if (!ItemStack.matches(filter, copy)) return false;
            }
        }
        if (incoming.gem()) {
            for (var other : getItems()) {
                var existing = upgrade(other);
                if (existing != null && existing.gem() && existing != incoming) return false;
            }
        }
        return true;
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        CustomData.update(DataComponents.CUSTOM_DATA, getInventoryItemStack(), tag -> {
            if (!pauseUpgradeDamageUpdates && getItem(slot).isEmpty()) {
                var upgrade = upgrade(stack);
                int max = upgrade == null ? 0 : upgrade.maxDamage;
                var damage = new CompoundTag();
                damage.putInt("maxDamage", max);
                damage.putInt("damage", Math.clamp(data(stack).getInt(PREFIX + "upgrade_damage"), 0, max));
                tag.put(PREFIX + "damage." + slot, damage);
                if (upgrade != null) clearStoredDamage(stack);
            }
            if (!stack.isEmpty()) {
                var filter = stack.copyWithCount(1);
                clearStoredDamage(filter);
                tag.put(PREFIX + "upgrade_filters." + slot, filter.save(registries));
            }
        });
        super.setItem(slot, stack);
    }

    @Override
    public void setChanged() {
        var counts = new CompoundTag();
        for (var stack : getItems()) {
            var upgrade = upgrade(stack);
            if (upgrade != null) {
                String id = "thebetweenlands:" + upgrade.name().toLowerCase(java.util.Locale.ROOT);
                counts.putInt(id, counts.getInt(id) + 1);
            }
        }
        CustomData.update(DataComponents.CUSTOM_DATA, getInventoryItemStack(), tag -> tag.put(PREFIX + "upgrades", counts));
        super.setChanged();
    }

    public ItemStack filter(int slot) {
        return ItemStack.parseOptional(registries, data(getInventoryItemStack()).getCompound(PREFIX + "upgrade_filters." + slot));
    }

    public int damage(int slot) {
        return data(getInventoryItemStack()).getCompound(PREFIX + "damage." + slot).getInt("damage");
    }

    public float damageFraction(int slot) {
        var value = data(getInventoryItemStack()).getCompound(PREFIX + "damage." + slot);
        return value.getInt("damage") / (float) Math.max(1, value.getInt("maxDamage"));
    }

    public ItemStack damagedUpgrade(int slot) {
        var result = getItem(slot).copyWithCount(1);
        var upgrade = upgrade(result);
        int damage = damage(slot);
        if (upgrade != null && damage > 0) {
            CustomData.update(DataComponents.CUSTOM_DATA, result, tag -> {
                tag.putInt(PREFIX + "upgrade_damage", damage);
                tag.putInt(PREFIX + "upgrade_max_damage", upgrade.maxDamage);
                tag.putLong(PREFIX + "upgrade_damage_uid", java.util.concurrent.ThreadLocalRandom.current().nextLong());
            });
        }
        return result;
    }

    @Override
    public ItemStack removeItem(int slot, int count) {
        int available = getItem(slot).getCount();
        if (available == 0 || count <= 0 || damage(slot) == 0) return super.removeItem(slot, count);
        if (available > 1) return super.removeItem(slot, Math.min(count, available - 1));
        var result = damagedUpgrade(slot);
        CustomData.update(DataComponents.CUSTOM_DATA, getInventoryItemStack(), tag -> tag.remove(PREFIX + "damage." + slot));
        super.removeItem(slot, 1);
        return result;
    }

    public void setPauseUpgradeDamageUpdates(boolean pause) {
        pauseUpgradeDamageUpdates = pause;
    }

    public void setUseUpgradeFilter(boolean use) {
        useUpgradeFilter = use;
    }
}

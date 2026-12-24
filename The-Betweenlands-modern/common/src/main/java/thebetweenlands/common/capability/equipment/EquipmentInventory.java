package thebetweenlands.common.capability.equipment;

import java.util.EnumMap;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.GameRules;
import thebetweenlands.common.inventory.InventoryEquipment;
import thebetweenlands.common.inventory.InventoryEquipmentAmulets;
import thebetweenlands.common.item.EquipmentItem;
import thebetweenlands.common.item.ItemRingOfRecruitment;

public final class EquipmentInventory {
    public interface Holder {
        EquipmentInventory betweenlands$equipment();
        void betweenlands$publishEquipment(CompoundTag tag);
    }

    public static final String KEY = "thebetweenlands:equipment";
    private final LivingEntity owner;
    private final EnumMap<EnumEquipmentInventory, NonNullList<ItemStack>> inventories =
            new EnumMap<>(EnumEquipmentInventory.class);
    private final EnumMap<EnumEquipmentInventory, InventoryEquipment> views = new EnumMap<>(EnumEquipmentInventory.class);
    private int amuletSlots = 1;

    public EquipmentInventory(LivingEntity owner) {
        this.owner = owner;
        for (var type : EnumEquipmentInventory.values()) {
            var items = NonNullList.withSize(type.maxSize, ItemStack.EMPTY);
            inventories.put(type, items);
            views.put(type, type == EnumEquipmentInventory.AMULET
                    ? new InventoryEquipmentAmulets(items, this::publish, () -> amuletSlots)
                    : new InventoryEquipment(items, this::publish));
        }
    }

    public static EquipmentInventory of(LivingEntity entity) {
        return ((Holder) entity).betweenlands$equipment();
    }

    public InventoryEquipment inventory(EnumEquipmentInventory type) {
        return views.get(type);
    }

    public void tick() {
        boolean changed = false;
        for (var view : views.values()) changed |= view.update(owner);
        if (changed) publish();
    }

    public int size(EnumEquipmentInventory type) {
        return inventory(type).getContainerSize();
    }

    public ItemStack get(EnumEquipmentInventory type, int slot) {
        return inventory(type).getItem(slot);
    }

    // Keybinds count equipped rings, skipping holes after an unequip.
    public ItemStack ring(int index) {
        for (ItemStack stack : inventories.get(EnumEquipmentInventory.RING)) {
            if (!stack.isEmpty() && index-- == 0) return stack;
        }
        return ItemStack.EMPTY;
    }

    public ItemStack recruitmentRing() {
        for (ItemStack stack : inventories.get(EnumEquipmentInventory.RING)) {
            if (stack.getItem() instanceof ItemRingOfRecruitment) return stack;
        }
        return ItemStack.EMPTY;
    }

    public boolean canEquip(Player player, ItemStack stack) {
        if (stack.isEmpty() || !(stack.getItem() instanceof EquipmentItem item) || player.isSpectator()) return false;
        var type = item.category();
        if (type == EnumEquipmentInventory.AMULET) {
            int gem = data(stack).getInt("Gem");
            if (gem < 1 || gem > 3 || player != owner && !EquipmentItem.acceptsAmulet(player, owner)) return false;
        } else if (player != owner) return false;
        boolean available = false;
        for (int i = 0; i < size(type); i++) {
            var current = get(type, i);
            if (type == EnumEquipmentInventory.MISC && current.is(item)) return false;
            if (current.isEmpty()) available = true;
        }
        return available;
    }

    public boolean equip(Player player, ItemStack source) {
        if (!canEquip(player, source)) return false;
        if (owner.level().isClientSide) return true;
        var item = (EquipmentItem) source.getItem();
        var inventory = inventories.get(item.category());
        int slot = inventory.indexOf(ItemStack.EMPTY);
        if (slot < 0 || slot >= size(item.category())) return false;
        ItemStack equipped = source.copyWithCount(1);
        item.onEquip(equipped);
        inventory.set(slot, equipped);
        if (!player.getAbilities().instabuild) source.shrink(1);
        publish();
        player.displayClientMessage(Component.translatable("chat.equipment.equipped", equipped.getHoverName()), true);
        return true;
    }

    public boolean unequip(Player player, EnumEquipmentInventory type, int slot) {
        if (type == null || player.isSpectator()) return false;
        var stack = get(type, slot);
        if (stack.isEmpty()) return false;
        if (owner != player && (type != EnumEquipmentInventory.AMULET || !allowed(stack, "canUnequip"))) return false;
        if (owner.level().isClientSide) return true;
        inventories.get(type).set(slot, ItemStack.EMPTY);
        if (stack.getItem() instanceof EquipmentItem item) item.onUnequip(stack);
        publish();
        player.displayClientMessage(Component.translatable("chat.equipment.unequipped", stack.getHoverName()), true);
        if (!player.getInventory().add(stack)) owner.spawnAtLocation(stack, owner.getEyeHeight());
        return true;
    }

    private static CompoundTag data(ItemStack stack) {
        return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
    }

    private static boolean allowed(ItemStack stack, String key) {
        var tag = data(stack);
        return !tag.contains(key) || tag.getBoolean(key);
    }

    public boolean changeAmuletSlots(Player player, boolean remove) {
        int next = amuletSlots + (remove ? -1 : 1);
        if (next < 1 || next > EnumEquipmentInventory.AMULET.maxSize) {
            if (!remove) player.displayClientMessage(Component.translatable("chat.amulet.slot.full"), true);
            return false;
        }
        if (remove && !get(EnumEquipmentInventory.AMULET, next).isEmpty()
                && !unequip(player, EnumEquipmentInventory.AMULET, next)) return false;
        amuletSlots = next;
        publish();
        if (!remove) player.displayClientMessage(Component.translatable("chat.amulet.slot.added"), true);
        return true;
    }

    public void dropOnDeath() {
        if (owner.level().isClientSide || owner.level().getGameRules().getBoolean(GameRules.RULE_KEEPINVENTORY)) return;
        for (var inventory : inventories.values()) {
            for (int i = 0; i < inventory.size(); i++) {
                var stack = inventory.get(i);
                if (stack.isEmpty()) continue;
                inventory.set(i, ItemStack.EMPTY);
                if (stack.getItem() instanceof EquipmentItem item) item.onUnequip(stack);
                if (allowed(stack, "canDrop")) owner.spawnAtLocation(stack, owner.getEyeHeight());
            }
        }
        publish();
    }

    public void migrateOffhand(Player player) {
        var stack = player.getOffhandItem();
        if (stack.getItem() instanceof ItemRingOfRecruitment && ItemRingOfRecruitment.hasIdentity(stack)
                && get(EnumEquipmentInventory.RING, 0).isEmpty()) {
            inventories.get(EnumEquipmentInventory.RING).set(0, stack);
            player.setItemInHand(InteractionHand.OFF_HAND, ItemStack.EMPTY);
            publish();
        }
    }

    public void publish() {
        if (!owner.level().isClientSide) ((Holder) owner).betweenlands$publishEquipment(save());
    }

    public CompoundTag save() {
        var tag = new CompoundTag();
        tag.putInt("amuletSlots", amuletSlots);
        var groups = new ListTag();
        for (var type : EnumEquipmentInventory.values()) {
            var items = new ListTag();
            for (int i = 0; i < size(type); i++) {
                var stack = get(type, i);
                if (stack.isEmpty()) continue;
                var entry = new CompoundTag();
                entry.putInt("slot", i);
                entry.put("stack", stack.save(owner.registryAccess()));
                items.add(entry);
            }
            if (!items.isEmpty()) {
                var group = new CompoundTag();
                group.putInt("id", type.id);
                group.put("items", items);
                groups.add(group);
            }
        }
        if (!groups.isEmpty()) tag.put("inventories", groups);
        return tag;
    }

    public void load(CompoundTag tag) {
        amuletSlots = Math.clamp(tag.getInt("amuletSlots"), 1, EnumEquipmentInventory.AMULET.maxSize);
        inventories.values().forEach(NonNullList::clear);
        for (Tag groupTag : tag.getList("inventories", Tag.TAG_COMPOUND)) {
            var group = (CompoundTag) groupTag;
            var type = EnumEquipmentInventory.fromId(group.getInt("id"));
            if (type == null) continue;
            for (Tag itemTag : group.getList("items", Tag.TAG_COMPOUND)) {
                var entry = (CompoundTag) itemTag;
                int slot = entry.getInt("slot");
                if (slot < 0 || slot >= size(type)) continue;
                var stack = ItemStack.parseOptional(owner.registryAccess(), entry.getCompound("stack"));
                inventories.get(type).set(slot, stack);
            }
        }
    }
}

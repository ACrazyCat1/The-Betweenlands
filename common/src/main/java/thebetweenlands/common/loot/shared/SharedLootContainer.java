package thebetweenlands.common.loot.shared;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.Util;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.RandomizableContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.world.storage.SharedLootPoolStorage;

public interface SharedLootContainer extends RandomizableContainer {
    record Link(UUID id, long seed, int inventories) {}

    Link sharedLootLink();
    void setSharedLootLink(Link link);

    default void setSharedLootTable(Link link, ResourceKey<LootTable> table, long seed) {
        setLootTable(table, seed);
        setSharedLootLink(link);
        setChanged();
    }

    @Override
    default boolean tryLoadLootTable(CompoundTag tag) {
        setSharedLootLink(null);
        if (!RandomizableContainer.super.tryLoadLootTable(tag)) return false;
        if (tag.getBoolean("SharedLootTable")) {
            var storage = tag.getCompound("StorageID");
            setSharedLootLink(new Link(UUID.fromString(storage.getString("id")),
                    storage.getLong("seed"), storage.getInt("inventories")));
        }
        return true;
    }

    @Override
    default boolean trySaveLootTable(CompoundTag tag) {
        if (!RandomizableContainer.super.trySaveLootTable(tag)) return false;
        var link = sharedLootLink();
        if (link != null) {
            var storage = new CompoundTag();
            storage.putString("id", link.id.toString());
            storage.putLong("seed", link.seed);
            storage.putInt("inventories", link.inventories);
            tag.put("StorageID", storage);
            tag.putBoolean("SharedLootTable", true);
        }
        return true;
    }

    @Override
    default void unpackLootTable(Player player) {
        var link = sharedLootLink();
        if (link == null) {
            RandomizableContainer.super.unpackLootTable(player);
            return;
        }
        var key = getLootTable();
        if (key == null || !(getLevel() instanceof ServerLevel level)) return;
        var storage = SharedLootPoolStorage.get(level, link.id, link.seed);
        storage.registerSharedLootInventories(key.location(), link.inventories);
        var pool = storage.getOrCreateSharedLootPool(key.location());
        var random = getLootTableSeed() == 0 ? RandomSource.create() : RandomSource.create(getLootTableSeed());
        var params = new LootParams.Builder(level).withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(getBlockPos()));
        if (player != null) params.withLuck(player.getLuck()).withParameter(LootContextParams.THIS_ENTITY, player);
        var loot = pool.getLootTableView().generateLootForPools(random, params.create(LootContextParamSets.CHEST));
        // Slot access calls unpackLootTable again, so clear the pending table first.
        setLootTable(null);
        fillInventoryRandomly(random, loot);
        setChanged();
    }

    private void fillInventoryRandomly(RandomSource random, List<ItemStack> loot) {
        var slots = new ArrayList<Integer>();
        for (int i = 0; i < getContainerSize(); i++) if (getItem(i).isEmpty()) slots.add(i);
        Util.shuffle(slots, random);
        var split = new ArrayList<ItemStack>();
        for (var it = loot.iterator(); it.hasNext();) {
            var stack = it.next();
            if (stack.isEmpty()) it.remove();
            else if (stack.getCount() > 1) {
                split.add(stack);
                it.remove();
            }
        }
        int free = slots.size() - loot.size() - split.size();
        while (free > 0 && !split.isEmpty()) {
            var stack = split.remove(Mth.nextInt(random, 0, split.size() - 1));
            var part = stack.split(Mth.nextInt(random, 1, stack.getCount() / 2));
            free--;
            for (var piece : List.of(stack, part)) {
                if (free > 0 && piece.getCount() > 1 && random.nextBoolean()) split.add(piece);
                else loot.add(piece);
            }
        }
        loot.addAll(split);
        Util.shuffle(loot, random);
        for (var stack : loot) {
            if (slots.isEmpty()) break;
            setItem(slots.removeLast(), stack);
        }
    }
}

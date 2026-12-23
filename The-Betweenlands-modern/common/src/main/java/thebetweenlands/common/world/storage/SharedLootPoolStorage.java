package thebetweenlands.common.world.storage;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import thebetweenlands.common.loot.shared.SharedLootPool;

/** One structure, with independent budgets for each chest or vessel table. */
public final class SharedLootPoolStorage extends SavedData {
    private final Map<ResourceLocation, SharedLootPool> pools = new HashMap<>();
    private final Map<ResourceLocation, Integer> inventories = new HashMap<>();
    private final long lootSeed;

    private SharedLootPoolStorage(long seed) {
        lootSeed = seed;
    }

    public static SharedLootPoolStorage get(ServerLevel level, UUID id, long seed) {
        Factory<SharedLootPoolStorage> factory = new Factory<>(() -> new SharedLootPoolStorage(seed),
                (tag, registries) -> load(tag), null);
        return level.getDataStorage().computeIfAbsent(factory, "thebetweenlands_shared_loot_" + id);
    }

    public int getSharedLootInventories(ResourceLocation table) {
        return inventories.getOrDefault(table, 0);
    }

    // Worldgen supplies the final count on every link. Loading another chunk must not increment it.
    public void registerSharedLootInventories(ResourceLocation table, int total) {
        if (total > getSharedLootInventories(table)) {
            inventories.put(table, total);
            setDirty();
        }
    }

    public SharedLootPool getSharedLootPool(ResourceLocation table) {
        return pools.get(table);
    }

    public SharedLootPool getOrCreateSharedLootPool(ResourceLocation table) {
        return pools.computeIfAbsent(table, key -> {
            setDirty();
            return new SharedLootPool(key, lootSeed, this);
        });
    }

    public SharedLootPool removeSharedLootPool(ResourceLocation table) {
        var old = pools.remove(table);
        if (old != null) setDirty();
        return old;
    }

    public Set<ResourceLocation> getSharedLootPoolKeys() {
        return Set.copyOf(pools.keySet());
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        tag.putLong("lootSeed", lootSeed);
        var saved = new ListTag();
        pools.values().forEach(pool -> saved.add(pool.save()));
        tag.put("sharedLootPools", saved);
        var counts = new ListTag();
        inventories.forEach((table, count) -> {
            var entry = new CompoundTag();
            entry.putString("table", table.toString());
            entry.putInt("count", count);
            counts.add(entry);
        });
        tag.put("lootInventories", counts);
        return tag;
    }

    private static SharedLootPoolStorage load(CompoundTag tag) {
        var storage = new SharedLootPoolStorage(tag.getLong("lootSeed"));
        for (Tag value : tag.getList("sharedLootPools", Tag.TAG_COMPOUND)) {
            var pool = SharedLootPool.load((CompoundTag) value, storage);
            storage.pools.put(pool.getLootTable(), pool);
        }
        for (Tag value : tag.getList("lootInventories", Tag.TAG_COMPOUND)) {
            var entry = (CompoundTag) value;
            storage.inventories.put(ResourceLocation.parse(entry.getString("table")), entry.getInt("count"));
        }
        return storage;
    }
}

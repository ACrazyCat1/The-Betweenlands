package thebetweenlands.common.loot.shared;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import thebetweenlands.common.world.storage.SharedLootPoolStorage;

public final class SharedLootPool {
    private final ResourceLocation table;
    private final long seed;
    private final SharedLootPoolStorage storage;
    private CompoundTag removedItems = new CompoundTag();
    private CompoundTag poolSeeds = new CompoundTag();
    private CompoundTag entrySeeds = new CompoundTag();
    private int counter;

    public SharedLootPool(ResourceLocation table, long seed, SharedLootPoolStorage storage) {
        this.table = table;
        this.seed = seed;
        this.storage = storage;
    }

    public ResourceLocation getLootTable() { return table; }
    public long getLootTableSeed() { return seed; }
    public SharedLootTableView getLootTableView() { return new SharedLootTableView(this); }
    public int getGuaranteeCounter() { return counter; }

    void incrementGuaranteeCounter() {
        counter++;
        storage.setDirty();
    }

    public float getGuaranteePercentage() {
        int total = storage.getSharedLootInventories(table);
        return total <= 0 ? 1F : Math.min((float) counter / total, 1F);
    }

    public void regenerate() {
        poolSeeds = new CompoundTag();
        entrySeeds = new CompoundTag();
        refill();
    }

    public void refill() {
        removedItems = new CompoundTag();
        counter = 0;
        storage.setDirty();
    }

    private long seedFor(CompoundTag seeds, String key, RandomSource random) {
        if (!seeds.contains(key)) {
            seeds.putLong(key, random.nextLong());
            storage.setDirty();
        }
        return seeds.getLong(key);
    }

    public long getLootPoolSeed(RandomSource random, String pool, int roll) {
        return seedFor(poolSeeds, pool + "#" + roll, random);
    }

    public long getLootEntrySeed(RandomSource random, String pool, int roll, String entry) {
        return seedFor(entrySeeds, pool + "#" + roll + "#" + entry, random);
    }

    public int getRemovedItems(String pool, int roll, String entry) {
        return removedItems.getInt(pool + "#" + roll + "#" + entry);
    }

    public void setRemovedItems(String pool, int roll, String entry, int count) {
        removedItems.putInt(pool + "#" + roll + "#" + entry, count);
        storage.setDirty();
    }

    public CompoundTag save() {
        var tag = new CompoundTag();
        tag.putString("lootTable", table.toString());
        tag.putLong("sharedLootSeed", seed);
        tag.putInt("generatedLootTables", counter);
        tag.put("removedItems", removedItems.copy());
        tag.put("poolSeeds", poolSeeds.copy());
        tag.put("entrySeeds", entrySeeds.copy());
        return tag;
    }

    public static SharedLootPool load(CompoundTag tag, SharedLootPoolStorage storage) {
        var pool = new SharedLootPool(ResourceLocation.parse(tag.getString("lootTable")),
                tag.getLong("sharedLootSeed"), storage);
        pool.counter = tag.getInt("generatedLootTables");
        pool.removedItems = tag.getCompound("removedItems").copy();
        pool.poolSeeds = tag.getCompound("poolSeeds").copy();
        pool.entrySeeds = tag.getCompound("entrySeeds").copy();
        return pool;
    }
}

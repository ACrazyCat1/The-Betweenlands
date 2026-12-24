package thebetweenlands.common.loot.shared;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.WeakHashMap;
import net.minecraft.Util;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntries;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import net.minecraft.world.level.storage.loot.providers.number.NumberProviders;
import thebetweenlands.common.loot.LootConditions.Shared;

/** Rolls a structure's reserved supply separately from the requests in each inventory. */
public final class SharedLootTableView {
    private final SharedLootPool storage;

    public SharedLootTableView(SharedLootPool storage) {
        this.storage = storage;
    }

    private record Entry(String name, LootPoolEntryContainer contents, List<LootItemCondition> conditions,
                         Shared request) {}
    private record Pool(String name, boolean reserved, NumberProvider rolls, NumberProvider bonus,
                        List<LootItemCondition> conditions, List<Entry> entries) {}
    private record Roll(String pool, int index, String entry, boolean request, List<ItemStack> stacks) {}
    private record Choice(int weight, Roll roll) {}

    // Vanilla discards the legacy names during loading. Read the active pack's named pools
    // once per reload, delegating entry functions, conditions and number providers to its codecs.
    private static final Map<ResourceManager, Map<ResourceLocation, List<Pool>>> CACHE = new WeakHashMap<>();

    private static synchronized List<Pool> pools(LootParams params, ResourceLocation table) {
        var level = params.getLevel();
        var resources = level.getServer().getResourceManager();
        return CACHE.computeIfAbsent(resources, ignored -> new HashMap<>()).computeIfAbsent(table, key -> {
            var file = key.withPrefix("loot_table/").withSuffix(".json");
            var ops = level.registryAccess().createSerializationContext(JsonOps.INSTANCE);
            try (var reader = resources.openAsReader(file)) {
                var pools = new ArrayList<Pool>();
                for (var element : JsonParser.parseReader(reader).getAsJsonObject().getAsJsonArray("pools")) {
                    pools.add(parsePool(element.getAsJsonObject(), ops, pools.size()));
                }
                return List.copyOf(pools);
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        });
    }

    private static Pool parsePool(JsonObject json, DynamicOps<JsonElement> ops, int index) {
        String name = json.has("name") ? json.get("name").getAsString() : "pool" + index;
        var conditions = new ArrayList<LootItemCondition>();
        boolean reserved = false;
        if (json.has("conditions")) {
            for (var term : json.getAsJsonArray("conditions")) {
                var condition = LootItemCondition.DIRECT_CODEC.parse(ops, term).getOrThrow();
                if (condition instanceof Shared marker && !marker.entry()) reserved = true;
                else conditions.add(condition);
            }
        }
        var entries = new ArrayList<Entry>();
        for (var element : json.getAsJsonArray("entries")) {
            var entry = element.getAsJsonObject();
            String key = entry.has("entryName") ? entry.get("entryName").getAsString()
                    : entry.has("name") ? entry.get("name").getAsString() : "entry" + entries.size();
            Shared request = null;
            var tests = new ArrayList<LootItemCondition>();
            var terms = entry.remove("conditions");
            if (terms != null) {
                for (var term : terms.getAsJsonArray()) {
                    var condition = LootItemCondition.DIRECT_CODEC.parse(ops, term).getOrThrow();
                    if (condition instanceof Shared marker && marker.entry()) request = marker;
                    else tests.add(condition);
                }
            }
            entries.add(new Entry(key, LootPoolEntries.CODEC.parse(ops, entry).getOrThrow(), tests, request));
        }
        var rolls = NumberProviders.CODEC.parse(ops, json.get("rolls")).getOrThrow();
        var bonus = json.has("bonus_rolls") ? NumberProviders.CODEC.parse(ops, json.get("bonus_rolls")).getOrThrow()
                : ConstantValue.exactly(0);
        return new Pool(name, reserved, rolls, bonus, conditions, entries);
    }

    private static LootContext context(LootParams params, RandomSource random) {
        return new LootContext.Builder(params).withOptionalRandomSource(random).create(Optional.empty());
    }

    public List<ItemStack> generateLootForPools(RandomSource random, LootParams params) {
        var definitions = pools(params, storage.getLootTable());
        var local = new ArrayList<Pool>();
        for (var pool : definitions) if (!pool.reserved) local.add(pool);
        Util.shuffle(local, random);
        storage.incrementGuaranteeCounter();
        long seed = random.nextLong(); // Consumed even when a fixed structure seed overrides it.
        var shared = RandomSource.create(storage.getLootTableSeed() == 0 ? seed : storage.getLootTableSeed());
        var supply = new ArrayList<Roll>();
        var requests = new ArrayList<Roll>();
        for (var pool : definitions) if (pool.reserved) generate(pool, shared, params, supply);
        for (var pool : local) generate(pool, random, params, requests);

        var result = new ArrayList<ItemStack>();
        for (var roll : requests) {
            if (!roll.request) result.addAll(roll.stacks);
            else for (var stack : roll.stacks) claim(stack, supply, result);
        }
        return result;
    }

    private void generate(Pool pool, RandomSource random, LootParams params, List<Roll> output) {
        var ctx = context(params, random);
        for (var condition : pool.conditions) if (!condition.test(ctx)) return;
        var counts = pool.reserved ? context(params, RandomSource.create(
                storage.getLootPoolSeed(random, pool.name, -1))) : ctx;
        int rolls = pool.rolls.getInt(counts) + Mth.floor(pool.bonus.getFloat(counts) * params.getLuck());
        for (int i = 0; i < rolls; i++) {
            var selected = choose(pool, i, random, params, ctx);
            if (selected == null) continue;
            if (pool.reserved) {
                int removed = storage.getRemovedItems(pool.name, i, selected.entry);
                var stacks = selected.stacks;
                while (removed-- > 0 && !stacks.isEmpty()) {
                    int slot = random.nextInt(stacks.size());
                    var stack = stacks.get(slot);
                    stack.shrink(1);
                    if (stack.isEmpty()) stacks.remove(slot);
                }
            }
            if (!selected.stacks.isEmpty()) output.add(selected);
        }
    }

    private Roll choose(Pool pool, int index, RandomSource random, LootParams params, LootContext ctx) {
        var choices = new ArrayList<Choice>();
        var guaranteed = new ArrayList<Choice>();
        // The original generates every candidate before drawing the weight, including losing entries.
        for (var entry : pool.entries) {
            boolean force = !pool.reserved && entry.request != null && entry.request.isGuaranteed(
                    storage.getGuaranteePercentage(), storage.getGuaranteeCounter());
            if (!force && !entry.conditions.stream().allMatch(condition -> condition.test(ctx))) continue;
            entry.contents.expand(ctx, candidate -> {
                int weight = candidate.getWeight(params.getLuck());
                if (!force && weight <= 0) return;
                var stacks = new ArrayList<ItemStack>();
                var source = pool.reserved ? context(params, RandomSource.create(
                        storage.getLootEntrySeed(random, pool.name, index, entry.name))) : ctx;
                candidate.createItemStack(stacks::add, source);
                (force ? guaranteed : choices).add(new Choice(weight,
                        new Roll(pool.name, index, entry.name, entry.request != null, stacks)));
            });
        }
        if (!guaranteed.isEmpty()) return guaranteed.getFirst().roll;
        int total = 0;
        for (var choice : choices) total += choice.weight;
        if (total <= 0) return null;
        var source = pool.reserved ? RandomSource.create(storage.getLootPoolSeed(random, pool.name, index)) : random;
        int target = source.nextInt(total);
        for (var choice : choices) {
            target -= choice.weight;
            if (target < 0) return choice.roll;
        }
        return null;
    }

    private void claim(ItemStack request, List<Roll> supply, List<ItemStack> output) {
        int count = 0;
        for (var roll : supply) {
            for (var stack : roll.stacks) {
                // Legacy matching checks the item only. The request retains its own components.
                if (stack.isEmpty() || stack.getItem() != request.getItem()) continue;
                int take = Math.min(request.getCount() - count, stack.getCount());
                stack.shrink(take);
                count += take;
                int removed = storage.getRemovedItems(roll.pool, roll.index, roll.entry);
                storage.setRemovedItems(roll.pool, roll.index, roll.entry, removed + take);
                if (count == request.getCount()) {
                    output.add(request);
                    return;
                }
            }
        }
        if (count > 0) output.add(request.copyWithCount(count));
    }
}

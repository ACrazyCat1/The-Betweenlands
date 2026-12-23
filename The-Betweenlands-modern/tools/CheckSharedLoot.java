package thebetweenlands.common.world.gen.feature.structure;

import java.util.List;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.loot.shared.SharedLootContainer;
import thebetweenlands.common.loot.shared.SharedLootPool;
import thebetweenlands.common.registries.ItemRegistry;
import thebetweenlands.common.world.storage.SharedLootPoolStorage;

/** Run twice in the dedicated check world to exercise a real save and server restart. */
public final class CheckSharedLoot implements ModInitializer {
    private static final BlockPos POS = new BlockPos(0, 95, 0);

    @Override
    public void onInitialize() {
        ServerLifecycleEvents.SERVER_STARTED.register(CheckSharedLoot::run);
    }

    private static void check(boolean valid, String message) {
        if (!valid) throw new AssertionError(message);
    }

    private static SharedLootContainer container(ServerLevel level, int offset) {
        return (SharedLootContainer) level.getBlockEntity(POS.east(offset));
    }

    public static void run(MinecraftServer server) {
        var level = server.overworld();
        level.getChunkAt(POS);
        boolean resume = level.getBlockEntity(POS) instanceof SharedLootContainer
                && container(level, 2).sharedLootLink() != null;
        if (!resume) {
            for (int x : List.of(0, 2, 4, 6)) level.setBlockAndUpdate(POS.east(x), Blocks.AIR.defaultBlockState());
            var placements = new StructurePlacement(level);
            placements.beginSharedLoot(RandomSource.create(12345), "cragrock_tower");
            for (int x : List.of(0, 2, 4)) placements.setBlock(POS.east(x), WorldGenHelper.state("weedwood_chest"));
            placements.setBlock(POS.east(4), WorldGenHelper.state("loot_pot"));
            check(placements.commit(), "placement failed");
        }

        var first = container(level, 0);
        var second = container(level, 2);
        var pot = container(level, 4);
        var link = second.sharedLootLink();
        check(link.inventories() == 2 && pot.sharedLootLink().inventories() == 1, "incorrect inventory counts");
        check(link.id().equals(pot.sharedLootLink().id()), "structure ID mismatch");
        var storage = SharedLootPoolStorage.get(level, link.id(), link.seed());
        var table = WorldGenHelper.loot("cragrock_tower_chest").location();
        if (!resume) {
            check(link.equals(first.sharedLootLink()), "chest link mismatch");
            // Replay the same request for the single reserved tower lore scrap.
            first.setLootTableSeed(1);
            second.setLootTableSeed(1);
            first.unpackLootTable(null);
            first.unpackLootTable(null);
            var pool = storage.getSharedLootPool(table);
            check(pool.getGuaranteeCounter() == 1 && pool.getGuaranteePercentage() == 0.5F, "first open");
            check(!pool.save().getCompound("removedItems").isEmpty(), "missing claim");
            check(first.countItem(ItemRegistry.LORE_SCRAP.get()) == 1, "tower lore not delivered");
            System.out.println("SHARED CHECK first open " + pool.save().get("removedItems"));
        } else {
            var pool = storage.getSharedLootPool(table);
            check(pool != null && pool.getGuaranteeCounter() == 1 && first.getLootTable() == null, "lost save");
            check(first.countItem(ItemRegistry.LORE_SCRAP.get()) == 1, "first chest contents lost");
            var before = pool.save();
            second.unpackLootTable(null);
            check(pool.getGuaranteeCounter() == 2 && pool.getGuaranteePercentage() == 1F, "second open");
            check(before.get("removedItems").equals(pool.save().get("removedItems")), "duplicate claim");
            check(before.get("poolSeeds").equals(pool.save().get("poolSeeds")), "lost pool seeds");
            check(before.get("entrySeeds").equals(pool.save().get("entrySeeds")), "lost entry seeds");
            check(second.countItem(ItemRegistry.LORE_SCRAP.get()) == 0, "tower lore duplicated");
            pot.unpackLootTable(null);
            check(pot.countItem(ItemRegistry.LORE_SCRAP.get()) == 1, "pot percentage guarantee");
            check(storage.getSharedLootPoolKeys().size() == 2, "pot and chest budgets merged");
            pool.refill();
            check(pool.getGuaranteeCounter() == 0 && pool.save().getCompound("removedItems").isEmpty()
                    && before.get("entrySeeds").equals(pool.save().get("entrySeeds")), "refill");
            pool.regenerate();
            check(pool.save().getCompound("poolSeeds").isEmpty() && pool.save().getCompound("entrySeeds").isEmpty(),
                    "regenerate");
            var params = new LootParams.Builder(level).withParameter(LootContextParams.ORIGIN, Vec3.ZERO)
                    .create(LootContextParamSets.CHEST);
            for (String name : List.of("wight_fortress_chest", "wight_fortress_pot", "sludge_worm_dungeon_chest",
                    "sludge_worm_dungeon_barrishee_chest", "shared_loot_pool_test")) {
                var other = new SharedLootPool(WorldGenHelper.loot(name).location(), link.seed(), storage);
                for (int i = 0; i < 6; i++) other.getLootTableView().generateLootForPools(RandomSource.create(i), params);
                check(other.getGuaranteeCounter() == 6, name);
            }
            checkGuarantees(storage, link.seed(), params);
            level.setBlockAndUpdate(POS.east(6), WorldGenHelper.state("weedwood_chest"));
            var ordinary = container(level, 6);
            ordinary.setLootTable(WorldGenHelper.loot("shared_loot_pool_test"), 1);
            ordinary.unpackLootTable(null);
            check(!ordinary.isEmpty() && ordinary.countItem(ItemRegistry.GEM_SINGER.get()) == 0
                    && storage.getSharedLootPoolKeys().size() == 2, "ordinary chest accessed shared supply");
            System.out.println("SHARED CHECK restart passed");
        }
        server.halt(false);
    }

    private static void checkGuarantees(SharedLootPoolStorage storage, long seed, LootParams params) {
        var table = WorldGenHelper.loot("sludge_worm_dungeon_chest").location();
        // With the same losing draw twice, the third open must override the empty entry.
        for (int draw = 1; draw <= 100; draw++) {
            var pool = new SharedLootPool(table, seed, storage);
            var view = pool.getLootTableView();
            if (view.generateLootForPools(RandomSource.create(draw), params).stream()
                    .anyMatch(s -> s.is(ItemRegistry.PREDATOR_BOW.get()))) continue;
            int count = 0;
            for (int i = 2; i <= 6; i++) {
                var drops = view.generateLootForPools(RandomSource.create(draw), params);
                if (drops.stream().anyMatch(s -> s.is(ItemRegistry.PREDATOR_BOW.get()))) count++;
                if (i == 2) check(count == 0, "early guarantee");
                if (i == 3) check(count == 1, "missed third-open guarantee");
            }
            check(count <= 2, "multi-roll supply duplicated");
            return;
        }
        throw new AssertionError("no losing draw");
    }
}

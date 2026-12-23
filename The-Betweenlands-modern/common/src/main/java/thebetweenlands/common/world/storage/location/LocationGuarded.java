package thebetweenlands.common.world.storage.location;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.saveddata.SavedData;

public final class LocationGuarded extends SavedData {
    private static final Factory<LocationGuarded> FACTORY = new Factory<>(LocationGuarded::new, LocationGuarded::load, null);
    private static final Set<String> UNGUARDED = Set.of("mob_spawner", "loot_pot", "root", "valonite_block",
            "syrmorite_block", "octine_block", "weedwood_chest", "item_cage", "possessed_block",
            "weak_polished_limestone", "weak_betweenstone_tiles", "weak_mossy_betweenstone_tiles");
    private final Map<BlockPos, LongSet> towers = new HashMap<>();

    private static LocationGuarded get(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(FACTORY, "thebetweenlands_location_guards");
    }

    public static boolean isProtectedBlock(BlockState state) {
        return !state.isAir() && !(state.getBlock() instanceof BushBlock)
                && !UNGUARDED.contains(BuiltInRegistries.BLOCK.getKey(state.getBlock()).getPath());
    }

    public static void guardTower(ServerLevel level, BlockPos origin, long[] positions) {
        var data = get(level);
        data.towers.put(origin.immutable(), new LongOpenHashSet(positions));
        data.setDirty();
    }

    public static boolean isLocationGuarded(Level level, BlockPos pos) {
        if (!(level instanceof ServerLevel server)) return false;
        for (LongSet positions : get(server).towers.values()) {
            if (positions.contains(pos.asLong())) return true;
        }
        return false;
    }

    public static void clearTower(ServerLevel level, BlockPos anchor) {
        var data = get(level);
        if (data.towers.remove(anchor.offset(-16, -41, -16)) != null) data.setDirty();
    }

    private static LocationGuarded load(CompoundTag data, HolderLookup.Provider registries) {
        var result = new LocationGuarded();
        for (Tag entry : data.getList("towers", Tag.TAG_COMPOUND)) {
            CompoundTag tower = (CompoundTag) entry;
            result.towers.put(BlockPos.of(tower.getLong("origin")), new LongOpenHashSet(tower.getLongArray("blocks")));
        }
        return result;
    }

    @Override
    public CompoundTag save(CompoundTag data, HolderLookup.Provider registries) {
        var list = new ListTag();
        towers.forEach((origin, blocks) -> {
            var tower = new CompoundTag();
            tower.putLong("origin", origin.asLong());
            tower.putLongArray("blocks", blocks.toLongArray());
            list.add(tower);
        });
        data.put("towers", list);
        return data;
    }
}

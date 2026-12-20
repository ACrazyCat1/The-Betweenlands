package thebetweenlands.common.world.storage.location;
import java.util.LinkedHashSet;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.saveddata.SavedData;

public final class AmbienceLocations extends SavedData {
    private static final Factory<AmbienceLocations> FACTORY = new Factory<>(AmbienceLocations::new,
            AmbienceLocations::load, null);
    private final Set<Location> locations = new LinkedHashSet<>();

    public enum Kind {
        SPIRIT_TREE,
        WIGHT_FORTRESS
    }

    private record Location(Kind kind, BlockPos origin) {
    }

    public static void add(WorldGenLevel level, Kind kind, BlockPos origin) {
        var serverLevel = level.getLevel();
        var location = new Location(kind, origin.immutable());
        serverLevel.getServer().execute(() -> serverLevel.getDataStorage()
                .computeIfAbsent(FACTORY, "thebetweenlands_ambience_locations").add(location));
    }

    private void add(Location location) {
        if (locations.add(location)) {
            setDirty();
        }
    }

    private static AmbienceLocations load(CompoundTag data, HolderLookup.Provider registries) {
        var result = new AmbienceLocations();
        for (Tag element : data.getList("locations", Tag.TAG_COMPOUND)) {
            var entry = (CompoundTag) element;
            result.locations.add(new Location(Kind.valueOf(entry.getString("kind")), BlockPos.of(entry.getLong("origin"))));
        }
        return result;
    }

    @Override
    public CompoundTag save(CompoundTag data, HolderLookup.Provider registries) {
        var entries = new ListTag();
        for (var location : locations) {
            var entry = new CompoundTag();
            entry.putString("kind", location.kind().name());
            entry.putLong("origin", location.origin().asLong());
            entries.add(entry);
        }
        data.put("locations", entries);
        return data;
    }
}

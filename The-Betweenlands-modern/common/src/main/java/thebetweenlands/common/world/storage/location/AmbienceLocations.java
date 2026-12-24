package thebetweenlands.common.world.storage.location;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.phys.AABB;
import thebetweenlands.common.world.event.BLEnvironmentEventRegistry;

public final class AmbienceLocations extends SavedData {
    private static final String STORAGE_ID = "thebetweenlands_ambience_locations";
    private static final Factory<AmbienceLocations> FACTORY = new Factory<>(AmbienceLocations::new,
            AmbienceLocations::load, null);
    private final Set<Location> locations = new LinkedHashSet<>();

    public enum Kind {
        SPIRIT_TREE,
        WIGHT_FORTRESS,
        FLOATING_ISLAND,
        SLUDGE_WORM_DUNGEON,
        SLUDGE_WORM_DUNGEON_PIT,
        CRAGROCK_TOWER
    }

    public record Location(Kind kind, BlockPos origin, List<AABB> areas) {
        public Location {
            origin = origin.immutable();
            areas = List.copyOf(areas);
            if (areas.isEmpty()) {
                throw new IllegalArgumentException("Ambience location requires at least one bounds box");
            }
        }

        public boolean intersects(AABB box) {
            return areas.stream().anyMatch(area -> area.intersects(box));
        }

        public AABB bounds() {
            AABB bounds = areas.getFirst();
            for (int i = 1; i < areas.size(); i++) {
                bounds = bounds.minmax(areas.get(i));
            }
            return bounds;
        }

        public AABB bossRoom() {
            return new AABB(7, 36, 7, 25, 61, 25).move(origin);
        }

        CompoundTag save() {
            var tag = new CompoundTag();
            tag.putString("kind", kind.name());
            tag.putLong("origin", origin.asLong());
            if (kind != Kind.SPIRIT_TREE && kind != Kind.WIGHT_FORTRESS) {
                var boxes = new ListTag();
                for (AABB area : areas) {
                    var box = new CompoundTag();
                    box.putDouble("min_x", area.minX);
                    box.putDouble("min_y", area.minY);
                    box.putDouble("min_z", area.minZ);
                    box.putDouble("max_x", area.maxX);
                    box.putDouble("max_y", area.maxY);
                    box.putDouble("max_z", area.maxZ);
                    boxes.add(box);
                }
                tag.put("areas", boxes);
            }
            return tag;
        }

        static Location load(CompoundTag tag) {
            var kind = Kind.valueOf(tag.getString("kind"));
            var origin = BlockPos.of(tag.getLong("origin"));
            if (kind == Kind.SPIRIT_TREE || kind == Kind.WIGHT_FORTRESS) {
                return new Location(kind, origin, List.of(defaultBounds(kind, origin)));
            }
            var areas = new ArrayList<AABB>();
            for (Tag element : tag.getList("areas", Tag.TAG_COMPOUND)) {
                var box = (CompoundTag) element;
                areas.add(new AABB(box.getDouble("min_x"), box.getDouble("min_y"), box.getDouble("min_z"),
                        box.getDouble("max_x"), box.getDouble("max_y"), box.getDouble("max_z")));
            }
            return new Location(kind, origin, areas);
        }
    }

    public static void add(WorldGenLevel level, Kind kind, BlockPos origin) {
        add(level, new Location(kind, origin, List.of(defaultBounds(kind, origin))));
    }

    public static void add(WorldGenLevel level, Location location) {
        var serverLevel = level.getLevel();
        serverLevel.getServer().execute(() -> serverLevel.getDataStorage()
                .computeIfAbsent(FACTORY, STORAGE_ID).add(location));
    }

    private static AABB defaultBounds(Kind kind, BlockPos origin) {
        return switch (kind) {
            case SPIRIT_TREE -> new AABB(origin).inflate(32, 16, 32).move(0, 6, 0);
            case WIGHT_FORTRESS -> new AABB(-10, -10, -10, 42, 80, 42).move(origin);
            default -> throw new IllegalArgumentException("Location bounds required for " + kind);
        };
    }

    public static boolean revealsWisp(ServerLevel level, BlockPos pos) {
        var data = level.getDataStorage().computeIfAbsent(FACTORY, STORAGE_ID);
        var block = new AABB(pos);
        for (var location : data.locations) {
            if ((location.kind == Kind.SPIRIT_TREE || location.kind == Kind.CRAGROCK_TOWER)
                    && location.intersects(block)) return true;
        }
        return false;
    }

    public static AmbienceSnapshot nearby(ServerPlayer player) {
        var level = player.serverLevel();
        var data = level.getDataStorage().computeIfAbsent(FACTORY, STORAGE_ID);
        var area = player.getBoundingBox().inflate(96);
        var nearby = data.locations.stream().filter(location -> location.kind != Kind.CRAGROCK_TOWER && location.bounds().intersects(area)).toList();
        return new AmbienceSnapshot(level.dimension().location(), nearby, BLEnvironmentEventRegistry.weather(level),
                BLEnvironmentEventRegistry.snowTarget(level));
    }

    private void add(Location location) {
        if (locations.add(location)) {
            setDirty();
        }
    }

    private static AmbienceLocations load(CompoundTag data, HolderLookup.Provider registries) {
        var result = new AmbienceLocations();
        for (Tag element : data.getList("locations", Tag.TAG_COMPOUND)) {
            result.locations.add(Location.load((CompoundTag) element));
        }
        return result;
    }

    @Override
    public CompoundTag save(CompoundTag data, HolderLookup.Provider registries) {
        var entries = new ListTag();
        for (var location : locations) {
            entries.add(location.save());
        }
        data.put("locations", entries);
        return data;
    }
}

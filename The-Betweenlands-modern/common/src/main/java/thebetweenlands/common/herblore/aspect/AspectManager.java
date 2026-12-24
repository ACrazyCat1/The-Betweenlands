package thebetweenlands.common.herblore.aspect;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

public final class AspectManager extends SavedData {
    public static final int SAP_SPIT = -1;
    private final Map<Integer, Map<String, Integer>> assignments = new LinkedHashMap<>();

    public static AspectManager get(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(new Factory<>(
                () -> new AspectManager(level.getSeed(), new CompoundTag()),
                (tag, registries) -> new AspectManager(level.getSeed(), tag), null), "thebetweenlands_aspects");
    }

    private AspectManager(long seed, CompoundTag tag) {
        for (var entry : AspectAssignments.generate(seed).entrySet()) {
            var saved = tag.getCompound(entry.getKey().toString());
            if (saved.isEmpty()) {
                assignments.put(entry.getKey(), entry.getValue());
                setDirty();
            } else {
                var amounts = new TreeMap<String, Integer>();
                for (String type : saved.getAllKeys()) amounts.put(type, saved.getInt(type));
                assignments.put(entry.getKey(), amounts);
            }
        }
    }

    public void resetStaticAspects(long seed) {
        assignments.clear();
        assignments.putAll(AspectAssignments.generate(seed));
        setDirty();
    }

    public Map<Integer, Map<String, Integer>> assignments() {
        return assignments;
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        assignments.forEach((metadata, amounts) -> {
            var saved = new CompoundTag();
            amounts.forEach(saved::putInt);
            tag.put(metadata.toString(), saved);
        });
        return tag;
    }
}

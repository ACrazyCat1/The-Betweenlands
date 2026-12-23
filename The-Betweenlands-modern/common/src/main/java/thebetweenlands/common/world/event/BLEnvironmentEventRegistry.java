package thebetweenlands.common.world.event;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.saveddata.SavedData;
import thebetweenlands.common.registries.BlockRegistry;

public final class BLEnvironmentEventRegistry extends SavedData {
    private static final ResourceLocation DIMENSION = BlockRegistry.id("betweenlands");
    private static final Factory<BLEnvironmentEventRegistry> FACTORY = new Factory<>(
            () -> new BLEnvironmentEventRegistry(new CompoundTag()),
            (tag, registries) -> new BLEnvironmentEventRegistry(tag), null);
    private final EventDenseFog denseFog = new EventDenseFog();

    private final EventHeavyRain heavyRain = new EventHeavyRain();

    private BLEnvironmentEventRegistry(CompoundTag tag) {
        heavyRain.load(tag.getCompound(EventHeavyRain.ID.toString()));
        denseFog.load(tag.getCompound(EventDenseFog.ID.toString()));
    }

    private static BLEnvironmentEventRegistry get(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(FACTORY, "thebetweenlands_environment_events");
    }

    public static boolean isBetweenlands(Level level) {
        return DIMENSION.equals(level.dimension().location());
    }

    public static boolean isHeavyRain(ServerLevel level) {
        return isBetweenlands(level) && get(level).heavyRain.isActive();
    }

    // Two activation bits and the 0–40 rain ramp fit in the existing snapshot byte.
    public static int weather(ServerLevel level) {
        if (!isBetweenlands(level)) {
            return 0;
        }
        var events = get(level);
        return (events.denseFog.isActive() ? 1 : 0) | (events.heavyRain.isActive() ? 2 : 0)
                | (events.heavyRain.strength() << 2);
    }

    public static void tickChunk(ServerLevel level, LevelChunk chunk) {
        if (isBetweenlands(level)) {
            get(level).heavyRain.tickChunk(level, chunk);
        }
    }

    public static void tick(ServerLevel level) {
        if (isBetweenlands(level) && level.tickRateManager().runsNormally()) {
            var events = get(level);
            events.denseFog.tick(level.random);
            events.heavyRain.tick(level.random);
            level.setRainLevel(events.heavyRain.strength() * 0.0125F);
            events.setDirty();
        }
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        tag.put(EventHeavyRain.ID.toString(), heavyRain.save());
        tag.put(EventDenseFog.ID.toString(), denseFog.save());
        return tag;
    }
}

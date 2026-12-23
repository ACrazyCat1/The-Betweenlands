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

    private final EventThunderstorm thunderstorm = new EventThunderstorm(heavyRain);

    private BLEnvironmentEventRegistry(CompoundTag tag) {
        thunderstorm.load(tag.getCompound(EventThunderstorm.ID.toString()));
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

    // Preserve the old 0..163 weather codes. Storms imply rain, leaving just strength and fog.
    public static final int STORM_BASE = 41 * 4;

    public static int weather(ServerLevel level) {
        if (!isBetweenlands(level)) {
            return 0;
        }
        var events = get(level);
        if (events.thunderstorm.isActive()) {
            return STORM_BASE + events.heavyRain.strength() * 2 + (events.denseFog.isActive() ? 1 : 0);
        }
        return (events.denseFog.isActive() ? 1 : 0) | (events.heavyRain.isActive() ? 2 : 0)
                | (events.heavyRain.strength() << 2);
    }

    public static void tickChunk(ServerLevel level, LevelChunk chunk) {
        if (isBetweenlands(level)) {
            var events = get(level);
            events.heavyRain.tickChunk(level, chunk);
            events.thunderstorm.tickChunk(level, chunk);
        }
    }

    public static void tick(ServerLevel level) {
        if (isBetweenlands(level) && level.tickRateManager().runsNormally()) {
            var events = get(level);
            events.denseFog.tick(level.random);
            events.heavyRain.tick(level.random);
            events.thunderstorm.tick(level.random);
            level.setThunderLevel(events.thunderstorm.isActive() ? 1.0F : 0.0F);
            level.setRainLevel(events.heavyRain.strength() * 0.0125F);
            events.setDirty();
        }
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        tag.put(EventThunderstorm.ID.toString(), thunderstorm.save());
        tag.put(EventHeavyRain.ID.toString(), heavyRain.save());
        tag.put(EventDenseFog.ID.toString(), denseFog.save());
        return tag;
    }
}

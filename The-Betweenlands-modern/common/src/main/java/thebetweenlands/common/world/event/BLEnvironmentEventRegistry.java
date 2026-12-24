package thebetweenlands.common.world.event;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Collections;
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
    private static final boolean SEASONAL_EVENTS = Boolean.parseBoolean(
            System.getProperty("thebetweenlands.enableSeasonalEvents", "true"));
    private final EventSpoopy spoopy = new EventSpoopy();
    private final EventWinter winter = new EventWinter();
    private final EventSnowfall snowfall = new EventSnowfall(winter);
    private final EventHeavyRain heavyRain = new EventHeavyRain(winter);
    private final EventThunderstorm thunderstorm = new EventThunderstorm(heavyRain);
    private final EventBloodSky bloodSky = new EventBloodSky();
    private final EventAuroras auroras = new EventAuroras(denseFog, heavyRain, thunderstorm, bloodSky, spoopy);

    private final Map<ResourceLocation, EnvironmentEvent> events = new LinkedHashMap<>();
    private boolean disabled;

    public Map<ResourceLocation, EnvironmentEvent> events() {
        return Collections.unmodifiableMap(events);
    }

    public boolean isDisabled() {
        return disabled;
    }

    public void setDisabled(boolean disabled) {
        this.disabled = disabled;
        setDirty();
    }

    private BLEnvironmentEventRegistry(CompoundTag tag) {
        disabled = tag.getBoolean("eventsDisabled");
        events.put(EventDenseFog.ID, denseFog);
        events.put(EventSpoopy.ID, spoopy);
        events.put(EventWinter.ID, winter);
        events.put(EventSnowfall.ID, snowfall);
        events.put(EventHeavyRain.ID, heavyRain);
        events.put(EventThunderstorm.ID, thunderstorm);
        events.put(EventBloodSky.ID, bloodSky);
        events.put(EventAuroras.ID, auroras);
        spoopy.load(tag.getCompound(EventSpoopy.ID.toString()));
        winter.load(tag.getCompound(EventWinter.ID.toString()));
        auroras.load(tag.getCompound(EventAuroras.ID.toString()));
        bloodSky.load(tag.getCompound(EventBloodSky.ID.toString()));
        snowfall.load(tag.getCompound(EventSnowfall.ID.toString()));
        thunderstorm.load(tag.getCompound(EventThunderstorm.ID.toString()));
        heavyRain.load(tag.getCompound(EventHeavyRain.ID.toString()));
        denseFog.load(tag.getCompound(EventDenseFog.ID.toString()));
    }

    public static BLEnvironmentEventRegistry get(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(FACTORY, "thebetweenlands_environment_events");
    }

    public static boolean isBetweenlands(Level level) {
        return DIMENSION.equals(level.dimension().location());
    }

    public static boolean isHeavyRain(ServerLevel level) {
        return isBetweenlands(level) && get(level).heavyRain.isActive();
    }

    public static boolean isSpoooopy(ServerLevel level) {
        return isBetweenlands(level) && get(level).spoopy.isActive();
    }

    public static boolean isWinter(ServerLevel level) {
        return isBetweenlands(level) && get(level).winter.isActive();
    }

    public static boolean isBloodSky(ServerLevel level) {
        return isBetweenlands(level) && get(level).bloodSky.isActive();
    }

    public static final int DENSE_FOG = 1;
    public static final int HEAVY_RAIN = 2;
    public static final int THUNDERSTORM = 4;
    public static final int WINTER = 8;
    public static final int RAIN_SHIFT = 4;
    public static final int RAIN_MASK = 0x3F;
    public static final int AURORA_SHIFT = RAIN_SHIFT + 6;
    public static final int SPOOPY = 1 << (AURORA_SHIFT + 3);
    public static final int BLOOD_SKY = 1 << (AURORA_SHIFT + 2);

    public static float snowTarget(ServerLevel level) {
        return isBetweenlands(level) ? get(level).snowfall.targetStrength() : 0;
    }

    public static int weather(ServerLevel level) {
        if (!isBetweenlands(level)) return 0;
        var events = get(level);
        return (events.denseFog.isActive() ? DENSE_FOG : 0)
                | (events.heavyRain.isActive() ? HEAVY_RAIN : 0)
                | (events.thunderstorm.isActive() ? THUNDERSTORM : 0)
                | (events.winter.isActive() ? WINTER : 0)
                | (events.spoopy.isActive() ? SPOOPY : 0)
                | (events.bloodSky.isActive() ? BLOOD_SKY : 0)
                | (events.heavyRain.strength() << RAIN_SHIFT)
                | ((events.auroras.isActive() ? events.auroras.getAuroraType() + 1 : 0) << AURORA_SHIFT);
    }

    public void stopAll(ServerLevel level) {
        for (var event : events.values()) {
            if (event.isActive()) {
                event.setActive(false, level.random);
                setDirty();
            }
        }
    }

    public static void tickChunk(ServerLevel level, LevelChunk chunk) {
        if (isBetweenlands(level)) {
            var events = get(level);
            if (events.disabled) return;
            events.winter.tickChunk(level, chunk);
            events.snowfall.tickChunk(level, chunk);
            events.heavyRain.tickChunk(level, chunk);
            events.thunderstorm.tickChunk(level, chunk);
        }
    }

    public static void tick(ServerLevel level) {
        if (isBetweenlands(level) && level.tickRateManager().runsNormally()) {
            var events = get(level);
            if (events.disabled) {
                events.stopAll(level);
                events.heavyRain.updateStrength(level.random);
                events.snowfall.tick(level.random);
            } else {
                events.denseFog.tick(level.random);
                events.spoopy.updateSeason(System.currentTimeMillis(), SEASONAL_EVENTS);
                events.winter.tick(level.random, SEASONAL_EVENTS);
                events.snowfall.tick(level.random);
                events.heavyRain.tick(level.random);
                events.thunderstorm.tick(level.random);
                events.bloodSky.tick(level.random);
                events.auroras.tick(level.random);
            }
            level.setThunderLevel(events.thunderstorm.isActive() ? 1.0F : 0.0F);
            level.setRainLevel(events.heavyRain.strength() * 0.0125F);
            events.setDirty();
        }
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        tag.putBoolean("eventsDisabled", disabled);
        tag.put(EventSpoopy.ID.toString(), spoopy.save());
        tag.put(EventWinter.ID.toString(), winter.save());
        tag.put(EventAuroras.ID.toString(), auroras.save());
        tag.put(EventBloodSky.ID.toString(), bloodSky.save());
        tag.put(EventSnowfall.ID.toString(), snowfall.save());
        tag.put(EventThunderstorm.ID.toString(), thunderstorm.save());
        tag.put(EventHeavyRain.ID.toString(), heavyRain.save());
        tag.put(EventDenseFog.ID.toString(), denseFog.save());
        return tag;
    }
}

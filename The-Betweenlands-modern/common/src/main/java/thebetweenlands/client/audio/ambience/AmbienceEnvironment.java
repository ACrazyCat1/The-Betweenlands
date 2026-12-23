package thebetweenlands.client.audio.ambience;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.world.event.BLEnvironmentEventRegistry;
import thebetweenlands.common.world.event.EventDenseFog;
import thebetweenlands.common.world.event.EventThunderstorm;
import thebetweenlands.common.world.event.EventHeavyRain;
import thebetweenlands.common.world.storage.location.AmbienceLocations.Location;
import thebetweenlands.common.world.storage.location.AmbienceSnapshot;

public final class AmbienceEnvironment {
    public static final ResourceLocation DENSE_FOG = EventDenseFog.ID;
    public static final ResourceLocation WINTER = BlockRegistry.id("winter");

    private static final Map<Level, List<Location>> LOCATIONS = new WeakHashMap<>();
    private static final Map<Level, Weather> WEATHER = new WeakHashMap<>();

    private AmbienceEnvironment() {
    }

    public static void receive(AmbienceSnapshot snapshot) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level != null && level.dimension().location().equals(snapshot.dimension())) {
            LOCATIONS.put(level, snapshot.locations());
            var active = new HashSet<ResourceLocation>();
            if ((snapshot.weather() & 1) != 0) active.add(DENSE_FOG);
            int strength;
            if (snapshot.weather() >= BLEnvironmentEventRegistry.STORM_BASE) {
                active.add(EventHeavyRain.ID);
                active.add(EventThunderstorm.ID);
                strength = (snapshot.weather() - BLEnvironmentEventRegistry.STORM_BASE) >> 1;
            } else {
                if ((snapshot.weather() & 2) != 0) active.add(EventHeavyRain.ID);
                strength = snapshot.weather() >> 2;
            }
            setWeather(level, active, 0.0F, strength * 0.0125F);
        }
    }

    public static void setWeather(ClientLevel level, Set<ResourceLocation> activeEvents, float snowStrength, float rainStrength) {
        WEATHER.put(level, new Weather(Set.copyOf(activeEvents), snowStrength, rainStrength));
    }

    public static List<Location> locations(Level level) {
        return LOCATIONS.getOrDefault(level, List.of());
    }

    public static boolean isActive(Level level, ResourceLocation event) {
        Weather weather = WEATHER.get(level);
        return weather != null && weather.activeEvents().contains(event);
    }

    public static float rain(Level level) {
        Weather weather = WEATHER.get(level);
        return weather == null ? 0.0F : weather.rainStrength();
    }

    public static float snowfall(Level level) {
        Weather weather = WEATHER.get(level);
        return weather == null ? 0.0F : weather.snowStrength();
    }

    public static boolean isEntity(Entity entity, String name) {
        return entity != null && BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()).equals(BlockRegistry.id(name));
    }

    public static boolean isFlyingMount(Entity entity) {
        return isEntity(entity, "volarkite") || isEntity(entity, "draeton");
    }

    private record Weather(Set<ResourceLocation> activeEvents, float snowStrength, float rainStrength) {
    }
}

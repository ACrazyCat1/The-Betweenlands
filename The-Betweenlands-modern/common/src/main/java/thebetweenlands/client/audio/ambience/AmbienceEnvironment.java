package thebetweenlands.client.audio.ambience;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.SoundRegistry;
import thebetweenlands.common.world.event.BLEnvironmentEventRegistry;
import thebetweenlands.common.world.event.EventBloodSky;
import thebetweenlands.common.world.event.EventAuroras;
import thebetweenlands.common.world.event.EventDenseFog;
import thebetweenlands.common.world.event.EventThunderstorm;
import thebetweenlands.common.world.event.EventHeavyRain;
import thebetweenlands.common.world.event.EventSnowfall;
import thebetweenlands.common.world.event.EventWinter;
import thebetweenlands.common.world.storage.location.AmbienceLocations.Location;
import thebetweenlands.common.world.storage.location.AmbienceSnapshot;
import thebetweenlands.common.world.event.EventSpoopy;

public final class AmbienceEnvironment {
    public static final ResourceLocation DENSE_FOG = EventDenseFog.ID;
    public static final ResourceLocation WINTER = EventWinter.ID;

    private static final Map<Level, List<Location>> LOCATIONS = new WeakHashMap<>();
    private static final Map<Level, Weather> WEATHER = new WeakHashMap<>();

    private AmbienceEnvironment() {
    }

    public static void receive(AmbienceSnapshot snapshot) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level != null && level.dimension().location().equals(snapshot.dimension())) {
            LOCATIONS.put(level, snapshot.locations());
            var active = new HashSet<ResourceLocation>();
            int weather = snapshot.weather();
            if ((weather & BLEnvironmentEventRegistry.DENSE_FOG) != 0) active.add(DENSE_FOG);
            if ((weather & BLEnvironmentEventRegistry.HEAVY_RAIN) != 0) active.add(EventHeavyRain.ID);
            if ((weather & BLEnvironmentEventRegistry.THUNDERSTORM) != 0) active.add(EventThunderstorm.ID);
            if ((weather & BLEnvironmentEventRegistry.SPOOPY) != 0) {
                active.add(EventSpoopy.ID);
                if (!isActive(level, EventSpoopy.ID)) {
                    Minecraft.getInstance().gui.setOverlayMessage(Component.translatable("chat.event.spook"), false);
                }
            }
            if ((weather & BLEnvironmentEventRegistry.WINTER) != 0) {
                active.add(WINTER);
                if (!isActive(level, WINTER)) {
                    Minecraft.getInstance().gui.setOverlayMessage(Component.translatable("chat.event.winter"), false);
                }
            }
            if ((weather & BLEnvironmentEventRegistry.BLOOD_SKY) != 0) {
                active.add(EventBloodSky.ID);
                // Joining an already active event skips the opening roar.
                var player = Minecraft.getInstance().player;
                if (player != null && WEATHER.containsKey(level) && !isActive(level, EventBloodSky.ID)) {
                    level.playLocalSound(player.getX(), player.getY(), player.getZ(),
                            SoundRegistry.AMBIENT_BLOOD_SKY_ROAR, SoundSource.AMBIENT, 100, 1, false);
                }
            }
            int strength = (weather >> BLEnvironmentEventRegistry.RAIN_SHIFT) & BLEnvironmentEventRegistry.RAIN_MASK;
            int auroraType = ((weather >> BLEnvironmentEventRegistry.AURORA_SHIFT) & 3) - 1;
            if (auroraType >= 0) active.add(EventAuroras.ID);
            if (snapshot.snowTarget() > 0) active.add(EventSnowfall.ID);
            WEATHER.put(level, new Weather(Set.copyOf(active), snowfall(level), snapshot.snowTarget(),
                    strength * 0.0125F, auroraType));
        }
    }

    public static void tickSnowfall(ClientLevel level) {
        var weather = WEATHER.get(level);
        if (weather != null && weather.snowStrength != weather.snowTarget) {
            weather.snowStrength = EventSnowfall.approachStrength(weather.snowStrength, weather.snowTarget);
        }
    }

    public static List<Location> locations(Level level) {
        return LOCATIONS.getOrDefault(level, List.of());
    }

    public static boolean isActive(Level level, ResourceLocation event) {
        Weather weather = WEATHER.get(level);
        return weather != null && weather.activeEvents.contains(event);
    }

    public static int auroraType(Level level) {
        Weather weather = WEATHER.get(level);
        return weather == null ? -1 : weather.auroraType;
    }

    public static float rain(Level level) {
        Weather weather = WEATHER.get(level);
        return weather == null ? 0.0F : weather.rainStrength;
    }

    public static float snowfall(Level level) {
        Weather weather = WEATHER.get(level);
        return weather == null ? 0.0F : weather.snowStrength;
    }

    public static boolean isEntity(Entity entity, String name) {
        return entity != null && BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()).equals(BlockRegistry.id(name));
    }

    public static boolean isFlyingMount(Entity entity) {
        return isEntity(entity, "volarkite") || isEntity(entity, "draeton");
    }

    private static final class Weather {
        final Set<ResourceLocation> activeEvents;
        final float snowTarget;
        final float rainStrength;
        final int auroraType;
        float snowStrength;

        Weather(Set<ResourceLocation> activeEvents, float snowStrength, float snowTarget, float rainStrength, int auroraType) {
            this.activeEvents = activeEvents;
            this.snowStrength = snowStrength;
            this.snowTarget = snowTarget;
            this.rainStrength = rainStrength;
            this.auroraType = auroraType;
        }
    }
}

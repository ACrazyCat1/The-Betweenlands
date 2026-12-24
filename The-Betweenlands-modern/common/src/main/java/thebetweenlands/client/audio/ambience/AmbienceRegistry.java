package thebetweenlands.client.audio.ambience;

import net.minecraft.sounds.SoundSource;
import thebetweenlands.client.audio.ambience.list.CaveAmbienceType;
import thebetweenlands.client.audio.ambience.list.DeepWatersAmbienceType;
import thebetweenlands.client.audio.ambience.list.DenseFogSurfaceAmbienceType;
import thebetweenlands.client.audio.ambience.list.EventAmbienceType;
import thebetweenlands.client.audio.ambience.list.FloatingIslandAmbienceType;
import thebetweenlands.client.audio.ambience.list.FrostyAmbienceType;
import thebetweenlands.client.audio.ambience.list.LocationAmbienceType;
import thebetweenlands.client.audio.ambience.list.MountRainAmbienceType;
import thebetweenlands.client.audio.ambience.list.PresentAmbienceType;
import thebetweenlands.client.audio.ambience.list.SnowFallAmbienceType;
import thebetweenlands.client.audio.ambience.list.SpiritTreeAmbienceType;
import thebetweenlands.client.audio.ambience.list.SurfaceAmbienceType;
import thebetweenlands.client.audio.ambience.list.WaterAmbienceType;
import thebetweenlands.client.audio.ambience.list.WindAmbienceType;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.SoundRegistry;
import thebetweenlands.common.world.event.EventBloodSky;
import thebetweenlands.common.world.storage.location.AmbienceLocations.Kind;
import thebetweenlands.common.world.event.EventSpoopy;

public final class AmbienceRegistry {
    public static final AmbienceLayer BASE_LAYER = new AmbienceLayer(BlockRegistry.id("base_layer"));
    public static final AmbienceLayer DETAIL_LAYER = new AmbienceLayer(BlockRegistry.id("detail_layer"));

    private AmbienceRegistry() {
    }

    static void register(AmbienceManager manager) {
        manager.registerAmbience(new SurfaceAmbienceType());
        manager.registerAmbience(new DenseFogSurfaceAmbienceType());
        manager.registerAmbience(new DeepWatersAmbienceType());
        manager.registerAmbience(new CaveAmbienceType());
        manager.registerAmbience(new WaterAmbienceType(true));
        manager.registerAmbience(new WaterAmbienceType(false));
        manager.registerAmbience(new WindAmbienceType());
        manager.registerAmbience(new FloatingIslandAmbienceType());
        manager.registerAmbience(new MountRainAmbienceType());

        manager.registerAmbience(new LocationAmbienceType(Kind.WIGHT_FORTRESS, SoundRegistry.AMBIENT_WIGHT_FORTRESS) {
            @Override
            public boolean isActive() {
                return super.isActive() && !inBossRoom();
            }
        });
        manager.registerAmbience(new LocationAmbienceType(Kind.WIGHT_FORTRESS, SoundRegistry.AMBIENT_WIGHT_FORTRESS) {
            @Override
            public boolean isActive() {
                return super.isActive() && inBossRoom();
            }

            @Override
            public float getVolume() {
                return 0.0F;
            }
        });
        manager.registerAmbience(new LocationAmbienceType(Kind.SLUDGE_WORM_DUNGEON, SoundRegistry.AMBIENT_SLUDGE_WORM_DUNGEON) {
            @Override
            public boolean isActive() {
                return getVolume() > 0.0F;
            }

            @Override
            public float getVolume() {
                var location = getAmbience();
                if (location == null || getAmbience(Kind.SLUDGE_WORM_DUNGEON_PIT) != null) {
                    return 0.0F;
                }
                double depth = location.origin().getY() - getPlayer().getEyeY();
                return Math.clamp((float) depth / 12.0F, 0.0F, 1.0F);
            }

            @Override
            public float getLowerPriorityVolume() {
                return 1.0F - getVolume();
            }
        });
        manager.registerAmbience(new LocationAmbienceType(Kind.SLUDGE_WORM_DUNGEON_PIT, SoundRegistry.PIT_OF_DECAY_LOOP) {
            @Override
            public boolean isActive() {
                var location = getAmbience();
                return location != null && !getPlayer().level().getEntities(getPlayer(), location.bounds(),
                        entity -> AmbienceEnvironment.isEntity(entity, "decay_pit_target")
                                && location.intersects(entity.getBoundingBox())).isEmpty();
            }

            @Override
            public SoundSource getCategory() {
                return SoundSource.MUSIC;
            }
        });
        manager.registerAmbience(new SpiritTreeAmbienceType());

        manager.registerAmbience(new EventAmbienceType(EventSpoopy.ID, SoundRegistry.AMBIENT_SPOOPY, 0, 0));
        manager.registerAmbience(new EventAmbienceType(EventBloodSky.ID, SoundRegistry.AMBIENT_BLOOD_SKY, 1, 140));
        manager.registerAmbience(new FrostyAmbienceType());
        manager.registerAmbience(new SnowFallAmbienceType());
        manager.registerAmbience(new PresentAmbienceType());
    }
}

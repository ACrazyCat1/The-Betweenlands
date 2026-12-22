package thebetweenlands.client.audio.ambience.list;

import net.minecraft.sounds.SoundEvent;
import thebetweenlands.client.audio.ambience.AmbienceEnvironment;
import thebetweenlands.client.audio.ambience.AmbienceType;
import thebetweenlands.common.world.storage.location.AmbienceLocations.Kind;
import thebetweenlands.common.world.storage.location.AmbienceLocations.Location;

public class LocationAmbienceType extends AmbienceType {
    private final Kind kind;
    private final SoundEvent sound;

    public LocationAmbienceType(Kind kind, SoundEvent sound) {
        this.kind = kind;
        this.sound = sound;
    }

    protected Location getAmbience() {
        return getAmbience(kind);
    }

    protected Location getAmbience(Kind kind) {
        for (Location location : AmbienceEnvironment.locations(getPlayer().level())) {
            if (location.kind() == kind && location.intersects(getPlayer().getBoundingBox())) {
                return location;
            }
        }
        return null;
    }

    protected boolean inBossRoom() {
        for (Location location : AmbienceEnvironment.locations(getPlayer().level())) {
            if (location.kind() == Kind.WIGHT_FORTRESS && location.bossRoom().intersects(getPlayer().getBoundingBox())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean isActive() {
        return getAmbience() != null;
    }

    @Override
    public int getPriority() {
        return 5;
    }

    @Override
    public boolean stopsMusic() {
        return true;
    }

    @Override
    public SoundEvent getSound() {
        return sound;
    }
}

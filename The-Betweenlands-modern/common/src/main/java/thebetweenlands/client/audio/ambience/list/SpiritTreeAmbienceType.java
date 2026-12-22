package thebetweenlands.client.audio.ambience.list;

import net.minecraft.sounds.SoundEvent;
import thebetweenlands.client.audio.ambience.AmbienceEnvironment;
import thebetweenlands.client.audio.ambience.AmbienceType;
import thebetweenlands.common.registries.SoundRegistry;
import thebetweenlands.common.world.storage.location.AmbienceLocations.Kind;

public class SpiritTreeAmbienceType extends AmbienceType {
    private double closestSpiritTree() {
        var player = getPlayer();
        double closest = Double.POSITIVE_INFINITY;
        for (var location : AmbienceEnvironment.locations(player.level())) {
            if (location.kind() == Kind.SPIRIT_TREE) {
                closest = Math.min(closest, player.position().distanceTo(location.bounds().getCenter()));
            }
        }
        return closest < 75.0 ? closest : -1.0;
    }

    @Override
    public boolean isActive() {
        return closestSpiritTree() >= 0;
    }

    @Override
    public int getPriority() {
        return 999;
    }

    @Override
    public SoundEvent getSound() {
        return SoundRegistry.AMBIENT_SNOWFALL;
    }

    @Override
    public float getVolume() {
        return 0.0F;
    }

    @Override
    public float getLowerPriorityVolume() {
        return (float) Math.max(0, (closestSpiritTree() - 20) / 55.0);
    }
}

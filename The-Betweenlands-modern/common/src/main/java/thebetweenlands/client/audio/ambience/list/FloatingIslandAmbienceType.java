package thebetweenlands.client.audio.ambience.list;

import net.minecraft.sounds.SoundEvent;
import thebetweenlands.client.audio.ambience.AmbienceEnvironment;
import thebetweenlands.client.audio.ambience.AmbienceType;
import thebetweenlands.common.registries.SoundRegistry;
import thebetweenlands.common.world.storage.location.AmbienceLocations.Kind;

public class FloatingIslandAmbienceType extends AmbienceType {
    @Override
    public boolean isActive() {
        return getVolume() > 0.01F;
    }

    @Override
    public float getVolume() {
        var player = getPlayer();
        var search = player.getBoundingBox().inflate(8.0);
        double distanceSquared = 64.0;
        for (var location : AmbienceEnvironment.locations(player.level())) {
            if (location.kind() == Kind.FLOATING_ISLAND && location.intersects(search)) {
                distanceSquared = Math.min(distanceSquared, location.bounds().distanceToSqr(player.position()));
            }
        }
        return 1.0F - (float) Math.sqrt(distanceSquared) / 8.0F;
    }

    @Override
    public int getPriority() {
        return 5;
    }

    @Override
    public float getLowerPriorityVolume() {
        return -1.0F;
    }

    @Override
    public SoundEvent getSound() {
        return SoundRegistry.AMBIENT_FLOATING_ISLAND;
    }
}

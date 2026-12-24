package thebetweenlands.client.audio.ambience.list;

import net.minecraft.sounds.SoundEvent;
import thebetweenlands.client.audio.ambience.AmbienceEnvironment;
import thebetweenlands.common.registries.SoundRegistry;
import thebetweenlands.common.world.gen.biome.decorator.DecoratorPositionProvider;

public class DenseFogSurfaceAmbienceType extends SurfaceAmbienceType {
    @Override
    public boolean isActive() {
        return AmbienceEnvironment.isActive(this.getPlayer().level(), AmbienceEnvironment.DENSE_FOG) && !AmbienceEnvironment.isActive(this.getPlayer().level(), AmbienceEnvironment.WINTER) && this.getPlayer().getY() > DecoratorPositionProvider.CAVE_START - 15;
    }

    @Override
    public SoundEvent getSound() {
        return SoundRegistry.AMBIENT_SWAMP_DENSE_FOG;
    }
}

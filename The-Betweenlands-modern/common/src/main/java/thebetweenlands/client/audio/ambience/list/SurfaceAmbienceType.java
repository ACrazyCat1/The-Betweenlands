package thebetweenlands.client.audio.ambience.list;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import thebetweenlands.client.audio.ambience.AmbienceEnvironment;
import thebetweenlands.client.audio.ambience.AmbienceType;
import thebetweenlands.common.registries.SoundRegistry;
import thebetweenlands.common.world.gen.biome.decorator.DecoratorPositionProvider;

public class SurfaceAmbienceType extends AmbienceType {
    @Override
    public boolean isActive() {
        return !AmbienceEnvironment.isActive(this.getPlayer().level(), AmbienceEnvironment.DENSE_FOG) && !AmbienceEnvironment.isActive(this.getPlayer().level(), AmbienceEnvironment.WINTER) && this.getPlayer().getY() > DecoratorPositionProvider.CAVE_START - 15;
    }

    @Override
    public SoundEvent getSound() {
        return SoundRegistry.AMBIENT_SWAMP;
    }

    @Override
    public float getVolume() {
        if (this.getPlayer().getY() <= DecoratorPositionProvider.CAVE_START) {
            //Fade out when going down
            return Mth.clamp(1.0F - (float) (DecoratorPositionProvider.CAVE_START - this.getPlayer().getY()) / 15.0F, 0.0F, 1.0F);
        } else if (this.getPlayer().getY() >= DecoratorPositionProvider.LAYER_HEIGHT + 10) {
            //Fade out when going up
            return Mth.clamp(1.0F - (float) (this.getPlayer().getY() - (DecoratorPositionProvider.LAYER_HEIGHT + 10)) / 40.0F, 0.0F, 1.0F);
        } else {
            return 1.0F;
        }
    }

    @Override
    public float getLowerPriorityVolume() {
        //Don't stop other lower priority ambiences from playing
        return 1.0F;
    }
}

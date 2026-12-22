package thebetweenlands.client.audio.ambience.list;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import thebetweenlands.client.audio.ambience.AmbienceType;
import thebetweenlands.common.registries.SoundRegistry;
import thebetweenlands.common.world.gen.biome.decorator.DecoratorPositionProvider;

public class CaveAmbienceType extends AmbienceType {
    @Override
    public boolean isActive() {
        return this.getPlayer().getY() <= DecoratorPositionProvider.CAVE_START;
    }

    @Override
    public SoundEvent getSound() {
        return SoundRegistry.AMBIENT_CAVE;
    }

    @Override
    public float getVolume() {
        if (this.getPlayer().getY() <= DecoratorPositionProvider.CAVE_START) {
            return Mth.clamp((float) (DecoratorPositionProvider.CAVE_START - this.getPlayer().getY()) / 15.0F, 0.0F, 1.0F);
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

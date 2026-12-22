package thebetweenlands.client.audio.ambience.list;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import thebetweenlands.client.audio.ambience.AmbienceLayer;
import thebetweenlands.client.audio.ambience.AmbienceRegistry;
import thebetweenlands.client.audio.ambience.AmbienceType;
import thebetweenlands.common.registries.SoundRegistry;

public class WaterAmbienceType extends AmbienceType {
    private final boolean baseLayer;

    public WaterAmbienceType(boolean baseLayer) {
        this.baseLayer = baseLayer;
    }

    @Override
    public boolean isActive() {
        var player = getPlayer();
        var eyes = player.getEyePosition();
        var pos = BlockPos.containing(eyes);
        var fluid = player.level().getFluidState(pos);
        return !fluid.isEmpty() && eyes.y < pos.getY() + fluid.getHeight(player.level(), pos);
    }

    @Override
    public AmbienceLayer getAmbienceLayer() {
        return baseLayer ? AmbienceRegistry.BASE_LAYER : AmbienceRegistry.DETAIL_LAYER;
    }

    @Override
    public float getVolume() {
        return baseLayer ? 0.0F : 1.0F;
    }

    @Override
    public int getPriority() {
        return 2;
    }

    @Override
    public int getFadeTime() {
        return 5;
    }

    @Override
    public SoundEvent getSound() {
        return SoundRegistry.AMBIENT_WATER;
    }

    @Override
    public float getLowerPriorityVolume() {
        return 0.1F;
    }
}

package thebetweenlands.client.audio.ambience.list;

import net.minecraft.world.entity.Entity;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import thebetweenlands.client.audio.ambience.AmbienceEnvironment;
import thebetweenlands.client.audio.ambience.AmbienceLayer;
import thebetweenlands.client.audio.ambience.AmbienceType;
import thebetweenlands.client.audio.ambience.AmbienceRegistry;
import thebetweenlands.common.registries.SoundRegistry;

public class MountRainAmbienceType extends AmbienceType {
    private float getAirRainStrength() {
        LocalPlayer player = this.getPlayer();
        BlockPos pos = player.blockPosition();
        if (!player.level().isRainingAt(pos.above(2))) {
            return 0;
        }
        int surface = player.level().getHeight(Heightmap.Types.MOTION_BLOCKING, pos.getX(), pos.getZ());
        float distance = (float) (player.getY() - surface);
        if (distance > -1) {
            return Mth.clamp((distance + 1) / 3.0f + 0.3f, 0, 1);
        }
        return 0.0f;
    }

    @Override
    public boolean isActive() {
        Entity ridingEntity = this.getPlayer().getVehicle();
        return AmbienceEnvironment.isFlyingMount(ridingEntity) && this.getAirRainStrength() > 0.01f;
    }

    @Override
    public AmbienceLayer getAmbienceLayer() {
        return AmbienceRegistry.DETAIL_LAYER;
    }

    @Override
    public int getFadeTime() {
        return 10;
    }

    @Override
    public float getVolume() {
        return this.getAirRainStrength() * 0.5f;
    }

    @Override
    public SoundEvent getSound() {
        return SoundRegistry.RAIN_MOUNT;
    }

    @Override
    public float getLowerPriorityVolume() {
        return 1;
    }

    @Override
    public boolean isActiveInWorld(Level world) {
        return true;
    }
}

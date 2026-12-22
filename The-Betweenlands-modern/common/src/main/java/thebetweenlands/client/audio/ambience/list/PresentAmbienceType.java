package thebetweenlands.client.audio.ambience.list;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.client.audio.ambience.AmbienceEnvironment;
import thebetweenlands.client.audio.ambience.AmbienceType;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.SoundRegistry;

public class PresentAmbienceType extends AmbienceType {
    private BlockEntity closestPresent(LocalPlayer player) {
        var level = (ClientLevel) player.level();
        var presentType = BuiltInRegistries.BLOCK_ENTITY_TYPE.get(BlockRegistry.id("present"));
        if (presentType == null) {
            return null;
        }
        int minX = Mth.floor(player.getX() - 32) >> 4;
        int maxX = Mth.floor(player.getX() + 32) >> 4;
        int minZ = Mth.floor(player.getZ() - 32) >> 4;
        int maxZ = Mth.floor(player.getZ() + 32) >> 4;
        double nearest = 32.0 * 32.0;
        BlockEntity closest = null;
        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                var chunk = level.getChunkSource().getChunk(x, z, ChunkStatus.FULL, false);
                if (chunk == null) {
                    continue;
                }
                for (var entry : chunk.getBlockEntities().entrySet()) {
                    if (entry.getValue().getType() == presentType) {
                        double distance = player.position().distanceToSqr(Vec3.atLowerCornerOf(entry.getKey()));
                        if (distance <= nearest) {
                            nearest = distance;
                            closest = entry.getValue();
                        }
                    }
                }
            }
        }
        return closest;
    }

    @Override
    public boolean isActive() {
        return AmbienceEnvironment.isActive(getPlayer().level(), AmbienceEnvironment.WINTER) && closestPresent(getPlayer()) != null;
    }

    @Override
    public float getLowerPriorityVolume() {
        return 1.0F;
    }

    @Override
    public SoundSource getCategory() {
        return SoundSource.RECORDS;
    }

    @Override
    public SoundEvent getSound() {
        return SoundRegistry.CHRISTMAS_ON_THE_MARSH;
    }

    @Override
    public float getVolume() {
        var present = closestPresent(getPlayer());
        if (present == null) {
            return 0.0F;
        }
        double distance = getPlayer().position().distanceTo(present.getBlockPos().getCenter());
        float volume = 1.0F - Mth.clamp((float) distance / 64.0F, 0.0F, 1.0F);
        return volume * volume * 0.3F;
    }
}

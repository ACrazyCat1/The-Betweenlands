package thebetweenlands.client.audio;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import thebetweenlands.common.capability.swarmed.SwarmedCapability;
import thebetweenlands.common.registries.SoundRegistry;

public final class SwarmAttackSound extends AbstractTickableSoundInstance {
    public SwarmAttackSound() {
        super(SoundRegistry.SWARM_ATTACK, SoundSource.HOSTILE, SoundInstance.createUnseededRandom());
        volume = 0.001F;
        looping = true;
    }

    @Override
    public void tick() {
        if (!(Minecraft.getInstance().getCameraEntity() instanceof Player player)) {
            stop();
            return;
        }
        x = player.getX();
        y = player.getY();
        z = player.getZ();
        volume = Mth.approach(volume, SwarmedCapability.of(player).strength() * 0.5F, 0.05F);
        if (volume <= 0) stop();
    }
}

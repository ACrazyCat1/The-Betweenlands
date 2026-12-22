package thebetweenlands.mixin.client;

import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.MusicManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.client.audio.ambience.AmbienceManager;

@Mixin(MusicManager.class)
public abstract class AmbienceMusicMixin {
    @Shadow
    private SoundInstance currentMusic;

    @Shadow
    public abstract void stopPlaying();

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void betweenlands$suppressMusic(CallbackInfo callback) {
        if (AmbienceManager.INSTANCE.shouldStopMusic()) {
            if (currentMusic != null) {
                stopPlaying();
            }
            callback.cancel();
        }
    }
}

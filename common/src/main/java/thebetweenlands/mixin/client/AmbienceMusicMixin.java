package thebetweenlands.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.MusicManager;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.client.audio.BetweenlandsMusic;

@Mixin(MusicManager.class)
public abstract class AmbienceMusicMixin {
    @Shadow
    @Final
    private Minecraft minecraft;

    @Unique
    private final BetweenlandsMusic betweenlands$music = new BetweenlandsMusic();

    @Shadow
    private SoundInstance currentMusic;

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void betweenlands$tickMusic(CallbackInfo callback) {
        if (betweenlands$music.tick(minecraft)) {
            if (currentMusic != null) {
                minecraft.getSoundManager().stop(currentMusic);
                currentMusic = null;
            }
            callback.cancel();
        }
    }
}

package thebetweenlands.client.audio.ambience;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.util.Mth;

public final class AmbienceSound extends AbstractTickableSoundInstance {
    private final AmbienceType type;
    private final LocalPlayer player;
    private final AmbienceManager manager;
    private boolean allowed;
    private boolean lowPriority;
    private boolean started;
    private int delay;

    AmbienceSound(AmbienceType type, LocalPlayer player, AmbienceManager manager) {
        super(type.getSound(), type.getCategory(), player.getRandom());
        this.type = type;
        this.player = player;
        this.manager = manager;
        this.delay = type.getDelay();
        this.looping = true;
        this.attenuation = Attenuation.NONE;
        this.volume = 0.1F;
        this.pitch = type.getPitch();
        updatePosition();
    }

    AmbienceType type() {
        return type;
    }

    boolean hasStarted() {
        return started;
    }

    void startWhenReady(SoundManager sounds) {
        if (started || isStopped()) {
            return;
        }
        if (!allowed) {
            stopImmediately();
        } else if (delay-- == 0) {
            started = true;
            sounds.play(this);
        }
    }

    void setAllowed(boolean allowed, boolean lowPriority) {
        this.allowed = allowed;
        if (allowed) {
            this.lowPriority = lowPriority;
        }
    }

    @Override
    public boolean canStartSilent() {
        return true;
    }

    @Override
    public void tick() {
        updatePosition();
        pitch = type.getPitch();
        float desiredVolume = type.getVolume();
        float step = Math.max((volume + Math.abs(desiredVolume - volume)) / Math.max(type.getFadeTime(), 1), 0.001F);
        if (!allowed) {
            desiredVolume = 0.0F;
        }
        if (lowPriority) {
            desiredVolume = Math.min(desiredVolume, manager.lowerPriorityVolume());
        }
        volume += Mth.clamp(desiredVolume - volume, -step, step);
        if (volume <= 0.0F && !allowed) {
            stopImmediately();
        }
    }

    private void updatePosition() {
        x = player.getX();
        y = player.getY();
        z = player.getZ();
    }

    void stopImmediately() {
        looping = false;
        stop();
    }
}

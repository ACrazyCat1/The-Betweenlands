package thebetweenlands.client.audio.ambience.list;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import thebetweenlands.client.audio.ambience.AmbienceEnvironment;
import thebetweenlands.client.audio.ambience.AmbienceType;

public class EventAmbienceType extends AmbienceType {
    private final ResourceLocation event;
    private final SoundEvent sound;
    private final int priority;
    private final int delay;

    public EventAmbienceType(ResourceLocation event, SoundEvent sound, int priority, int delay) {
        this.event = event;
        this.sound = sound;
        this.priority = priority;
        this.delay = delay;
    }

    @Override
    public boolean isActive() {
        return AmbienceEnvironment.isActive(getPlayer().level(), event);
    }

    @Override
    public int getPriority() {
        return 50 + priority;
    }

    @Override
    public boolean stopsMusic() {
        return true;
    }

    @Override
    public int getDelay() {
        return delay;
    }

    @Override
    public SoundEvent getSound() {
        return sound;
    }
}

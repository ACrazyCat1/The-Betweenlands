package thebetweenlands.client.audio;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.AbstractSoundInstance;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.client.sounds.WeighedSoundEvents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import thebetweenlands.client.audio.ambience.AmbienceManager;
import thebetweenlands.client.render.sky.BetweenlandsSkyEffects;
import thebetweenlands.common.registries.SoundRegistry;
import thebetweenlands.mixin.client.WeighedSoundEventsAccessor;

public final class BetweenlandsMusic {
    private static final int MIN_WAIT = 3000;
    private static final int MAX_WAIT = 6000;

    private final RandomSource random = RandomSource.create();
    private int timeUntilMusic = 100;
    private SoundInstance currentSound;
    private ResourceLocation previousTrack;

    public boolean tick(Minecraft client) {
        SoundManager sounds = client.getSoundManager();
        if (client.player == null || !client.player.level().dimension().location().equals(BetweenlandsSkyEffects.ID)) {
            if (currentSound != null) {
                sounds.stop(currentSound);
                currentSound = null;
                scheduleNextTrack();
            }
            return false;
        }

        if (AmbienceManager.INSTANCE.shouldStopMusic()) {
            if (currentSound != null) {
                sounds.stop(currentSound);
                currentSound = null;
                scheduleNextTrack();
            }
        } else if (client.options.getSoundSourceVolume(SoundSource.MUSIC) > 0.0F) {
            if (currentSound != null && !sounds.isActive(currentSound)) {
                currentSound = null;
                scheduleNextTrack();
            }
            if (currentSound == null && timeUntilMusic-- <= 0) {
                timeUntilMusic = MAX_WAIT;
                playRandomTrack(sounds);
            }
        }
        return true;
    }

    private void scheduleNextTrack() {
        timeUntilMusic = Math.min(timeUntilMusic, Mth.nextInt(random, MIN_WAIT, MAX_WAIT));
    }

    private void playRandomTrack(SoundManager sounds) {
        ResourceLocation eventId = SoundRegistry.BL_MUSIC_DIMENSION.getLocation();
        WeighedSoundEvents event = sounds.getSoundEvent(eventId);
        if (event == null) {
            return;
        }

        List<Sound> tracks = new ArrayList<>();
        for (var entry : ((WeighedSoundEventsAccessor) event).betweenlands$getSounds()) {
            if (entry instanceof Sound track) {
                tracks.add(track);
            }
        }

        if (tracks.stream().anyMatch(track -> !track.getLocation().equals(previousTrack))) {
            tracks.removeIf(track -> track.getLocation().equals(previousTrack));
        }

        int weight = tracks.stream().mapToInt(Sound::getWeight).sum();
        if (weight <= 0) {
            return;
        }

        int choice = random.nextInt(weight);
        for (Sound track : tracks) {
            choice -= track.getWeight();
            if (choice < 0) {
                previousTrack = track.getLocation();
                currentSound = new SoundtrackInstance(eventId, track, random);
                sounds.play(currentSound);
                break;
            }
        }
    }

    private static final class SoundtrackInstance extends AbstractSoundInstance {
        private final Sound track;

        private SoundtrackInstance(ResourceLocation eventId, Sound track, RandomSource random) {
            super(eventId, SoundSource.MUSIC, random);
            this.track = track;
            volume = 1.0F;
            pitch = 1.0F;
            relative = true;
            attenuation = Attenuation.NONE;
        }

        @Override
        public WeighedSoundEvents resolve(SoundManager sounds) {
            sound = track;
            return sounds.getSoundEvent(getLocation());
        }
    }
}

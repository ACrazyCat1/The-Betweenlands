package thebetweenlands.client.audio.ambience;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.sounds.SoundManager;

public final class AmbienceManager {
    public static final AmbienceManager INSTANCE = new AmbienceManager();

    private final Map<AmbienceLayer, List<AmbienceType>> layers = new LinkedHashMap<>();
    private final List<AmbienceSound> tracks = new ArrayList<>();
    private LocalPlayer player;

    private AmbienceManager() {
        AmbienceRegistry.register(this);
    }

    public void registerAmbience(AmbienceType type) {
        var types = layers.computeIfAbsent(type.getAmbienceLayer(), layer -> new ArrayList<>());
        types.add(type);
        types.sort(Comparator.comparingInt(AmbienceType::getPriority).reversed());
    }

    public void tick(Minecraft client) {
        SoundManager sounds = client.getSoundManager();
        if (player != client.player) {
            for (AmbienceSound track : tracks) {
                track.stopImmediately();
                sounds.stop(track);
            }
            tracks.clear();
            player = client.player;
        }
        if (player == null || client.isPaused()) {
            return;
        }

        tracks.removeIf(track -> track.isStopped() || track.hasStarted() && !sounds.isActive(track));
        boolean scheduled = false;
        for (var entry : layers.entrySet()) {
            for (AmbienceType type : entry.getValue()) {
                type.setPlayer(player);
            }
            List<AmbienceType> audible = new ArrayList<>();
            boolean duck = false;
            for (AmbienceType type : entry.getValue()) {
                if (audible.size() >= entry.getKey().getMaxTracks() || !type.isActiveInWorld(player.level()) || !type.isActive()) {
                    continue;
                }
                audible.add(type);
                AmbienceSound track = findTrack(type);
                if (track == null && !scheduled) {
                    track = new AmbienceSound(type, player, this);
                    tracks.add(track);
                    scheduled = true;
                }
                if (track != null) {
                    track.setAllowed(true, duck);
                }
                float lowerVolume = type.getLowerPriorityVolume();
                if (lowerVolume <= 0.0F) {
                    break;
                }
                duck |= lowerVolume < 1.0F;
            }
            for (AmbienceSound track : tracks) {
                if (track.type().getAmbienceLayer() == entry.getKey() && !audible.contains(track.type())) {
                    track.setAllowed(false, false);
                }
            }
        }

        for (AmbienceSound track : tracks) {
            track.startWhenReady(sounds);
        }
    }

    private AmbienceSound findTrack(AmbienceType type) {
        for (AmbienceSound track : tracks) {
            if (track.type() == type) {
                return track;
            }
        }
        return null;
    }

    float lowerPriorityVolume() {
        float lowest = Float.MAX_VALUE;
        for (AmbienceSound track : tracks) {
            float volume = track.type().getLowerPriorityVolume();
            if (volume > 0.0F) {
                lowest = Math.min(lowest, volume);
            }
        }
        return lowest;
    }

    public boolean shouldStopMusic() {
        if (player != Minecraft.getInstance().player) {
            return false;
        }
        for (AmbienceSound track : tracks) {
            if (!track.isStopped() && track.type().stopsMusic()) {
                return true;
            }
        }
        return false;
    }
}

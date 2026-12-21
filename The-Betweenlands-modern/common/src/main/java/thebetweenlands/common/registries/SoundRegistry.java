package thebetweenlands.common.registries;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.sounds.SoundEvent;

public final class SoundRegistry {
    public static final List<SoundEvent> SOUNDS = new ArrayList<>();
    public static final SoundEvent EXAMPLE = reg("example");

    private SoundRegistry() {
    }

    private static SoundEvent reg(String name) {
        SoundEvent event = SoundEvent.createVariableRangeEvent(BlockRegistry.id(name));
        SOUNDS.add(event);
        return event;
    }

    static void registerSounds(WorldgenRegistry.Registrar<SoundEvent> registrar) {
        for (SoundEvent sound : SOUNDS) {
            registrar.register(sound.getLocation().getPath(), () -> sound);
        }
    }
}

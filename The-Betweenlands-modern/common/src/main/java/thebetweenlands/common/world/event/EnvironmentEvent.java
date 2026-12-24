package thebetweenlands.common.world.event;

import net.minecraft.util.RandomSource;

public interface EnvironmentEvent {
    boolean isActive();

    void setActive(boolean active, RandomSource random);
}

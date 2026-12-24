package thebetweenlands.common.world.event;

import java.util.concurrent.TimeUnit;
import net.minecraft.util.RandomSource;
import net.minecraft.nbt.CompoundTag;

public abstract class SeasonalEnvironmentEvent implements EnvironmentEvent {
    private final long startDate;
    private final int durationDays;
    private boolean active;
    private boolean wasSet;

    protected SeasonalEnvironmentEvent(long startDate, int durationDays) {
        this.startDate = startDate;
        this.durationDays = durationDays;
    }

    public boolean isActive() {
        return active;
    }

    @Override
    public void setActive(boolean active, RandomSource random) {
        this.active = active;
    }

    void updateSeason(long now, boolean enabled) {
        // The original whole-day conversion truncates negative fractions toward zero.
        long day = TimeUnit.MILLISECONDS.toDays(now - startDate);
        if (enabled && day >= 0 && day <= durationDays) {
            if (!active && !wasSet) {
                active = true;
                wasSet = true;
            }
        } else if (wasSet) {
            active = false;
            wasSet = false;
        }
    }

    void load(CompoundTag tag) {
        active = tag.getBoolean("active");
        wasSet = tag.getBoolean("wasSet");
    }

    CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.putBoolean("active", active);
        tag.putBoolean("wasSet", wasSet);
        return tag;
    }
}

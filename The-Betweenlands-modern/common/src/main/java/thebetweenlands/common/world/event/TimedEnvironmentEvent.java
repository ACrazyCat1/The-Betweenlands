package thebetweenlands.common.world.event;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;

public abstract class TimedEnvironmentEvent implements EnvironmentEvent {
    private boolean active;
    private int ticks;
    private int startTicks;
    private int nextDuration;

    protected abstract int getOffTime(RandomSource random);

    protected abstract int getOnTime(RandomSource random);

    public boolean isActive() {
        return active;
    }

    protected boolean canActivate() {
        return true;
    }

    @Override
    public void setActive(boolean active, RandomSource random) {
        if (!active) {
            resetInactive(random);
        } else if (canActivate()) {
            this.active = true;
            onActivate(random);
            ticks = startTicks = getOnTime(random);
            nextDuration = getOffTime(random);
        }
    }

    protected void limitRemainingTicks(int limit) {
        ticks = Math.min(ticks, limit);
    }

    protected void resetInactive(RandomSource random) {
        active = false;
        ticks = startTicks = getOffTime(random);
        nextDuration = getOnTime(random);
    }

    protected void onActivate(RandomSource random) {
    }

    public void tick(RandomSource random) {
        if (--ticks <= 0) {
            active = !active;
            if (active) onActivate(random);
            ticks = startTicks = nextDuration;
            nextDuration = active ? getOffTime(random) : getOnTime(random);
        }
    }

    void load(CompoundTag tag) {
        RandomSource random = RandomSource.create();
        active = tag.getBoolean("active");
        ticks = tag.getInt("ticks");
        if (ticks <= 0) {
            ticks = active ? getOnTime(random) : getOffTime(random);
        }
        startTicks = Math.max(ticks, tag.getInt("startTicks"));
        nextDuration = tag.getInt("nextDuration");
        if (nextDuration <= 0) {
            nextDuration = active ? getOffTime(random) : getOnTime(random);
        }
    }

    CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.putBoolean("active", active);
        tag.putInt("ticks", ticks);
        tag.putInt("startTicks", startTicks);
        tag.putInt("nextDuration", nextDuration);
        return tag;
    }
}

package thebetweenlands.common.capability.mud_walker;

import net.minecraft.world.entity.player.Player;

public interface MudWalkerCapability {
    static MudWalkerCapability of(Player player) {
        return (MudWalkerCapability) player;
    }

    long betweenlands$mudWalkerUntil();
    void betweenlands$setMudWalkerUntil(long time);

    default boolean isActive() {
        return getRemainingActiveTicks() > 0;
    }

    default int getRemainingActiveTicks() {
        long until = betweenlands$mudWalkerUntil();
        return until < 0 ? 0 : Math.clamp(until - ((Player) this).level().getGameTime(), 0, Integer.MAX_VALUE);
    }

    default void setActive(int duration) {
        betweenlands$setMudWalkerUntil(duration > 0 ? ((Player) this).level().getGameTime() + duration : -1L);
    }
}

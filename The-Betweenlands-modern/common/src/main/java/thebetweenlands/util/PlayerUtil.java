package thebetweenlands.util;

import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;

public class PlayerUtil {
    public interface Movement {
        void betweenlands$resetFloating(boolean vehicle);
    }

    public static void resetFloating(Entity player) {
        if (player instanceof ServerPlayer server)
            ((Movement) server.connection).betweenlands$resetFloating(false);
    }

    public static void resetVehicleFloating(Entity player) {
        if (player instanceof ServerPlayer server)
            ((Movement) server.connection).betweenlands$resetFloating(true);
    }

    public static void teleport(Entity player, double x, double y, double z) {
        player.stopRiding();
        player.teleportTo(x, y, z);
        player.fallDistance = 0;
        if (player instanceof ServerPlayer server) server.connection.resetPosition();
    }
}

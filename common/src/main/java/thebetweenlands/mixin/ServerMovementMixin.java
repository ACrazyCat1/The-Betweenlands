package thebetweenlands.mixin;

import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(ServerGamePacketListenerImpl.class)
public abstract class ServerMovementMixin implements thebetweenlands.util.PlayerUtil.Movement {
    @Shadow private boolean clientIsFloating;
    @Shadow private int aboveGroundTickCount;
    @Shadow private boolean clientVehicleIsFloating;
    @Shadow private int aboveGroundVehicleTickCount;

    public void betweenlands$resetFloating(boolean vehicle) {
        if (vehicle) {
            clientVehicleIsFloating = false;
            aboveGroundVehicleTickCount = 0;
        } else {
            clientIsFloating = false;
            aboveGroundTickCount = 0;
        }
    }
}

package thebetweenlands.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.client.gui.menu.GuiDownloadTerrainBetweenlands;
import thebetweenlands.client.render.sky.BetweenlandsSkyEffects;

@Mixin(ClientPacketListener.class)
abstract class TerrainTransitionMixin {
    // Both temporary and level-ready screens are constructed during respawn.
    @Inject(method = "handleRespawn", at = @At("HEAD"))
    private void betweenlands$begin(ClientboundRespawnPacket packet, CallbackInfo callback) {
        var client = Minecraft.getInstance();
        if (!client.isSameThread()) return;
        GuiDownloadTerrainBetweenlands.transition = GuiDownloadTerrainBetweenlands.inBetweenlands()
                || packet.commonPlayerSpawnInfo().dimension().location().equals(BetweenlandsSkyEffects.ID);
    }

    @Inject(method = "handleRespawn", at = @At("RETURN"))
    private void betweenlands$end(ClientboundRespawnPacket packet, CallbackInfo callback) {
        GuiDownloadTerrainBetweenlands.transition = false;
    }
}

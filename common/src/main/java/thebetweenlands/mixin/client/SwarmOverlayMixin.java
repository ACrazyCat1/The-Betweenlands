package thebetweenlands.mixin.client;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.client.gui.SwarmOverlayRenderer;

@Mixin(Gui.class)
abstract class SwarmOverlayMixin {
    @Unique private final SwarmOverlayRenderer betweenlands$swarm = new SwarmOverlayRenderer();

    @Inject(method = "tick(Z)V", at = @At("HEAD"))
    private void betweenlands$updateSwarm(boolean paused, CallbackInfo callback) {
        if (!paused) betweenlands$swarm.update(Minecraft.getInstance());
    }

    @Inject(method = "render", at = @At("TAIL"))
    private void betweenlands$renderSwarm(GuiGraphics graphics, DeltaTracker ticks, CallbackInfo callback) {
        if (!Minecraft.getInstance().options.hideGui) {
            betweenlands$swarm.render(graphics, ticks.getGameTimeDeltaPartialTick(false));
        }
    }
}

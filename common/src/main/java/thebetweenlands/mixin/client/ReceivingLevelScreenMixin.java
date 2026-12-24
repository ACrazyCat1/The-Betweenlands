package thebetweenlands.mixin.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ReceivingLevelScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.client.gui.menu.GuiDownloadTerrainBetweenlands;
import thebetweenlands.client.gui.menu.GuiMainMenuBackground;

@Mixin(ReceivingLevelScreen.class)
abstract class ReceivingLevelScreenMixin {
    @Unique private final GuiMainMenuBackground betweenlands$background =
            GuiDownloadTerrainBetweenlands.transition || GuiDownloadTerrainBetweenlands.inBetweenlands()
                    ? new GuiMainMenuBackground() : null;

    @Inject(method = "tick", at = @At("HEAD"))
    private void betweenlands$tick(CallbackInfo callback) {
        if (betweenlands$background != null) betweenlands$background.tick();
    }

    @Inject(method = "renderBackground", at = @At("HEAD"), cancellable = true)
    private void betweenlands$terrain(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo callback) {
        if (betweenlands$background == null) return;
        betweenlands$background.render(graphics, partialTick);
        callback.cancel();
    }
}

package thebetweenlands.mixin.client;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.client.gui.GuiFishStaminaBar;

@Mixin(Gui.class)
abstract class FishStaminaBarMixin {
    @Inject(method = "render", at = @At("TAIL"))
    private void betweenlands$fishStamina(GuiGraphics graphics, DeltaTracker ticks, CallbackInfo callback) {
        var client = Minecraft.getInstance();
        if (!client.options.hideGui && client.player != null && !client.player.isSpectator()) {
            GuiFishStaminaBar.render(graphics, client.player);
        }
    }
}

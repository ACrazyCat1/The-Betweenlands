package thebetweenlands.mixin.client;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.LogoRenderer;
import net.minecraft.client.gui.components.SplashRenderer;
import net.minecraft.client.gui.screens.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.client.gui.menu.GuiBLMainMenu;

@Mixin(TitleScreen.class)
abstract class TitleScreenMixin {
    @Unique private final GuiBLMainMenu betweenlands$menu = new GuiBLMainMenu();

    @Inject(method = "tick", at = @At("TAIL"))
    private void betweenlands$tick(CallbackInfo callback) {
        if (GuiBLMainMenu.ENABLED) betweenlands$menu.background.tick();
    }

    @Inject(method = "renderPanorama", at = @At("HEAD"), cancellable = true)
    private void betweenlands$background(GuiGraphics graphics, float partialTick, CallbackInfo callback) {
        if (!GuiBLMainMenu.ENABLED) return;
        betweenlands$menu.background.render(graphics, partialTick);
        callback.cancel();
    }

    @Redirect(method = "render", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gui/components/LogoRenderer;renderLogo(Lnet/minecraft/client/gui/GuiGraphics;IF)V"))
    private void betweenlands$logo(LogoRenderer renderer, GuiGraphics graphics, int width, float alpha,
                                  GuiGraphics frame, int mouseX, int mouseY, float partialTick) {
        if (GuiBLMainMenu.ENABLED) betweenlands$menu.renderLogo(graphics, partialTick, alpha);
        else renderer.renderLogo(graphics, width, alpha);
    }

    @Redirect(method = "render", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gui/components/SplashRenderer;render(Lnet/minecraft/client/gui/GuiGraphics;ILnet/minecraft/client/gui/Font;I)V"))
    private void betweenlands$splash(SplashRenderer splash, GuiGraphics graphics, int width, Font font, int color) {
        if (!GuiBLMainMenu.ENABLED) splash.render(graphics, width, font, color);
    }
}

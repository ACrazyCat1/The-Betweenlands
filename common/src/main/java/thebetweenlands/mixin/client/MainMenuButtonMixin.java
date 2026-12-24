package thebetweenlands.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.client.gui.menu.GuiBLMainMenu;
import thebetweenlands.client.gui.menu.GuiButtonMainMenu;

@Mixin(AbstractButton.class)
abstract class MainMenuButtonMixin extends AbstractWidget {
    protected MainMenuButtonMixin(int x, int y, int width, int height, Component message) {
        super(x, y, width, height, message);
    }

    @Inject(method = "renderWidget", at = @At("HEAD"), cancellable = true)
    private void betweenlands$skin(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo callback) {
        if (GuiBLMainMenu.ENABLED && Minecraft.getInstance().screen instanceof TitleScreen
                && getHeight() == 20 && getWidth() > 20 && getWidth() <= 200) {
            GuiButtonMainMenu.render((AbstractButton) (Object) this, graphics, alpha);
            callback.cancel();
        }
    }
}

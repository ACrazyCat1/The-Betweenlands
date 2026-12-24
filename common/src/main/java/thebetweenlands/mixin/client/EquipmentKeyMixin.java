package thebetweenlands.mixin.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.client.handler.equipment.EquipmentScreen;
import thebetweenlands.client.network.RecruitmentKeys;

@Mixin(KeyboardHandler.class)
abstract class EquipmentKeyMixin {
    // Vanilla's creative toolbar also binds C and can consume the shared key mapping.
    @Inject(method = "keyPress", at = @At("HEAD"), cancellable = true)
    private void betweenlands$equipmentKey(long window, int key, int scan, int action, int mods, CallbackInfo callback) {
        if (action != GLFW.GLFW_PRESS || !RecruitmentKeys.MENU.matches(key, scan)) return;
        var client = Minecraft.getInstance();
        if (window != client.getWindow().getWindow() || client.screen != null || client.getOverlay() != null
                || client.player == null || !client.player.isAlive() || client.player.isSpectator()
                || InputConstants.isKeyDown(window, GLFW.GLFW_KEY_F3)) return;
        client.setScreen(new EquipmentScreen());
        callback.cancel();
    }
}

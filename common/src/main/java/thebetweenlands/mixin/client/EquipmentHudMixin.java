package thebetweenlands.mixin.client;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.HumanoidArm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.common.capability.equipment.EnumEquipmentInventory;
import thebetweenlands.common.capability.equipment.EquipmentInventory;

@Mixin(Gui.class)
abstract class EquipmentHudMixin {
    @Inject(method = "render", at = @At("TAIL"))
    private void betweenlands$equipment(GuiGraphics graphics, DeltaTracker ticks, CallbackInfo callback) {
        var client = Minecraft.getInstance();
        var player = client.player;
        if (client.options.hideGui || player == null || player.isSpectator()) return;
        var equipment = EquipmentInventory.of(player);
        boolean right = player.getMainArm() == HumanoidArm.RIGHT;
        int y = graphics.guiHeight() - 19;
        for (var type : EnumEquipmentInventory.values()) {
            int x = graphics.guiWidth() / 2 + (right ? 93 : -109);
            boolean visible = false;
            for (int slot = 0; slot < equipment.size(type); slot++) {
                var stack = equipment.get(type, slot);
                if (stack.isEmpty()) continue;
                graphics.renderItem(stack, x, y);
                graphics.renderItemDecorations(client.font, stack, x, y);
                x += right ? 8 : -8;
                visible = true;
            }
            if (visible) y -= 13;
        }
    }
}

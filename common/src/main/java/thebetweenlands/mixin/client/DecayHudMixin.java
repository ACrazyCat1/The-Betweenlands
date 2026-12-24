package thebetweenlands.mixin.client;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.common.capability.decay.DecayStats;
import thebetweenlands.common.registries.BlockRegistry;

@Mixin(Gui.class)
abstract class DecayHudMixin {
    @Unique private final RandomSource betweenlands$jitter = RandomSource.create();

    @Inject(method = "render", at = @At("TAIL"))
    private void betweenlands$bar(GuiGraphics graphics, DeltaTracker ticks, CallbackInfo ci) {
        var client = Minecraft.getInstance();
        var player = client.player;
        if (client.options.hideGui || player == null || !DecayStats.isDecayEnabled(player)) return;
        int remaining = 20 - DecayStats.of(player).level();
        int top = graphics.guiHeight() - 49;
        if (player.getVehicle() instanceof LivingEntity mount) {
            int hearts = Math.min(30, (int) (mount.getMaxHealth() + 0.5F) / 2);
            top -= 10 * ((hearts + 9) / 10);
        }
        if (player.isUnderWater() || player.getAirSupply() < player.getMaxAirSupply()) top -= 10;
        var texture = BlockRegistry.id("textures/gui/decay_bar.png");
        RenderSystem.enableBlend();
        for (int i = 0; i < 10; i++) {
            int x = graphics.guiWidth() / 2 + 81 - i * 8;
            int y = top;
            if (player.tickCount % (remaining * 3 + 1) == 0) y += betweenlands$jitter.nextInt(3) - 1;
            graphics.blit(texture, x, y, 18, 0, 9, 9);
            if (i * 2 + 1 < remaining) graphics.blit(texture, x, y, 0, 0, 9, 9);
            if (i * 2 + 1 == remaining) graphics.blit(texture, x + 1, y, 9, 0, 9, 9);
        }
        RenderSystem.disableBlend();
    }
}

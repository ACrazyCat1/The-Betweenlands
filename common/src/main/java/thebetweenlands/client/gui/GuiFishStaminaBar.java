package thebetweenlands.client.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import thebetweenlands.common.entity.mobs.EntityAnadia;
import thebetweenlands.common.entity.projectiles.EntityBLFishHook;
import thebetweenlands.common.registries.BlockRegistry;

public final class GuiFishStaminaBar {
    private static final ResourceLocation GUI_TEXTURE = BlockRegistry.id("textures/gui/fish_stamina_bar.png");

    private GuiFishStaminaBar() {}

    public static void render(GuiGraphics graphics, Player player) {
        for (var hook : player.level().getEntitiesOfClass(EntityBLFishHook.class, player.getBoundingBox().inflate(33))) {
            if (hook.getAngler() == player && hook.getVehicle() instanceof EntityAnadia fish) {
                renderStaminaBar(graphics, fish);
                break;
            }
        }
    }

    private static void renderStaminaBar(GuiGraphics graphics, EntityAnadia fish) {
        var data = fish.animation();
        if (!data.contains("StaminaTicks")) return;
        int x = graphics.guiWidth() / 2 - 128;
        int y = Math.max(0, graphics.guiHeight() / 2 - 120);
        int frame = (int) (fish.level().getGameTime() / 4 % 4) * 16;
        int stamina = data.getInt("StaminaTicks");
        if (stamina <= 0) {
            graphics.blit(GUI_TEXTURE, x + 240, y + 4, frame * 2, 160, 32, 16);
            return;
        }
        graphics.blit(GUI_TEXTURE, x, y + 2, 0, 0, 256, 25);
        graphics.enableScissor(x + 4, y, x + 252, y + 19);
        if (data.getBoolean("TreasureFish")) {
            graphics.blit(GUI_TEXTURE, x + data.getInt("TreasureTicks") / 4, y + 1,
                    data.getBoolean("TreasureUnlocked") ? 16 : 0, 128, 16, 16);
        }
        int fishX = x + 256 - stamina * 256 / 180;
        int delay = Math.min(10, data.getInt("EscapeDelay"));
        int crabFrame = delay < 10 ? (fish.tickCount % 4) * 16 : frame;
        graphics.blit(GUI_TEXTURE, fishX - 8, y + 1, frame, 48, 16, 16);
        graphics.blit(GUI_TEXTURE, x + data.getInt("Obstruction3") / 2 - 8, y + 2, frame, 112, 16, 16);
        graphics.blit(GUI_TEXTURE, x + 248 - Math.min(256, data.getInt("EscapeTicks") / 4), y + 2 + delay, crabFrame, 144, 16, 16);
        graphics.blit(GUI_TEXTURE, x + data.getInt("Obstruction0") - 8, y, frame, 64, 16, 16);
        graphics.blit(GUI_TEXTURE, x + data.getInt("Obstruction2") - 8, y, frame, 96, 16, 16);
        graphics.blit(GUI_TEXTURE, x + data.getInt("Obstruction1") - 8, y, frame, 80, 16, 16);
        graphics.disableScissor();
    }
}

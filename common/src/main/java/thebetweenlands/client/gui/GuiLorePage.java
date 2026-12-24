package thebetweenlands.client.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.registries.BlockRegistry;

public final class GuiLorePage extends Screen {
    private final ResourceLocation texture;

    public GuiLorePage(ItemStack stack) {
        super(stack.getHoverName());
        String key = stack.getDescriptionId();
        texture = BlockRegistry.id("textures/gui/lore/" + key.substring(key.lastIndexOf('.') + 1) + ".png");
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.blit(texture, (width - 214) / 2, (height - 260) / 2, 0, 0, 214, 260, 214, 260);
    }

    @Override
    public boolean mouseClicked(double x, double y, int button) {
        onClose();
        return true;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}

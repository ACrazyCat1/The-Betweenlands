package thebetweenlands.client.gui.inventory;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.registries.BlockRegistry;

abstract class BetweenlandsContainerScreen<M extends AbstractContainerMenu> extends AbstractContainerScreen<M> {
    private final ResourceLocation background;
    protected int textureSize = 256;
    protected int ticks;

    protected BetweenlandsContainerScreen(M menu, Inventory inventory, Component title,
                                          String texture, int width, int height, int labelY) {
        super(menu, inventory, title);
        background = BlockRegistry.id("textures/gui/" + texture + ".png");
        imageWidth = width;
        imageHeight = height;
        titleLabelY = labelY;
        inventoryLabelY = height - 94;
    }

    @Override
    protected void containerTick() {
        super.containerTick();
        ticks++;
    }

    protected ResourceLocation texture() {
        return background;
    }

    protected void blit(GuiGraphics graphics, int x, int y, int u, int v, int width, int height) {
        graphics.blit(texture(), leftPos + x, topPos + y, u, v, width, height, textureSize, textureSize);
    }

    protected void ghost(GuiGraphics graphics, int index, ItemStack stack) {
        var slot = menu.getSlot(index);
        if (slot.hasItem() || stack.isEmpty()) return;
        graphics.renderFakeItem(stack, leftPos + slot.x, topPos + slot.y);
        graphics.fill(leftPos + slot.x, topPos + slot.y, leftPos + slot.x + 16, topPos + slot.y + 16, 200, 0xa68b8b8b);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        RenderSystem.enableBlend();
        blit(graphics, 0, 0, 0, 0, imageWidth, imageHeight);
        RenderSystem.disableBlend();
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        if (titleLabelY >= 0) {
            graphics.drawString(font, title, imageWidth / 2 - font.width(title) / 2, titleLabelY, 0x404040, false);
        }
        if (inventoryLabelY >= 0) {
            graphics.drawString(font, playerInventoryTitle, inventoryLabelX, inventoryLabelY, 0x404040, false);
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
    }
}

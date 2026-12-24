package thebetweenlands.client.gui.inventory;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;

public final class GuiAmphibiousArmor<M extends AbstractContainerMenu> extends BetweenlandsContainerScreen<M> {
    private final View view;

    public interface View {
        int upgradeSlots();
        float damageFraction(int index);
        ItemStack filter(int index);
    }

    public GuiAmphibiousArmor(M menu, Inventory inventory, Component title, View view) {
        super(menu, inventory, title, "amphibious_armor", 202, 221, -1);
        this.view = view;
        textureSize = 512;
        inventoryLabelX = 20;
    }

    private void frame(GuiGraphics graphics, int index, float alpha) {
        RenderSystem.setShaderColor(1, 1, 1, alpha);
        blit(graphics, 39, 55, 1 + index / 4 * 126, 222 + index % 4 * 59, 124, 57);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        super.renderBg(graphics, partialTick, mouseX, mouseY);
        RenderSystem.enableBlend();
        float time = (ticks % 51 + partialTick) / 5F;
        int index = Mth.floor(time);
        if (index == 0) frame(graphics, 0, time);
        else if (index < 7) {
            frame(graphics, index, 1 - (time - index));
            frame(graphics, index + 1, time - index);
        } else if (index == 7) frame(graphics, 7, 8 - time);
        RenderSystem.setShaderColor(1, 1, 1, 1);
        int count = view.upgradeSlots();
        for (int i = 0; i < count; i++) {
            if (menu.getSlot(i).hasItem()) blit(graphics, 39, 55, 253, 163 + i * 59, 124, 57);
        }
        if (count < 4) blit(graphics, 67, 81, 222, 0, 34, 35);
        if (count < 5) blit(graphics, 101, 81, 256, 0, 34, 35);
        RenderSystem.disableBlend();
        for (int i = 0; i < count; i++) {
            var slot = menu.getSlot(i);
            if (!slot.hasItem()) {
                if (hasShiftDown()) ghost(graphics, i, view.filter(i));
            } else if (view.damageFraction(i) > 0) {
                float remaining = Math.max(0, 1 - view.damageFraction(i));
                int x = leftPos + slot.x;
                int y = topPos + slot.y - 4;
                graphics.fill(x, y, x + 16, y + 2, 0xff000000);
                graphics.fill(x, y, x + Math.round(remaining * 16), y + 1, 0xff000000 | Mth.hsvToRgb(remaining / 3, 1, 1));
            }
        }
    }
}

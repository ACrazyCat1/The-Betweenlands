package thebetweenlands.client.gui.inventory;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.client.gui.GuiButtonNoClickSound;

public final class GuiFishTrimmingTable<M extends AbstractContainerMenu> extends BetweenlandsContainerScreen<M> {
    private final View view;

    public interface View {
        ItemStack preview(int output);
    }

    public GuiFishTrimmingTable(M menu, Inventory inventory, Component title, View view) {
        super(menu, inventory, title, "fish_trimming_table", 176, 226, 11);
        this.view = view;
        inventoryLabelY++;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        super.renderBg(graphics, partialTick, mouseX, mouseY);
        for (int i = 0; i < 3; i++) {
            ItemStack result = view.preview(i + 1);
            if (result.isEmpty()) continue;
            int x = leftPos + 44 + 36 * i;
            int y = topPos + 77;
            graphics.renderFakeItem(result, x, y);
            graphics.fill(x, y, x + 16, y + 16, 200, 0xc8c0c0c0);
            graphics.renderItemDecorations(font, result, x, y);
        }
    }

    @Override
    protected void init() {
        super.init();
        addRenderableWidget(new GuiButtonNoClickSound(leftPos + 48, topPos + 111, 80, 20,
                Component.translatable("gui.bl.fish_trimming_table.butcher"),
                button -> minecraft.gameMode.handleInventoryButtonClick(menu.containerId, 0)));
    }
}

package thebetweenlands.client.gui.inventory;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import thebetweenlands.common.registries.BlockRegistry;

public final class GuiDraetonUpgrades<M extends AbstractContainerMenu> extends BetweenlandsContainerScreen<M> {
    private final View view;

    public interface View {
        int leakCount();
    }

    public GuiDraetonUpgrades(M menu, Inventory inventory, Component title, View view) {
        super(menu, inventory, title, "draeton_upgrades_0", 182, 256, -1);
        this.view = view;
        inventoryLabelX = 12;
        inventoryLabelY++;
    }

    @Override
    protected ResourceLocation texture() {
        int stage = Math.min(3, (view.leakCount() + 1) / 2);
        return BlockRegistry.id("textures/gui/draeton_upgrades_" + stage + ".png");
    }

    @Override
    protected void renderTooltip(GuiGraphics graphics, int x, int y) {
        super.renderTooltip(graphics, x, y);
        if (hoveredSlot == null || hoveredSlot.hasItem() || hoveredSlot.index > 10) return;
        int slot = hoveredSlot.index;
        String key = slot < 6 ? "puller" : slot < 10 ? "upgrade_utility" : "upgrade_anchor";
        graphics.renderTooltip(font, Component.translatable("gui.bl.draeton.main." + key), x, y);
    }
}

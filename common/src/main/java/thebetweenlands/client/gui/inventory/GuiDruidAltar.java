package thebetweenlands.client.gui.inventory;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import thebetweenlands.common.item.LegacyItem;
import thebetweenlands.common.registries.ItemRegistry;

public final class GuiDruidAltar<M extends AbstractContainerMenu> extends BetweenlandsContainerScreen<M> {
    private final View view;

    public interface View {
        boolean active();
    }

    public GuiDruidAltar(M menu, Inventory inventory, Component title, View view) {
        super(menu, inventory, title, "druid_altar", 176, 168, -1);
        this.view = view;
        inventoryLabelY = -1;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        super.renderBg(graphics, partialTick, mouseX, mouseY);
        for (int slot = 1; slot <= 4; slot++) {
            int piece = (firstPiece + slot - 1) % 4 + 1;
            ghost(graphics, slot, LegacyItem.setMetadata(ItemRegistry.SWAMP_TALISMAN.get().getDefaultInstance(), piece));
        }
    }

    private int firstPiece;
    private int nextPiece;

    @Override
    protected void containerTick() {
        super.containerTick();
        if (minecraft.level.getGameTime() % 40 == 0) firstPiece = nextPiece++ % 4;
        if (view.active()) onClose();
    }
}

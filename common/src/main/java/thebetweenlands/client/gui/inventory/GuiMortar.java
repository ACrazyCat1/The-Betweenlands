package thebetweenlands.client.gui.inventory;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import thebetweenlands.common.registries.ItemRegistry;

public final class GuiMortar<M extends AbstractContainerMenu> extends BetweenlandsContainerScreen<M> {
    private final View view;

    public interface View {
        int progress();
    }

    public GuiMortar(M menu, Inventory inventory, Component title, View view) {
        super(menu, inventory, title, "pestle_and_mortar", 176, 166, -1);
        this.view = view;
        inventoryLabelY = -1;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        super.renderBg(graphics, partialTick, mouseX, mouseY);
        blit(graphics, 45, 69, 0, 166, view.progress(), 6);
        ghost(graphics, 3, ItemRegistry.LIFE_CRYSTAL.get().getDefaultInstance());
    }
}

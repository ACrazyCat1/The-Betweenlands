package thebetweenlands.client.gui.inventory;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import thebetweenlands.common.item.LegacyItem;
import thebetweenlands.common.registries.ItemRegistry;

public final class GuiAnimator<M extends AbstractContainerMenu> extends BetweenlandsContainerScreen<M> {
    private final View view;

    public interface View {
        int crystalLife();
        boolean validFocalItem();
        int requiredLife();
        boolean running();
        boolean itemAnimated();
        boolean closeOnFinish();
        int fuelBurnProgress();
        int fuelConsumed();
        int requiredFuel();
    }

    public GuiAnimator(M menu, Inventory inventory, Component title, View view) {
        super(menu, inventory, title, "animator", 174, 164, -1);
        this.view = view;
        inventoryLabelY = -1;
    }

    @Override
    protected void containerTick() {
        super.containerTick();
        if (view.itemAnimated() && view.closeOnFinish()) onClose();
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        super.renderBg(graphics, partialTick, mouseX, mouseY);
        if (menu.getSlot(1).hasItem()) {
            int offset = (int) (40 - view.crystalLife() / 3F);
            blit(graphics, 39, 8 + offset, 175, 2 + offset, 6, 42);
            if (view.validFocalItem()) {
                RenderSystem.enableBlend();
                float pulse = (float) Math.cos((ticks + partialTick) / 10F);
                RenderSystem.setShaderColor(1, 0.1F, 0.1F, 0.35F + (pulse + 1) * 0.325F);
                blit(graphics, 39, 8 + offset, 175, 2 + offset, 6, view.requiredLife() / 3);
                RenderSystem.setShaderColor(1, 1, 1, 1);
                RenderSystem.disableBlend();
            }
        } else {
            ghost(graphics, 1, ItemRegistry.LIFE_CRYSTAL.get().getDefaultInstance());
        }
        if (view.running() && view.requiredFuel() > 0) {
            int burn = view.fuelBurnProgress();
            blit(graphics, 129, 8 + burn, 175, 2 + burn, 6, 42);
            double progress = (view.fuelConsumed() + burn / 42.0) / view.requiredFuel();
            if (progress <= 0.66) {
                int width = (int) (progress / 0.66 * 32);
                blit(graphics, 51, 65, 182, 18, width, 2);
                blit(graphics, 123 - width, 65, 254 - width, 18, width, 2);
            } else if (progress <= 1) {
                int height = (int) ((progress - 0.66) / 0.4 * 19);
                blit(graphics, 51, 65 - height, 182, 18 - height, 72, 2 + height);
            }
        }
        ghost(graphics, 2, LegacyItem.setMetadata(ItemRegistry.ITEMS_MISC.get().getDefaultInstance(), 18));
    }
}

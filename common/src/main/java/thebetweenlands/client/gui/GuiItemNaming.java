package thebetweenlands.client.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import thebetweenlands.common.network.serverbound.PlayerActionPayload;
import thebetweenlands.common.registries.BlockRegistry;

public final class GuiItemNaming extends Screen {
    static final ResourceLocation TEXTURE = BlockRegistry.id("textures/gui/item_renaming.png");
    private final InteractionHand hand;
    private EditBox name;

    public GuiItemNaming(InteractionHand hand, Component title) {
        super(title);
        this.hand = hand;
    }

    @Override
    protected void init() {
        int x = (width - 181) / 2;
        int y = (height - 55) / 2;
        String previous = name == null ? "" : name.getValue();
        name = addRenderableWidget(new EditBox(font, x + 22, y + 17, 136, 20, getTitle()));
        name.setMaxLength(20);
        name.setTextColor(0x55ff55);
        name.setValue(previous);
        addRenderableWidget(new GuiItemNamingButton(x, y - 18, button -> {
            PlayerActionPayload.rename(hand, name.getValue()).send();
            onClose();
        }));
    }

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.renderBackground(graphics, mouseX, mouseY, partialTick);
        graphics.blit(TEXTURE, (width - 181) / 2, (height - 55) / 2, 0, 0, 181, 55);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}

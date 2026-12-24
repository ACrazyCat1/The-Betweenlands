package thebetweenlands.client.gui;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.network.chat.Component;

public final class GuiButtonNoClickSound extends Button {
    public GuiButtonNoClickSound(int x, int y, int width, int height, Component label, OnPress action) {
        super(x, y, width, height, label, action, DEFAULT_NARRATION);
    }

    @Override
    public void playDownSound(SoundManager sounds) {}
}

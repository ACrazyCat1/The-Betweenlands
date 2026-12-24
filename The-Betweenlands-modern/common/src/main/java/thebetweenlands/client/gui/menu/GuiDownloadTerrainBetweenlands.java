package thebetweenlands.client.gui.menu;

import net.minecraft.client.Minecraft;
import thebetweenlands.client.render.sky.BetweenlandsSkyEffects;

public final class GuiDownloadTerrainBetweenlands {
    public static boolean transition;

    public static boolean inBetweenlands() {
        var level = Minecraft.getInstance().level;
        return level != null && level.dimension().location().equals(BetweenlandsSkyEffects.ID);
    }
}

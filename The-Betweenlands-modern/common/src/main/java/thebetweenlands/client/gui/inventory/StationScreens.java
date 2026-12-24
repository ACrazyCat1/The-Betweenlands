package thebetweenlands.client.gui.inventory;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import thebetweenlands.common.fluid.BetweenlandsLiquid;
import thebetweenlands.common.inventory.container.ContainerFishTrimmingTable;
import thebetweenlands.common.inventory.container.StationInventory;

public final class StationScreens {
    private StationScreens() {}

    public static AbstractContainerScreen<AbstractContainerMenu> create(AbstractContainerMenu menu, Inventory inventory,
                                                                       Component title) {
        var data = StationInventory.of(menu);
        return switch (data.kind) {
            case ANIMATOR -> new GuiAnimator<>(menu, inventory, title, new GuiAnimator.View() {
                public int crystalLife() { return data.get(0); }
                public boolean validFocalItem() { return data.get(1) != 0; }
                public int requiredLife() { return data.get(2); }
                public boolean running() { return data.get(3) != 0; }
                public boolean itemAnimated() { return data.get(4) != 0; }
                public boolean closeOnFinish() { return data.get(5) != 0; }
                public int fuelBurnProgress() { return data.get(6); }
                public int fuelConsumed() { return data.get(7); }
                public int requiredFuel() { return data.get(8); }
            });
            case SULFUR_FURNACE -> new GuiBLFurnace<>(menu, inventory, title, new FurnaceView(data));
            case SULFUR_FURNACE_DUAL -> new GuiBLDualFurnace<>(menu, inventory, title, new FurnaceView(data));
            case BARREL -> new GuiTarBarrel<>(menu, inventory, title, () -> fluidDisplay(data));
            case CENSER -> new GuiCenser<>(menu, inventory, title, new GuiCenser.View() {
                public float inputFraction() { return data.get(3) / (float) Math.max(1, data.get(4)); }
                public float fuelFraction() { return data.get(5) / (float) Math.max(1, data.get(6)); }
                public int effectColor() { return 0xff000000 | (data.get(7) & 0xffff) << 8 | (data.get(8) & 255); }
                public List<Component> effects() { return List.of(); }
                public FluidDisplay fluid() { return fluidDisplay(data); }
            });
            case CRAB_POT_FILTER -> new GuiCrabPotFilter<>(menu, inventory, title, new GuiCrabPotFilter.View() {
                public boolean hasBaitProgress() { return data.get(0) > 0; }
                public int baitPixels(int scale) { return data.get(0) * scale / 600; }
                public int filteringPixels(int scale) { return data.get(1) * scale / 200; }
            });
            case DRAETON_BURNER -> new GuiDraetonBurner<>(menu, inventory, title, new GuiDraetonBurner.View() {
                public boolean running() { return data.get(1) != 0; }
                public float fuelFraction() { return data.get(0) / 24000F; }
            });
            case DRAETON_UPGRADES -> new GuiDraetonUpgrades<>(menu, inventory, title, () -> data.get(0));
            case DRUID_ALTAR -> new GuiDruidAltar<>(menu, inventory, title, () -> data.get(0) != 0);
            case FISH_TRIMMING_TABLE -> new GuiFishTrimmingTable<>(menu, inventory, title,
                    ((ContainerFishTrimmingTable) menu)::preview);
            case FISHING_TACKLE_BOX -> new GuiFishingTackleBox(menu, inventory, title);
            case MORTAR -> new GuiMortar<>(menu, inventory, title, () -> data.get(0));
            case PURIFIER -> new GuiPurifier<>(menu, inventory, title, new GuiPurifier.View() {
                public int waterPixels(int scale) { return data.get(0) * scale / 4000; }
                public boolean purifying() { return data.get(1) > 0; }
                public int purifyingProgress() { return data.get(1) / 36; }
            });
            case SMOKING_RACK -> new GuiSmokingRack<>(menu, inventory, title, new GuiSmokingRack.View() {
                public int smokePixels(int scale) { return data.get(0) * scale / 200; }
                public int itemPixels(int row, int scale) { return data.get(1 + row) * scale / (200 * Math.max(1, data.get(4 + row))); }
            });
        };
    }

    private record FurnaceView(StationInventory data) implements GuiBLFurnace.View {
        public boolean burning(int chamber) { return data.get(chamber * 3 + 1) > 0; }
        public int burnRemaining(int chamber, int scale) {
            int duration = data.get(chamber * 3 + 2);
            return data.get(chamber * 3 + 1) * scale / (duration == 0 ? 200 : duration);
        }
        public int cookProgress(int chamber, int scale) { return data.get(chamber * 3) * scale / 200; }
    }

    private static FluidDisplay fluidDisplay(StationInventory data) {
        int index = data.get(0) - 1;
        if (data.get(1) <= 0 || index < 0 || index >= BetweenlandsLiquid.values().length) return null;
        var liquid = BetweenlandsLiquid.values()[index];
        var sprite = Minecraft.getInstance().getTextureAtlas(TextureAtlas.LOCATION_BLOCKS).apply(liquid.stillTexture());
        return new FluidDisplay(liquid.sourceBlock().getBlock().getName(), data.get(1), 8000, -1, sprite);
    }
}

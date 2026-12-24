package thebetweenlands.forge;

import net.minecraft.client.gui.screens.MenuScreens;
import thebetweenlands.common.registries.MenuRegistry;
import thebetweenlands.common.inventory.container.StationMenu;
import thebetweenlands.client.gui.inventory.StationScreens;
import thebetweenlands.client.gui.inventory.ItemInventoryScreens;
import thebetweenlands.client.gui.inventory.GuiSilkBundle;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import thebetweenlands.common.registries.BlockRegistry;

@Mod.EventBusSubscriber(modid = BlockRegistry.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class BetweenlandsItemScreens {
    @SubscribeEvent
    public static void register(net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            for (var station : StationMenu.values()) {
                MenuScreens.register(station.type(), StationScreens::create);
            }
            for (var menu : MenuRegistry.values()) {
                if (menu.armor) MenuScreens.register(menu.type(), ItemInventoryScreens::armor);
                else MenuScreens.register(menu.type(), GuiSilkBundle::new);
            }
        });
    }
}

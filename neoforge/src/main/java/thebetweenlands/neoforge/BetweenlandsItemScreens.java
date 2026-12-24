package thebetweenlands.neoforge;

import thebetweenlands.common.registries.MenuRegistry;
import thebetweenlands.common.inventory.container.StationMenu;
import thebetweenlands.client.gui.inventory.StationScreens;
import thebetweenlands.client.gui.inventory.ItemInventoryScreens;
import thebetweenlands.client.gui.inventory.GuiSilkBundle;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import thebetweenlands.common.registries.BlockRegistry;

@EventBusSubscriber(modid = BlockRegistry.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class BetweenlandsItemScreens {
    @SubscribeEvent
    public static void register(net.neoforged.neoforge.client.event.RegisterMenuScreensEvent event) {
        for (var station : StationMenu.values()) {
            event.register(station.type(), StationScreens::create);
        }
        for (var menu : MenuRegistry.values()) {
            if (menu.armor) event.register(menu.type(), ItemInventoryScreens::armor);
            else event.register(menu.type(), GuiSilkBundle::new);
        }
    }
}

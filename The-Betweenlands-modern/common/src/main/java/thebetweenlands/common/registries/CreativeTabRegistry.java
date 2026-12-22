package thebetweenlands.common.registries;

import net.minecraft.world.item.CreativeModeTab;
import thebetweenlands.client.tab.BLCreativeTabs;
import thebetweenlands.client.tab.CreativeTabBetweenlands;

public final class CreativeTabRegistry {
    private CreativeTabRegistry() {
    }

    public static void register(WorldgenRegistry.Registrar<CreativeModeTab> registrar) {
        for (CreativeTabBetweenlands tab : BLCreativeTabs.tabs()) {
            registrar.register(tab.path(), tab::build);
        }
    }
}

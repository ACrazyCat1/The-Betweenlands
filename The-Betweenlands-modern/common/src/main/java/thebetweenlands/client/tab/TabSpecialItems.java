package thebetweenlands.client.tab;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

final class TabSpecialItems extends CreativeTabBetweenlands {
    TabSpecialItems() {
        super("special", "astatos", () -> Items.MUSIC_DISC_13);
    }

    @Override
    boolean matches(String path, Item item) {
        return path.equals("astatos");
    }
}

package thebetweenlands.client.tab;

import java.util.function.Supplier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import thebetweenlands.common.item.LegacyItem;
import thebetweenlands.common.registries.BlockRegistry;

public abstract class CreativeTabBetweenlands {
    private final String path;
    private final String icon;
    private final Supplier<Item> fallback;

    CreativeTabBetweenlands(String path, String icon, Supplier<Item> fallback) {
        this.path = path;
        this.icon = icon;
        this.fallback = fallback;
    }

    public final String path() {
        return path;
    }

    public final CreativeModeTab build() {
        return CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
                .title(Component.translatable("itemGroup.thebetweenlands." + path))
                .icon(() -> BuiltInRegistries.ITEM.getOptional(BlockRegistry.id(icon))
                        .orElseGet(fallback).getDefaultInstance())
                .displayItems((parameters, output) -> {
                    for (Item item : BuiltInRegistries.ITEM) {
                        ResourceLocation id = BuiltInRegistries.ITEM.getKey(item);
                        if (id.getNamespace().equals(BlockRegistry.MOD_ID)
                                && item.isEnabled(parameters.enabledFeatures())
                                && BLCreativeTabs.category(id.getPath(), item) == this) {
                            addEntries(id.getPath(), item, output);
                        }
                    }
                })
                .build();
    }

    abstract boolean matches(String path, Item item);

    void addEntries(String path, Item item, CreativeModeTab.Output output) {
        if (item instanceof LegacyItem legacy && !legacy.variants().isEmpty()) {
            for (var variant : legacy.variants()) {
                if (path.equals("swamp_talisman") && variant.meta() == 5) continue;
                output.accept(LegacyItem.setMetadata(item.getDefaultInstance(), variant.meta()));
            }
            return;
        }
        output.accept(item);
    }
}

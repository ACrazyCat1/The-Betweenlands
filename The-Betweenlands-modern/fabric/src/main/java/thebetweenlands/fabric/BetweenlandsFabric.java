package thebetweenlands.fabric;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.PlantItems;
import thebetweenlands.common.world.gen.BetweenlandsDebugLevelSource;

public final class BetweenlandsFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        PlantItems.register((name, factory) -> Registry.register(BuiltInRegistries.ITEM,
                BlockRegistry.id(name), factory.get()));
        BlockRegistry.register((name, factory, itemName) -> {
            Block block = Registry.register(BuiltInRegistries.BLOCK, BlockRegistry.id(name), factory.get());
            Registry.register(BuiltInRegistries.ITEM, BlockRegistry.id(itemName),
                    new BlockItem(block, new Item.Properties()));
            return () -> block;
        });
        Registry.register(BuiltInRegistries.CHUNK_GENERATOR, BetweenlandsDebugLevelSource.ID,
                BetweenlandsDebugLevelSource.CODEC);
    }
}

package thebetweenlands.fabric;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.world.gen.BetweenlandsDebugLevelSource;

public final class BetweenlandsFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        Block betweenstone = Registry.register(BuiltInRegistries.BLOCK, BlockRegistry.BETWEENSTONE,
                BlockRegistry.createBetweenstone());
        Registry.register(BuiltInRegistries.ITEM, BlockRegistry.BETWEENSTONE,
                new BlockItem(betweenstone, new Item.Properties()));
        Registry.register(BuiltInRegistries.CHUNK_GENERATOR, BetweenlandsDebugLevelSource.ID,
                BetweenlandsDebugLevelSource.CODEC);
    }
}

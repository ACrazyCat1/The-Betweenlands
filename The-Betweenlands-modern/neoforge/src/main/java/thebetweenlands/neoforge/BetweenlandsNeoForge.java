package thebetweenlands.neoforge;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.PlantItems;
import thebetweenlands.common.world.gen.BetweenlandsDebugLevelSource;

@Mod(BlockRegistry.MOD_ID)
public final class BetweenlandsNeoForge {
    private static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, BlockRegistry.MOD_ID);
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, BlockRegistry.MOD_ID);
    private static final DeferredRegister<MapCodec<? extends ChunkGenerator>> CHUNK_GENERATORS =
            DeferredRegister.create(Registries.CHUNK_GENERATOR, BlockRegistry.MOD_ID);

    static {
        PlantItems.register(ITEMS::register);
        BlockRegistry.register((name, factory, itemName) -> {
            DeferredHolder<Block, Block> block = BLOCKS.register(name, factory);
            ITEMS.register(itemName, () -> new BlockItem(block.get(), new Item.Properties()));
            return block;
        });
        CHUNK_GENERATORS.register(BetweenlandsDebugLevelSource.ID.getPath(), () -> BetweenlandsDebugLevelSource.CODEC);
    }

    public BetweenlandsNeoForge(IEventBus modBus) {
        BLOCKS.register(modBus);
        ITEMS.register(modBus);
        CHUNK_GENERATORS.register(modBus);
    }
}

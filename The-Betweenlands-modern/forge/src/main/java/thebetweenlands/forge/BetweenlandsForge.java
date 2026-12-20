package thebetweenlands.forge;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.world.gen.BetweenlandsDebugLevelSource;

@Mod(BlockRegistry.MOD_ID)
public final class BetweenlandsForge {
    private static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, BlockRegistry.MOD_ID);
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, BlockRegistry.MOD_ID);
    private static final DeferredRegister<MapCodec<? extends ChunkGenerator>> CHUNK_GENERATORS =
            DeferredRegister.create(Registries.CHUNK_GENERATOR, BlockRegistry.MOD_ID);

    private static final RegistryObject<Block> BETWEENSTONE = BLOCKS.register(BlockRegistry.BETWEENSTONE.getPath(),
            BlockRegistry::createBetweenstone);

    static {
        ITEMS.register(BlockRegistry.BETWEENSTONE.getPath(), () -> new BlockItem(BETWEENSTONE.get(), new Item.Properties()));
        CHUNK_GENERATORS.register(BetweenlandsDebugLevelSource.ID.getPath(), () -> BetweenlandsDebugLevelSource.CODEC);
    }

    public BetweenlandsForge(FMLJavaModLoadingContext context) {
        BLOCKS.register(context.getModEventBus());
        ITEMS.register(context.getModEventBus());
        CHUNK_GENERATORS.register(context.getModEventBus());
    }
}

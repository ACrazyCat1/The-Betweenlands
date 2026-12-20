package thebetweenlands.forge;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import thebetweenlands.common.registries.BlockRegistry;

@Mod(BlockRegistry.MOD_ID)
public final class BetweenlandsForge {
    private static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, BlockRegistry.MOD_ID);
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, BlockRegistry.MOD_ID);

    private static final RegistryObject<Block> BETWEENSTONE = BLOCKS.register(BlockRegistry.BETWEENSTONE.getPath(),
            BlockRegistry::createBetweenstone);

    static {
        ITEMS.register(BlockRegistry.BETWEENSTONE.getPath(), () -> new BlockItem(BETWEENSTONE.get(), new Item.Properties()));
    }

    public BetweenlandsForge(FMLJavaModLoadingContext context) {
        BLOCKS.register(context.getModEventBus());
        ITEMS.register(context.getModEventBus());
    }
}

package thebetweenlands.common.registries;

import com.mojang.serialization.MapCodec;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.chunk.ChunkGenerator;
import thebetweenlands.common.fluid.BetweenlandsLiquid;

public final class Registries {
    public static final Registries INSTANCE = new Registries();

    public enum Side {
        CLIENT,
        SERVER
    }

    private Registries() {
    }

    public void preInit(Side side, Consumer<BetweenlandsLiquid> liquids,
                        BlockRegistry.Registrar blocks, BiConsumer<String, Supplier<Item>> items,
                        WorldgenRegistry.Registrar<MapCodec<? extends ChunkGenerator>> chunkGenerators) {
        FluidRegistry.preInit(liquids);
        BlockRegistry.preInit(blocks);
        ItemRegistry.preInit(items);
        WorldgenRegistry.preInit(chunkGenerators);

        if (side == Side.CLIENT) {
            // Client registries will be added here as they are ported.
        }
    }

    public void init(WorldgenRegistry.RegistryRegistrar registrar) {
        WorldgenRegistry.init(registrar);
    }
}

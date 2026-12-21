package thebetweenlands.common.registries;

import com.mojang.serialization.MapCodec;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.chunk.ChunkGenerator;
import thebetweenlands.common.fluid.BetweenlandsLiquid;
import thebetweenlands.common.world.gen.BetweenlandsDebugLevelSource;

public final class Registries {
    private Registries() {
    }

    public static void registerContent(Consumer<BetweenlandsLiquid> liquids,
                                       BlockRegistry.Registrar blocks,
                                       BiConsumer<String, Supplier<Item>> items,
                                       WorldgenRegistry.Registrar<MapCodec<? extends ChunkGenerator>> chunkGenerators) {
        for (BetweenlandsLiquid liquid : BetweenlandsLiquid.values()) {
            liquids.accept(liquid);
        }
        BlockRegistry.register(blocks);
        PlantItems.register(items);
        chunkGenerators.register(BetweenlandsDebugLevelSource.ID.getPath(), () -> BetweenlandsDebugLevelSource.CODEC);
    }

    public static void registerWorldgen(RegistryRegistrar registrar) {
        registrar.register(BuiltInRegistries.DENSITY_FUNCTION_TYPE, WorldgenRegistry::registerDensityFunctions);
        registrar.register(BuiltInRegistries.CARVER, WorldgenRegistry::registerCarvers);
        registrar.register(BuiltInRegistries.FEATURE, WorldgenRegistry::registerFeatures);
        registrar.register(BuiltInRegistries.STRUCTURE_TYPE, WorldgenRegistry::registerStructures);
        registrar.register(BuiltInRegistries.STRUCTURE_PIECE, WorldgenRegistry::registerStructurePieces);
        registrar.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, WorldgenRegistry::registerBlockEntities);
    }

    public interface RegistryRegistrar {
        <T> void register(Registry<T> registry, Consumer<WorldgenRegistry.Registrar<T>> entries);
    }
}

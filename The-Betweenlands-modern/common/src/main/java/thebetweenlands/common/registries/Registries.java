package thebetweenlands.common.registries;

import thebetweenlands.common.herblore.elixir.ElixirEffectRegistry;

import com.mojang.serialization.MapCodec;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.material.FlowingFluid;
import thebetweenlands.common.fluid.BetweenlandsLiquid;

public final class Registries {
    public static final Registries INSTANCE = new Registries();

    public enum Side {
        CLIENT,
        SERVER
    }

    private Registries() {
    }

    public void preInit(Side side, Function<BetweenlandsLiquid, FluidRegistry.Factories> liquidFactories,
                        FluidRegistry.FluidRegistrar fluids, FluidRegistry.Registrar<Block> blocks,
                        BiConsumer<String, Supplier<Item>> items,
                        BiFunction<Supplier<FlowingFluid>, Item.Properties, BucketItem> buckets,
                        WorldgenRegistry.Registrar<MapCodec<? extends ChunkGenerator>> chunkGenerators) {
        FluidRegistry.preInit(liquidFactories, fluids, blocks, items, buckets);
        BlockRegistry.preInit((name, factory, itemName) -> {
            Supplier<Block> block = blocks.register(name, factory);
            items.accept(itemName, () -> new BlockItem(block.get(), new Item.Properties()));
            return block;
        });
        ItemRegistry.register(items);
        WorldgenRegistry.preInit(chunkGenerators);

        if (side == Side.CLIENT) {
            // Client registries will be added here as they are ported.
        }
    }

    public void init(WorldgenRegistry.RegistryRegistrar registrar) {
        LootTableRegistry.register(registrar);
        registrar.register(BuiltInRegistries.MENU, MenuRegistry::register);
        registrar.register(BuiltInRegistries.MENU, thebetweenlands.common.inventory.container.StationMenu::register);
        registrar.register(BuiltInRegistries.RECIPE_SERIALIZER, RecipeRegistry::register);
        registrar.register(BuiltInRegistries.CREATIVE_MODE_TAB, CreativeTabRegistry::register);
        registrar.register(BuiltInRegistries.MOB_EFFECT, ElixirEffectRegistry::register);
        registrar.register(BuiltInRegistries.SOUND_EVENT, SoundRegistry::registerSounds);
        registrar.register(BuiltInRegistries.ENTITY_TYPE, EntityRegistry::register);
        WorldgenRegistry.init(registrar);
    }
}

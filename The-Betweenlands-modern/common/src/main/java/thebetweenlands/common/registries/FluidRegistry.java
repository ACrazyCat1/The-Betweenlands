package thebetweenlands.common.registries;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import thebetweenlands.common.block.terrain.BetweenlandsLiquidBlock;
import thebetweenlands.common.fluid.BetweenlandsFluid;
import thebetweenlands.common.fluid.BetweenlandsLiquid;

public final class FluidRegistry {
    private FluidRegistry() {
    }

    @FunctionalInterface
    public interface Registrar<T> {
        Supplier<T> register(String name, Supplier<T> factory);
    }

    @FunctionalInterface
    public interface FluidRegistrar {
        <T extends Fluid> Supplier<T> register(String name, Supplier<T> factory);
    }

    public record Factories(Supplier<FlowingFluid> source, Supplier<FlowingFluid> flowing) {
    }

    public static Factories vanillaFactories(BetweenlandsLiquid liquid) {
        return new Factories(() -> new BetweenlandsFluid.Source(liquid), () -> new BetweenlandsFluid.Flowing(liquid));
    }

    public static <T> Function<BetweenlandsLiquid, Factories> withFluidTypes(
            Registrar<T> types, Function<BetweenlandsLiquid, T> typeFactory,
            BiFunction<BetweenlandsLiquid, Supplier<T>, Factories> factories) {
        return liquid -> factories.apply(liquid, types.register(liquid.path(), () -> typeFactory.apply(liquid)));
    }

    static void preInit(Function<BetweenlandsLiquid, Factories> factories, FluidRegistrar fluids,
                        Registrar<Block> blocks, BiConsumer<String, Supplier<Item>> items,
                        BiFunction<Supplier<FlowingFluid>, Item.Properties, BucketItem> buckets) {
        for (BetweenlandsLiquid liquid : BetweenlandsLiquid.values()) {
            Factories liquidFactories = factories.apply(liquid);
            Supplier<FlowingFluid> source = fluids.register(liquid.path(), liquidFactories.source());
            fluids.register(liquid.flowingPath(), liquidFactories.flowing());
            blocks.register(liquid.path(), () -> new BetweenlandsLiquidBlock(liquid, source));
            items.accept(liquid.bucketPath(),
                    () -> buckets.apply(source, new Item.Properties().stacksTo(1).craftRemainder(Items.BUCKET)));
        }
    }
}

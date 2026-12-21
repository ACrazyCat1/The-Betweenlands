package thebetweenlands.forge;

import com.mojang.serialization.MapCodec;
import java.util.function.Consumer;
import net.minecraft.core.Registry;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.sounds.SoundEvents;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.common.SoundActions;

import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import thebetweenlands.common.block.terrain.BetweenlandsLiquidBlock;
import thebetweenlands.common.fluid.BetweenlandsLiquid;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.Registries;
import thebetweenlands.common.registries.WorldgenRegistry;

@Mod(BlockRegistry.MOD_ID)
public final class BetweenlandsForge {
    private static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, BlockRegistry.MOD_ID);
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, BlockRegistry.MOD_ID);
    private static final DeferredRegister<MapCodec<? extends ChunkGenerator>> CHUNK_GENERATORS =
            DeferredRegister.create(net.minecraft.core.registries.Registries.CHUNK_GENERATOR, BlockRegistry.MOD_ID);

    private static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(ForgeRegistries.Keys.FLUID_TYPES, BlockRegistry.MOD_ID);
    private static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(net.minecraft.core.registries.Registries.FLUID, BlockRegistry.MOD_ID);

    public BetweenlandsForge(FMLJavaModLoadingContext context) {
        Registries.Side side = FMLEnvironment.dist == Dist.CLIENT ? Registries.Side.CLIENT : Registries.Side.SERVER;
        Registries.INSTANCE.preInit(side, BetweenlandsForge::registerLiquid, (name, factory, itemName) -> {
            RegistryObject<Block> block = BLOCKS.register(name, factory);
            ITEMS.register(itemName, () -> new BlockItem(block.get(), new Item.Properties()));
            return block;
        }, ITEMS::register, CHUNK_GENERATORS::register);

        IEventBus bus = context.getModEventBus();
        FLUID_TYPES.register(bus);
        FLUIDS.register(bus);
        BLOCKS.register(bus);
        ITEMS.register(bus);
        CHUNK_GENERATORS.register(bus);
        Registries.INSTANCE.init(new WorldgenRegistry.RegistryRegistrar() {
            @Override
            public <T> void register(Registry<T> registry, Consumer<WorldgenRegistry.Registrar<T>> entries) {
                DeferredRegister<T> register = DeferredRegister.create(registry.key(), BlockRegistry.MOD_ID);
                entries.accept((name, factory) -> register.register(name, factory));
                register.register(bus);
            }
        });
    }

    private static void registerLiquid(BetweenlandsLiquid liquid) {
        var type = FLUID_TYPES.register(liquid.path(),
                () -> new BetweenlandsFluidType(liquid, FluidType.Properties.create()
                        .descriptionId("block.thebetweenlands." + liquid.path())
                        .density(liquid.density()).viscosity(liquid.viscosity()).temperature(liquid.temperature())
                        .canPushEntity(liquid.isWater()).canSwim(liquid.isWater()).canDrown(liquid.isWater())
                        .fallDistanceModifier(liquid.isWater() ? 0 : 1).canExtinguish(liquid.isWater())
                        .canHydrate(liquid.isWater()).supportsBoating(liquid.isWater())
                        .canConvertToSource(liquid == BetweenlandsLiquid.SWAMP_WATER)
                        .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
                        .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)));
        var source = FLUIDS.register(liquid.path(), () -> new BetweenlandsFluidType.Source(liquid, type));
        FLUIDS.register(liquid.flowingPath(), () -> new BetweenlandsFluidType.Flowing(liquid, type));
        BLOCKS.register(liquid.path(), () -> new BetweenlandsLiquidBlock(liquid, source));
        ITEMS.register(liquid.bucketPath(),
                () -> new BucketItem(source, new Item.Properties().stacksTo(1).craftRemainder(Items.BUCKET)));
    }
}

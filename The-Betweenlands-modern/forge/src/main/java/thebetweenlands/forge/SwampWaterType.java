package thebetweenlands.forge;
import java.util.function.Consumer;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import thebetweenlands.common.registries.BlockRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.material.FluidState;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraftforge.fluids.FluidType;
import thebetweenlands.client.SwampWaterColors;
import thebetweenlands.common.fluid.SwampWaterFluid;

final class SwampWaterType extends FluidType {
    SwampWaterType(Properties properties) {
        super(properties);
    }

    @Override
    public void initializeClient(Consumer<IClientFluidTypeExtensions> consumer) {
        consumer.accept(new IClientFluidTypeExtensions() {
            @Override
            public ResourceLocation getStillTexture() {
                return SwampWaterColors.STILL;
            }

            @Override
            public ResourceLocation getFlowingTexture() {
                return SwampWaterColors.FLOW;
            }

            @Override
            public int getTintColor(FluidState state, BlockAndTintGetter world, BlockPos pos) {
                return 0xFF000000 | SwampWaterColors.tint(world, pos);
            }
        });
    }

    @Mod.EventBusSubscriber(modid = BlockRegistry.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static final class Client {
        @SubscribeEvent
        public static void setup(FMLClientSetupEvent event) {
            event.enqueueWork(() -> {
                ItemBlockRenderTypes.setRenderLayer(BuiltInRegistries.FLUID.get(
                        BlockRegistry.id("swamp_water")), RenderType.translucent());
                ItemBlockRenderTypes.setRenderLayer(BuiltInRegistries.FLUID.get(
                        BlockRegistry.id("flowing_swamp_water")), RenderType.translucent());
            });
        }
    }

    static final class Source extends SwampWaterFluid.Source {
        @Override
        public FluidType getFluidType() {
            return BetweenlandsForge.swampWaterType();
        }
    }

    static final class Flowing extends SwampWaterFluid.Flowing {
        @Override
        public FluidType getFluidType() {
            return BetweenlandsForge.swampWaterType();
        }
    }
}

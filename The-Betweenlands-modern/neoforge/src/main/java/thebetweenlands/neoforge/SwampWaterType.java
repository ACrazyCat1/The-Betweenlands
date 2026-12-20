package thebetweenlands.neoforge;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import thebetweenlands.common.registries.BlockRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.material.FluidState;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.fluids.FluidType;
import thebetweenlands.client.SwampWaterColors;
import thebetweenlands.common.fluid.SwampWaterFluid;

final class SwampWaterType extends FluidType {
    SwampWaterType(Properties properties) {
        super(properties);
    }

    @EventBusSubscriber(modid = BlockRegistry.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static final class Client {
        @SubscribeEvent
        public static void registerExtensions(RegisterClientExtensionsEvent event) {
            event.registerFluidType(new IClientFluidTypeExtensions() {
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
            }, BetweenlandsNeoForge.swampWaterType());
        }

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
            return BetweenlandsNeoForge.swampWaterType();
        }
    }

    static final class Flowing extends SwampWaterFluid.Flowing {
        @Override
        public FluidType getFluidType() {
            return BetweenlandsNeoForge.swampWaterType();
        }
    }
}

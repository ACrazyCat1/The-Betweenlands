package thebetweenlands.neoforge;

import java.util.function.Supplier;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.material.FluidState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.fluids.FluidType;
import thebetweenlands.client.SwampWaterColors;
import thebetweenlands.common.fluid.BetweenlandsFluid;
import thebetweenlands.common.fluid.BetweenlandsLiquid;
import thebetweenlands.common.registries.BlockRegistry;

final class BetweenlandsFluidType extends FluidType {
    private final BetweenlandsLiquid liquid;

    BetweenlandsFluidType(BetweenlandsLiquid liquid, Properties properties) {
        super(properties);
        this.liquid = liquid;
    }

    private IClientFluidTypeExtensions clientExtensions() {
        return new IClientFluidTypeExtensions() {
            @Override
            public ResourceLocation getStillTexture() {
                return liquid.stillTexture();
            }

            @Override
            public ResourceLocation getFlowingTexture() {
                return liquid.flowingTexture();
            }

            @Override
            public int getTintColor(FluidState state, BlockAndTintGetter world, BlockPos pos) {
                return liquid == BetweenlandsLiquid.SWAMP_WATER ? 0xFF000000 | SwampWaterColors.tint(world, pos) : -1;
            }
        };
    }

    @EventBusSubscriber(modid = BlockRegistry.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static final class Client {
        @SubscribeEvent
        public static void registerExtensions(RegisterClientExtensionsEvent event) {
            for (var liquid : BetweenlandsLiquid.values()) {
                var type = (BetweenlandsFluidType) ((Source) liquid.source()).getFluidType();
                event.registerFluidType(type.clientExtensions(), type);
            }
        }

        @SubscribeEvent
        public static void setup(FMLClientSetupEvent event) {
            event.enqueueWork(() -> {
                for (var liquid : BetweenlandsLiquid.values()) {
                    ItemBlockRenderTypes.setRenderLayer(liquid.source(), RenderType.translucent());
                    ItemBlockRenderTypes.setRenderLayer(liquid.flowing(), RenderType.translucent());
                }
            });
        }
    }

    static final class Source extends BetweenlandsFluid.Source {
        private final Supplier<? extends FluidType> type;

        Source(BetweenlandsLiquid liquid, Supplier<? extends FluidType> type) {
            super(liquid);
            this.type = type;
        }

        @Override
        public FluidType getFluidType() {
            return type.get();
        }
    }

    static final class Flowing extends BetweenlandsFluid.Flowing {
        private final Supplier<? extends FluidType> type;

        Flowing(BetweenlandsLiquid liquid, Supplier<? extends FluidType> type) {
            super(liquid);
            this.type = type;
        }

        @Override
        public FluidType getFluidType() {
            return type.get();
        }
    }
}

package thebetweenlands.common.fluid;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.WaterFluid;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.WorldgenRegistry;

public abstract class SwampWaterFluid extends WaterFluid {
    @Override
    public Fluid getFlowing() {
        return BuiltInRegistries.FLUID.get(BlockRegistry.id("flowing_swamp_water"));
    }

    @Override
    public Fluid getSource() {
        return BuiltInRegistries.FLUID.get(BlockRegistry.id("swamp_water"));
    }

    @Override
    public Item getBucket() {
        return BuiltInRegistries.ITEM.get(BlockRegistry.id("swamp_water_bucket"));
    }

    @Override
    public boolean isSame(Fluid fluid) {
        return fluid instanceof SwampWaterFluid;
    }

    @Override
    public BlockState createLegacyBlock(FluidState state) {
        return WorldgenRegistry.block("swamp_water").defaultBlockState().setValue(LiquidBlock.LEVEL, getLegacyLevel(state));
    }

    public static class Source extends SwampWaterFluid {
        @Override
        public int getAmount(FluidState state) {
            return 8;
        }

        @Override
        public boolean isSource(FluidState state) {
            return true;
        }
    }

    public static class Flowing extends SwampWaterFluid {
        @Override
        protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
            super.createFluidStateDefinition(builder);
            builder.add(LEVEL);
        }

        @Override
        public int getAmount(FluidState state) {
            return state.getValue(LEVEL);
        }

        @Override
        public boolean isSource(FluidState state) {
            return false;
        }
    }
}

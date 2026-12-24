package thebetweenlands.common.fluid;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.WaterFluid;
import thebetweenlands.common.block.terrain.BetweenlandsLiquidBlock;
import thebetweenlands.common.registries.BlockRegistry;

public abstract class BetweenlandsFluid extends WaterFluid {
    private final BetweenlandsLiquid liquid;

    protected BetweenlandsFluid(BetweenlandsLiquid liquid) {
        this.liquid = liquid;
    }

    @Override
    public Fluid getFlowing() {
        return liquid.flowing();
    }

    @Override
    public Fluid getSource() {
        return liquid.source();
    }

    @Override
    public Item getBucket() {
        return BuiltInRegistries.ITEM.get(BlockRegistry.id(liquid.bucketPath()));
    }

    @Override
    public boolean isSame(Fluid fluid) {
        return fluid instanceof BetweenlandsFluid other && liquid == other.liquid;
    }

    @Override
    protected boolean canConvertToSource(Level level) {
        return liquid == BetweenlandsLiquid.SWAMP_WATER && super.canConvertToSource(level);
    }

    @Override
    public int getTickDelay(LevelReader level) {
        return liquid.viscosity() / 200;
    }

    @Override
    public boolean canBeReplacedWith(FluidState state, BlockGetter level, BlockPos pos, Fluid fluid, Direction direction) {
        return liquid == BetweenlandsLiquid.SWAMP_WATER
                && super.canBeReplacedWith(state, level, pos, fluid, direction);
    }

    @Override
    protected boolean canSpreadTo(BlockGetter level, BlockPos from, BlockState fromState, Direction direction,
                                  BlockPos to, BlockState toState, FluidState target, Fluid incoming) {
        return (liquid == BetweenlandsLiquid.SWAMP_WATER || target.isEmpty())
                && super.canSpreadTo(level, from, fromState, direction, to, toState, target, incoming);
    }

    @Override
    public void tick(Level level, BlockPos pos, FluidState state) {
        if (liquid != BetweenlandsLiquid.TAR || !BetweenlandsLiquidBlock.solidifyTar(level, pos)) {
            super.tick(level, pos, state);
        }
    }

    @Override
    public void animateTick(Level level, BlockPos pos, FluidState state, RandomSource random) {
        if (liquid == BetweenlandsLiquid.SWAMP_WATER) super.animateTick(level, pos, state, random);
    }

    @Override
    public BlockState createLegacyBlock(FluidState state) {
        return liquid.sourceBlock().setValue(LiquidBlock.LEVEL, getLegacyLevel(state));
    }

    public static class Source extends BetweenlandsFluid {
        public Source(BetweenlandsLiquid liquid) {
            super(liquid);
        }

        @Override
        public int getAmount(FluidState state) {
            return 8;
        }

        @Override
        public boolean isSource(FluidState state) {
            return true;
        }
    }

    public static class Flowing extends BetweenlandsFluid {
        public Flowing(BetweenlandsLiquid liquid) {
            super(liquid);
            registerDefaultState(defaultFluidState().setValue(LEVEL, 7));
        }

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

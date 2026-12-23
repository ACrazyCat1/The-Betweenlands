package thebetweenlands.common.block;

import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;

import static net.minecraft.world.level.block.state.properties.BlockStateProperties.WATERLOGGED;

public interface BetweenlandsWaterlogging extends SimpleWaterloggedBlock {
    default BlockState fill(BlockState state, BlockPlaceContext context) {
        FluidState fluid = context.getLevel().getFluidState(context.getClickedPos());
        if (!fluid.isEmpty() && (!fluid.isSource() || !WaterloggableBlock.supportsWater(fluid))) return null;
        return WaterloggableBlock.withWater(state, fluid);
    }

    default void scheduleWater(BlockState state, LevelAccessor level, BlockPos pos) {
        FluidState fluid = state.getFluidState();
        if (!fluid.isEmpty()) level.scheduleTick(pos, fluid.getType(), fluid.getType().getTickDelay(level));
    }

    @Override
    default boolean canPlaceLiquid(Player player, BlockGetter level, BlockPos pos, BlockState state, Fluid fluid) {
        var fluidState = fluid.defaultFluidState();
        return !state.getValue(WATERLOGGED) && fluidState.isSource() && WaterloggableBlock.supportsWater(fluidState);
    }

    @Override
    default boolean placeLiquid(LevelAccessor level, BlockPos pos, BlockState state, FluidState fluid) {
        if (!fluid.isSource() || !canPlaceLiquid(null, level, pos, state, fluid.getType())) {
            return false;
        }
        if (!level.isClientSide()) {
            level.setBlock(pos, WaterloggableBlock.withWater(state, fluid), Block.UPDATE_ALL);
            level.scheduleTick(pos, fluid.getType(), fluid.getType().getTickDelay(level));
        }
        return true;
    }

    @Override
    default ItemStack pickupBlock(Player player, LevelAccessor level, BlockPos pos, BlockState state) {
        if (!state.getValue(WATERLOGGED)) {
            return ItemStack.EMPTY;
        }
        var dry = WaterloggableBlock.withWater(state, Fluids.EMPTY.defaultFluidState());
        level.setBlock(pos, dry, Block.UPDATE_ALL);
        if (!dry.canSurvive(level, pos)) {
            level.destroyBlock(pos, true);
        }
        return new ItemStack(state.getFluidState().getType().getBucket());
    }

    @Override
    default Optional<SoundEvent> getPickupSound() {
        return Fluids.WATER.getPickupSound();
    }
}

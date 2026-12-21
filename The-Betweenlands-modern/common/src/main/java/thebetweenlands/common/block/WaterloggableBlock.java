package thebetweenlands.common.block;

import java.util.Optional;
import java.util.function.Supplier;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import thebetweenlands.common.fluid.BetweenlandsLiquid;

public class WaterloggableBlock extends Block implements SimpleWaterloggedBlock {
    protected static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    private static final EnumProperty<WaterType> WATER_TYPE = EnumProperty.create("water_type", WaterType.class);

    // Existing submerged block IDs have no stored waterlogging properties in older saves.
    public WaterloggableBlock(Properties properties, boolean submergedByDefault) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(WATERLOGGED, submergedByDefault)
                .setValue(WATER_TYPE, submergedByDefault ? WaterType.SWAMP : WaterType.FRESH));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(WATERLOGGED, WATER_TYPE);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        var replaced = context.getLevel().getBlockState(context.getClickedPos());
        var fluid = replaced.getFluidState();
        if (!fluid.isEmpty() && (!(replaced.getBlock() instanceof LiquidBlock) || !fluid.isSource()
                || !supportsWater(fluid))) {
            return null;
        }
        return withWater(defaultBlockState(), fluid);
    }

    public static boolean supportsWater(FluidState fluid) {
        return !fluid.isEmpty() && WaterType.fromFluid(fluid.getType()) != null;
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighbor,
                                     LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (!state.canSurvive(level, pos)) {
            level.scheduleTick(pos, this, 1);
        }
        var fluid = state.getFluidState();
        if (!fluid.isEmpty()) {
            level.scheduleTick(pos, fluid.getType(), fluid.getType().getTickDelay(level));
        }
        return super.updateShape(state, direction, neighbor, level, pos, neighborPos);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!state.canSurvive(level, pos)) {
            level.destroyBlock(pos, true);
        }
    }

    public static BlockState withWater(BlockState state, FluidState fluid) {
        if (!state.hasProperty(WATER_TYPE)) {
            return state;
        }
        var water = WaterType.fromFluid(fluid.getType());
        return state.setValue(WATERLOGGED, water != null).setValue(WATER_TYPE, water == null ? WaterType.FRESH : water);
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? state.getValue(WATER_TYPE).source.get().defaultFluidState()
                : super.getFluidState(state);
    }

    @Override
    public boolean canPlaceLiquid(Player player, BlockGetter level, BlockPos pos, BlockState state, Fluid fluid) {
        return !state.getValue(WATERLOGGED) && fluid.defaultFluidState().isSource() && WaterType.fromFluid(fluid) != null;
    }

    @Override
    public boolean placeLiquid(LevelAccessor level, BlockPos pos, BlockState state, FluidState fluid) {
        if (!fluid.isSource() || !canPlaceLiquid(null, level, pos, state, fluid.getType())) {
            return false;
        }
        if (!level.isClientSide()) {
            level.setBlock(pos, withWater(state, fluid), UPDATE_ALL);
            level.scheduleTick(pos, fluid.getType(), fluid.getType().getTickDelay(level));
        }
        return true;
    }

    @Override
    public ItemStack pickupBlock(Player player, LevelAccessor level, BlockPos pos, BlockState state) {
        if (!state.getValue(WATERLOGGED)) {
            return ItemStack.EMPTY;
        }
        var dry = state.setValue(WATERLOGGED, false).setValue(WATER_TYPE, WaterType.FRESH);
        level.setBlock(pos, dry, UPDATE_ALL);
        if (!dry.canSurvive(level, pos)) {
            level.destroyBlock(pos, true);
        }
        return new ItemStack(state.getFluidState().getType().getBucket());
    }

    @Override
    public Optional<SoundEvent> getPickupSound() {
        return Fluids.WATER.getPickupSound();
    }

    private enum WaterType implements StringRepresentable {
        FRESH("fresh", () -> Fluids.WATER),
        SWAMP("swamp", BetweenlandsLiquid.SWAMP_WATER::source),
        STAGNANT("stagnant", BetweenlandsLiquid.STAGNANT_WATER::source);

        private final String name;
        private final Supplier<Fluid> source;

        WaterType(String name, Supplier<Fluid> source) {
            this.name = name;
            this.source = source;
        }

        static WaterType fromFluid(Fluid fluid) {
            for (var water : values()) {
                if (water.source.get().isSame(fluid)) {
                    return water;
                }
            }
            return null;
        }

        @Override
        public String getSerializedName() {
            return name;
        }
    }
}

package thebetweenlands.common.block.plant;

import java.util.Optional;
import java.util.function.Supplier;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import thebetweenlands.common.block.terrain.BlockCragrock;
import thebetweenlands.common.fluid.BetweenlandsLiquid;
import thebetweenlands.common.registries.WorldgenRegistry;

public final class SwampReedBlock extends Block implements SimpleWaterloggedBlock {
    private static final MapCodec<SwampReedBlock> CODEC = simpleCodec(SwampReedBlock::new);
    private static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    private static final IntegerProperty AGE = BlockStateProperties.AGE_15;
    private static final EnumProperty<WaterType> WATER_TYPE = EnumProperty.create("water_type", WaterType.class);
    public static final BooleanProperty TOP = BooleanProperty.create("is_top");
    private static final VoxelShape SHAPE = box(1.6, 0, 1.6, 14.4, 16, 14.4);
    private static final int MAX_DRY_HEIGHT = 4;
    private static final int MATURE_AGE = 15;

    public SwampReedBlock(Properties properties) {
        this(properties, false);
    }

    public SwampReedBlock(Properties properties, boolean legacyUnderwater) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(AGE, 0).setValue(TOP, true)
                .setValue(WATERLOGGED, legacyUnderwater)
                .setValue(WATER_TYPE, legacyUnderwater ? WaterType.SWAMP : WaterType.FRESH));
    }

    @Override
    protected MapCodec<SwampReedBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AGE, TOP, WATERLOGGED, WATER_TYPE);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    public static BlockState placementState(BlockState replaced, BlockState above) {
        return withWater(WorldgenRegistry.block("swamp_reed").defaultBlockState(), replaced.getFluidState())
                .setValue(TOP, !(above.getBlock() instanceof SwampReedBlock));
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        var level = context.getLevel();
        var pos = context.getClickedPos();
        var replaced = level.getBlockState(pos);
        var fluid = replaced.getFluidState();
        if (!fluid.isEmpty() && (!(replaced.getBlock() instanceof LiquidBlock) || !fluid.isSource()
                || WaterType.fromFluid(fluid.getType()) == null)) {
            return null;
        }
        return placementState(replaced, level.getBlockState(pos.above()));
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        return new ItemStack(WorldgenRegistry.block("swamp_reed"));
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        var below = pos.below();
        var soil = level.getBlockState(below);
        if (soil.getBlock() instanceof SwampReedBlock) {
            return true;
        }
        boolean plantSoil = soil.is(BetweenlandsPlantBlock.PLANT_SOIL)
                || soil.getBlock() instanceof BlockCragrock && soil.getValue(BlockCragrock.VARIANT) != 0;
        if (state.getValue(WATERLOGGED)) {
            return plantSoil;
        }
        if (!plantSoil && !soil.is(BlockTags.SAND) && !soil.is(WorldgenRegistry.block("silt"))) {
            return false;
        }
        for (var direction : Direction.Plane.HORIZONTAL) {
            var neighbor = level.getBlockState(below.relative(direction));
            if (neighbor.getFluidState().is(FluidTags.WATER) || neighbor.is(Blocks.ICE) || neighbor.is(Blocks.PACKED_ICE)) {
                return true;
            }
        }
        return false;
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
        return direction == Direction.UP ? state.setValue(TOP, !(neighbor.getBlock() instanceof SwampReedBlock)) : state;
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!state.canSurvive(level, pos)) {
            level.destroyBlock(pos, true);
        }
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (!level.isClientSide && player.isCreative()) {
            int height = 1;
            while (level.getBlockState(pos.above(height)).getBlock() instanceof SwampReedBlock) {
                height++;
            }
            for (int offset = height - 1; offset > 0; offset--) {
                var upper = pos.above(offset);
                level.setBlockAndUpdate(upper, level.getFluidState(upper).createLegacyBlock());
            }
        }
        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!state.canSurvive(level, pos)) {
            level.destroyBlock(pos, true);
            return;
        }

        var above = pos.above();
        var target = level.getBlockState(above);
        var canonical = WorldgenRegistry.block("swamp_reed");
        var updated = canonical.defaultBlockState().setValue(AGE, state.getValue(AGE))
                .setValue(WATERLOGGED, state.getValue(WATERLOGGED)).setValue(WATER_TYPE, state.getValue(WATER_TYPE))
                .setValue(TOP, !(target.getBlock() instanceof SwampReedBlock));
        if (random.nextFloat() <= 0.5F) {
            int age = state.getValue(AGE);
            if (age == MATURE_AGE && canGrowInto(state, target, level, pos)) {
                level.setBlockAndUpdate(above, placementState(target, level.getBlockState(above.above())));
                updated = updated.setValue(TOP, !(level.getBlockState(above).getBlock() instanceof SwampReedBlock));
            }
            updated = updated.setValue(AGE, age == MATURE_AGE ? 0 : age + 1);
        }
        if (updated != level.getBlockState(pos)) {
            level.setBlock(pos, updated, UPDATE_CLIENTS);
        }
    }

    private boolean canGrowInto(BlockState state, BlockState target, LevelReader level, BlockPos pos) {
        if (state.getValue(WATERLOGGED)) {
            return target.isAir() || target.getBlock() instanceof LiquidBlock
                    && WaterType.fromFluid(target.getFluidState().getType()) != null;
        }
        if (!target.isAir()) {
            return false;
        }
        for (int depth = 1; depth < MAX_DRY_HEIGHT; depth++) {
            if (!(level.getBlockState(pos.below(depth)).getBlock() instanceof SwampReedBlock)) {
                return true;
            }
        }
        return false;
    }

    private static BlockState withWater(BlockState state, FluidState fluid) {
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

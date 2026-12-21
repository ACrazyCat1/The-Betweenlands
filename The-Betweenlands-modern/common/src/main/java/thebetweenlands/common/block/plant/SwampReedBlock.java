package thebetweenlands.common.block.plant;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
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
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import thebetweenlands.common.block.WaterloggableBlock;
import thebetweenlands.common.block.terrain.BlockCragrock;
import thebetweenlands.common.registries.WorldgenRegistry;

public final class SwampReedBlock extends WaterloggableBlock {
    private static final MapCodec<SwampReedBlock> CODEC = simpleCodec(SwampReedBlock::new);
    private static final IntegerProperty AGE = BlockStateProperties.AGE_15;
    public static final BooleanProperty TOP = BooleanProperty.create("is_top");
    private static final VoxelShape SHAPE = box(1.6, 0, 1.6, 14.4, 16, 14.4);
    private static final int MAX_DRY_HEIGHT = 4;
    private static final int MATURE_AGE = 15;

    public SwampReedBlock(Properties properties) {
        this(properties, false);
    }

    public SwampReedBlock(Properties properties, boolean legacyUnderwater) {
        super(properties, legacyUnderwater);
        registerDefaultState(defaultBlockState().setValue(AGE, 0).setValue(TOP, true));
    }

    @Override
    protected MapCodec<SwampReedBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(AGE, TOP);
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
        return super.getStateForPlacement(context) == null ? null
                : placementState(level.getBlockState(pos), level.getBlockState(pos.above()));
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
        state = super.updateShape(state, direction, neighbor, level, pos, neighborPos);
        return direction == Direction.UP ? state.setValue(TOP, !(neighbor.getBlock() instanceof SwampReedBlock)) : state;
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
        var updated = withWater(canonical.defaultBlockState(), state.getFluidState()).setValue(AGE, state.getValue(AGE))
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
                    && supportsWater(target.getFluidState());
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

}

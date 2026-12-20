package thebetweenlands.common.block.plant;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import thebetweenlands.common.registries.BlockRegistry;

public final class HangingPlantBlock extends Block {
    private static final TagKey<Block> CAVE_MOSS_SUPPORT = TagKey.create(Registries.BLOCK, BlockRegistry.id("cave_moss_support"));
    private static final TagKey<Block> DUNGEON_FOG = TagKey.create(Registries.BLOCK, BlockRegistry.id("dungeon_fog"));
    private static final BooleanProperty CAN_GROW = BooleanProperty.create("can_grow");
    private static final BooleanProperty TOP = BooleanProperty.create("is_top");
    private static final BooleanProperty BOTTOM = BooleanProperty.create("is_bottom");
    private static final VoxelShape SHAPE = box(4, 0, 4, 12, 16, 12);
    private final boolean caveMoss;

    public HangingPlantBlock(Properties properties, boolean caveMoss) {
        super(properties);
        this.caveMoss = caveMoss;
        registerDefaultState(defaultBlockState().setValue(CAN_GROW, true).setValue(TOP, true).setValue(BOTTOM, true));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(CAN_GROW, TOP, BOTTOM);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos above = pos.above();
        BlockState support = level.getBlockState(above);
        return support.is(this) || (caveMoss ? support.is(CAVE_MOSS_SUPPORT) : support.isFaceSturdy(level, above, Direction.DOWN));
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return withConnections(defaultBlockState(), context.getLevel(), context.getClickedPos());
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighbor,
                                     LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (!direction.getAxis().isVertical()) {
            return state;
        }
        return state.canSurvive(level, pos) ? withConnections(state, level, pos) : Blocks.AIR.defaultBlockState();
    }

    private BlockState withConnections(BlockState state, BlockGetter level, BlockPos pos) {
        return state.setValue(TOP, !level.getBlockState(pos.above()).is(this))
                .setValue(BOTTOM, !level.getBlockState(pos.below()).is(this));
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        BlockPos below = pos.below();
        if (random.nextInt(16) == 0 && level.isEmptyBlock(below) && state.getValue(CAN_GROW)
                && (caveMoss || hasDungeonFog(level, pos))) {
            level.setBlockAndUpdate(below, withConnections(defaultBlockState(), level, below));
        }
    }

    private boolean hasDungeonFog(ServerLevel level, BlockPos pos) {
        for (BlockPos nearby : BlockPos.betweenClosed(pos.offset(-6, -4, -6), pos.offset(6, 0, 6))) {
            if (level.hasChunkAt(nearby) && level.getBlockState(nearby).is(DUNGEON_FOG)) {
                return true;
            }
        }
        return false;
    }
}

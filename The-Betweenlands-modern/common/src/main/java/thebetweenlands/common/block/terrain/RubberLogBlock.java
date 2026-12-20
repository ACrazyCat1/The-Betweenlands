package thebetweenlands.common.block.terrain;

import java.util.EnumMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import thebetweenlands.common.registries.BlockRegistry;

public final class RubberLogBlock extends Block {
    public static final BooleanProperty NATURAL = BooleanProperty.create("natural");
    private static final ResourceLocation RUBBER_LEAVES = BlockRegistry.id("leaves_rubber_tree");
    private static final Map<Direction, BooleanProperty> CONNECTIONS = PipeBlock.PROPERTY_BY_DIRECTION;
    private static final VoxelShape CORE = box(4, 4, 4, 12, 12, 12);
    private static final Map<Direction, VoxelShape> ARMS = new EnumMap<>(Direction.class);

    static {
        ARMS.put(Direction.NORTH, box(4, 4, 0, 12, 12, 4));
        ARMS.put(Direction.SOUTH, box(4, 4, 12, 12, 12, 16));
        ARMS.put(Direction.EAST, box(12, 4, 4, 16, 12, 12));
        ARMS.put(Direction.WEST, box(0, 4, 4, 4, 12, 12));
        ARMS.put(Direction.UP, box(4, 12, 4, 12, 16, 12));
        ARMS.put(Direction.DOWN, box(4, 0, 4, 12, 4, 12));
    }

    public RubberLogBlock(Properties properties) {
        super(properties);
        BlockState state = defaultBlockState().setValue(NATURAL, false);
        for (BooleanProperty connection : CONNECTIONS.values()) {
            state = state.setValue(connection, false);
        }
        registerDefaultState(state);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(NATURAL);
        CONNECTIONS.values().forEach(builder::add);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        boolean natural = context.getPlayer() != null && context.getPlayer().isCreative();
        return withConnections(defaultBlockState().setValue(NATURAL, natural), context.getLevel(), context.getClickedPos());
    }

    public BlockState withConnections(BlockState state, BlockGetter level, BlockPos pos) {
        for (Direction direction : Direction.values()) {
            BlockPos adjacent = pos.relative(direction);
            state = state.setValue(CONNECTIONS.get(direction), connects(level, adjacent, level.getBlockState(adjacent), direction));
        }
        return state;
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighbor,
                                     LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        return state.setValue(CONNECTIONS.get(direction), connects(level, neighborPos, neighbor, direction));
    }

    private boolean connects(BlockGetter level, BlockPos pos, BlockState state, Direction direction) {
        return state.is(this) || BuiltInRegistries.BLOCK.getKey(state.getBlock()).equals(RUBBER_LEAVES)
                || direction == Direction.DOWN && state.isFaceSturdy(level, pos, Direction.UP);
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moving) {
        if (!replacement.is(this)) {
            BetweenlandsLeavesBlock.markNearbyLeaves(level, pos, 4);
        }
        super.onRemove(state, level, pos, replacement, moving);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.create(getCollisionShape(state, level, pos, context).bounds());
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        VoxelShape shape = CORE;
        for (Direction direction : Direction.values()) {
            if (state.getValue(CONNECTIONS.get(direction))) {
                shape = Shapes.or(shape, ARMS.get(direction));
            }
        }
        return shape;
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        BlockState rotated = state;
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            rotated = rotated.setValue(CONNECTIONS.get(rotation.rotate(direction)), state.getValue(CONNECTIONS.get(direction)));
        }
        return rotated;
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        BlockState mirrored = state;
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            mirrored = mirrored.setValue(CONNECTIONS.get(mirror.mirror(direction)), state.getValue(CONNECTIONS.get(direction)));
        }
        return mirrored;
    }
}

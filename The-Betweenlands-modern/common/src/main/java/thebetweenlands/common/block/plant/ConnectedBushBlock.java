package thebetweenlands.common.block.plant;

import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import thebetweenlands.common.entity.mobs.EntityGecko;

public final class ConnectedBushBlock extends Block {
    public static final Map<Direction, BooleanProperty> CONNECTIONS = PipeBlock.PROPERTY_BY_DIRECTION;
    private final boolean nesting;

    public ConnectedBushBlock(Properties properties, boolean nesting) {
        super(properties);
        this.nesting = nesting;
        BlockState state = defaultBlockState();
        for (BooleanProperty property : CONNECTIONS.values()) {
            state = state.setValue(property, false);
        }
        registerDefaultState(state);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(CONNECTIONS.values().toArray(BooleanProperty[]::new));
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return connect(defaultBlockState(), context.getLevel(), context.getClickedPos());
    }

    private BlockState connect(BlockState state, BlockGetter level, BlockPos pos) {
        for (Direction direction : Direction.values()) {
            state = updateConnection(state, level, direction, pos.relative(direction));
        }
        return state;
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState previous, boolean moving) {
        if (!level.isClientSide && !previous.is(this)) {
            level.scheduleTick(pos, this, 1);
        }
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        refreshConnections(state, level, pos);
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        // Earlier saves stored these blocks without connection properties.
        refreshConnections(state, level, pos);
    }

    private void refreshConnections(BlockState state, Level level, BlockPos pos) {
        BlockState connected = connect(state, level, pos);
        if (connected != state) {
            level.setBlock(pos, connected, UPDATE_CLIENTS | UPDATE_KNOWN_SHAPE);
        }
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighbor, LevelAccessor level,
                                     BlockPos pos, BlockPos neighborPos) {
        return updateConnection(state, level, direction, neighborPos);
    }

    private BlockState updateConnection(BlockState state, BlockGetter level, Direction direction, BlockPos pos) {
        BlockState neighbor = level.getBlockState(pos);
        boolean connected = neighbor.getBlock() instanceof ConnectedBushBlock bush && nesting == bush.nesting
                || nesting && direction == Direction.DOWN && neighbor.isFaceSturdy(level, pos, Direction.UP);
        return state.setValue(CONNECTIONS.get(direction), connected);
    }

    @Override
    protected boolean useShapeForLightOcclusion(BlockState state) {
        return false;
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return context instanceof EntityCollisionContext entityContext
                && (entityContext.getEntity() instanceof Player || !nesting && entityContext.getEntity() instanceof EntityGecko)
                ? Shapes.empty() : Shapes.block();
    }

    @Override
    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        if (nesting) {
            if (!level.isClientSide && entity instanceof LivingEntity) {
                entity.hurt(level.damageSources().cactus(), 1.0F);
            }
        } else if (entity instanceof Player) {
            entity.setDeltaMovement(entity.getDeltaMovement().multiply(0.06, 1, 0.06));
        }
    }

    @Override
    protected long getSeed(BlockState state, BlockPos pos) {
        long seed = pos.getX() * 0x2FC20FL ^ pos.getY() * 0x6EBFFF5L ^ pos.getZ();
        return seed * seed * 0x285B825L + seed * 11L;
    }
}

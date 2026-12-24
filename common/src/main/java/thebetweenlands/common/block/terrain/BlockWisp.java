package thebetweenlands.common.block.terrain;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import thebetweenlands.common.tile.TileEntityWisp;
import thebetweenlands.common.world.storage.location.AmbienceLocations;

public final class BlockWisp extends Block implements EntityBlock {
    public static final IntegerProperty COLOR = IntegerProperty.create("color", 0, 3);
    public static final BooleanProperty VISIBLE = BooleanProperty.create("visible");
    private static final VoxelShape BOUNDS = box(3.2, 3.2, 3.2, 12.8, 12.8, 12.8);

    public BlockWisp(Properties properties) {
        super(properties.noCollission().noOcclusion().replaceable().randomTicks().noLootTable());
        registerDefaultState(defaultBlockState().setValue(VISIBLE, false).setValue(COLOR, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(COLOR, VISIBLE);
    }

    @Override
    public TileEntityWisp newBlockEntity(BlockPos pos, BlockState state) {
        return new TileEntityWisp(pos, state);
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.INVISIBLE;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.getValue(VISIBLE) ? BOUNDS : Shapes.empty();
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState old, boolean moving) {
        if (!old.is(this) && level instanceof ServerLevel server) {
            tick(state.setValue(COLOR, server.random.nextInt(4)), server, pos, server.random);
        }
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        boolean visible = AmbienceLocations.revealsWisp(level, pos);
        level.setBlock(pos, state.setValue(VISIBLE, visible), UPDATE_CLIENTS);
        level.scheduleTick(pos, this, 40);
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (!level.isClientSide && state.getValue(VISIBLE)) {
            level.addFreshEntity(new ItemEntity(level, pos.getX() + 0.5, pos.getY() + 0.5,
                    pos.getZ() + 0.5, new ItemStack(this)));
        }
        return super.playerWillDestroy(level, pos, state, player);
    }
}

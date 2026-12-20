package thebetweenlands.common.block.misc;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class BlockRope extends Block {
    public static final EnumProperty<EnumRopeVariant> VARIANT = EnumProperty.create("variant", EnumRopeVariant.class);
    private static final VoxelShape BOUNDS = box(7, 0, 7, 9, 16, 9);

    public enum EnumRopeVariant implements StringRepresentable {
        SINGLE("single"), TOP("top"), MIDDLE("middle"), BOTTOM("bottom");

        private final String name;

        EnumRopeVariant(String name) {
            this.name = name;
        }

        @Override
        public String getSerializedName() {
            return name;
        }
    }

    public BlockRope(Properties properties) {
        super(properties.noOcclusion());
        registerDefaultState(defaultBlockState().setValue(VARIANT, EnumRopeVariant.SINGLE));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(VARIANT);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        var world = context.getLevel();
        var pos = context.getClickedPos();
        return world.getFluidState(pos).isEmpty() && canSurvive(defaultBlockState(), world, pos)
                ? withConnections(defaultBlockState(), world, pos) : null;
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
        var above = pos.above();
        var ceiling = world.getBlockState(above);
        return ceiling.is(this) || ceiling.isFaceSturdy(world, above, Direction.DOWN);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
            LevelAccessor world, BlockPos pos, BlockPos neighborPos) {
        if (side == Direction.UP && !canSurvive(state, world, pos)) return Blocks.AIR.defaultBlockState();
        return side.getAxis().isVertical() ? withConnections(state, world, pos) : state;
    }

    private BlockState withConnections(BlockState state, BlockGetter world, BlockPos pos) {
        boolean top = !world.getBlockState(pos.above()).is(this);
        var below = world.getBlockState(pos.below());
        boolean continues = below.is(this) || below.getBlock() instanceof LanternBlock;
        return state.setValue(VARIANT, top ? (continues ? EnumRopeVariant.TOP : EnumRopeVariant.SINGLE)
                : (continues ? EnumRopeVariant.MIDDLE : EnumRopeVariant.BOTTOM));
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return BOUNDS;
    }
}

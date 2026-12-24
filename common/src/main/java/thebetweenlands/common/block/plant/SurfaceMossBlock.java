package thebetweenlands.common.block.plant;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import thebetweenlands.util.OpenSimplexNoise;

public final class SurfaceMossBlock extends Block {
    private static final DirectionProperty FACING = BlockStateProperties.FACING;
    private static final OpenSimplexNoise CLUSTER_NOISE_A = new OpenSimplexNoise(1337);
    private static final OpenSimplexNoise CLUSTER_NOISE_B = new OpenSimplexNoise(42);
    private final boolean tinted;

    public SurfaceMossBlock(Properties properties, boolean tinted) {
        super(properties);
        this.tinted = tinted;
        registerDefaultState(defaultBlockState().setValue(FACING, Direction.DOWN));
    }

    public boolean isTinted() {
        return tinted;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return switch (state.getValue(FACING)) {
            case UP -> box(0, 0, 0, 16, 3.2, 16);
            case DOWN -> box(0, 12.8, 0, 16, 16, 16);
            case EAST -> box(0, 0, 0, 3.2, 16, 16);
            case WEST -> box(12.8, 0, 0, 16, 16, 16);
            case SOUTH -> box(0, 0, 0, 16, 16, 3.2);
            case NORTH -> box(0, 0, 12.8, 16, 16, 16);
        };
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Direction clickedFace = context.getClickedFace();
        if (canAttach(level, pos, clickedFace)) {
            return defaultBlockState().setValue(FACING, clickedFace);
        }
        for (Direction face : Direction.values()) {
            BlockPos support = pos.relative(face.getOpposite());
            if (level.getBlockState(support).isFaceSturdy(level, support, face)) {
                return defaultBlockState().setValue(FACING, face);
            }
        }
        return null;
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return canAttach(level, pos, state.getValue(FACING));
    }

    private boolean canAttach(LevelReader level, BlockPos pos, Direction face) {
        BlockPos support = pos.relative(face.getOpposite());
        return level.getBlockState(support).isFaceSturdy(level, support, face.getAxis().isVertical() ? Direction.UP : face);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                     LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        return side == state.getValue(FACING).getOpposite() && !state.canSurvive(level, pos)
                ? Blocks.AIR.defaultBlockState() : state;
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        return state.setValue(FACING, mirror.mirror(state.getValue(FACING)));
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        BlockPos min = pos.offset(-2, -2, -2);
        BlockPos max = pos.offset(2, 2, 2);
        if (!level.hasChunksAt(min, max)) {
            return;
        }
        if (random.nextInt(3) != 0) {
            if (random.nextInt(27) == 0) {
                level.removeBlock(pos, false);
            }
            return;
        }

        double x = (pos.getX() + 0.5) * 0.06;
        double y = (pos.getY() + 0.5) * 0.06;
        double z = (pos.getZ() + 0.5) * 0.06;
        if (Math.min(Math.abs(CLUSTER_NOISE_A.eval(x, y, z)), Math.abs(CLUSTER_NOISE_B.eval(x, y, z))) < 0.065) {
            return;
        }

        int count = 0;
        for (BlockPos nearby : BlockPos.betweenClosed(min, max)) {
            if (level.getBlockState(nearby).is(this) && ++count >= 6) {
                return;
            }
        }
        for (int attempt = 0; attempt < 30; attempt++) {
            int dx = random.nextInt(3) - 1;
            int dy = random.nextInt(3) - 1;
            int dz = random.nextInt(3) - 1;
            if (Math.abs(dx) + Math.abs(dy) + Math.abs(dz) > 1) {
                continue;
            }
            BlockPos target = pos.offset(dx, dy, dz);
            if (level.isEmptyBlock(target)) {
                Direction face = Direction.from3DDataValue(random.nextInt(6));
                if (canAttach(level, target, face)) {
                    level.setBlockAndUpdate(target, defaultBlockState().setValue(FACING, face));
                    return;
                }
            }
        }
    }
}

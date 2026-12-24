package thebetweenlands.common.block.structure;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;

public class BlockBeamTube extends DirectionalBlock {
    private static final MapCodec<BlockBeamTube> CODEC = simpleCodec(BlockBeamTube::new);

    public BlockBeamTube(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(FACING, Direction.UP));
    }

    @Override
    protected MapCodec<? extends BlockBeamTube> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        var player = context.getPlayer();
        return defaultBlockState().setValue(FACING, player == null ? Direction.UP : getFacingFromEntity(context.getClickedPos(), player));
    }

    private static Direction getFacingFromEntity(BlockPos pos, LivingEntity entity) {
        if (Math.abs(entity.getX() - pos.getX()) < 2 && Math.abs(entity.getZ() - pos.getZ()) < 2) {
            double eye = entity.getEyeY();
            if (eye - pos.getY() > 2) return Direction.UP;
            if (pos.getY() > eye) return Direction.DOWN;
        }
        return entity.getDirection().getOpposite();
    }
}

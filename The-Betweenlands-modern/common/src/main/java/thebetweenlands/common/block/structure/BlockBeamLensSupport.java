package thebetweenlands.common.block.structure;
import com.mojang.serialization.MapCodec;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.state.BlockState;

public final class BlockBeamLensSupport extends BlockBeamTube {
    private static final MapCodec<BlockBeamLensSupport> CODEC = simpleCodec(BlockBeamLensSupport::new);

    public BlockBeamLensSupport(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<BlockBeamLensSupport> codec() {
        return CODEC;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(FACING, context.getClickedFace().getOpposite());
    }
}

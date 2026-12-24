package thebetweenlands.common.block.terrain;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.PointedDripstoneBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DripstoneThickness;

public class BlockStalactite extends PointedDripstoneBlock {
    public static final MapCodec<PointedDripstoneBlock> CODEC = simpleCodec(BlockStalactite::new);

    public BlockStalactite(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(TIP_DIRECTION, Direction.DOWN));
    }

    @Override
    public MapCodec<PointedDripstoneBlock> codec() {
        return CODEC;
    }

    public static BlockState segment(BlockState state, Direction direction, int index, int length, boolean merged) {
        var thickness = switch (length - index - 1) {
            case 0 -> merged ? DripstoneThickness.TIP_MERGE : DripstoneThickness.TIP;
            case 1 -> DripstoneThickness.FRUSTUM;
            default -> index == 0 ? DripstoneThickness.BASE : DripstoneThickness.MIDDLE;
        };
        return state.setValue(TIP_DIRECTION, direction).setValue(THICKNESS, thickness);
    }
}

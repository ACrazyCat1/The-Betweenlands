package thebetweenlands.common.block.structure;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class BlockTemplePillar extends RotatedPillarBlock {
    private static final VoxelShape SHAPE_X = box(0, 1, 1, 16, 15, 15);
    private static final VoxelShape SHAPE_Y = box(1, 0, 1, 15, 16, 15);
    private static final VoxelShape SHAPE_Z = box(1, 1, 0, 15, 15, 16);

    public BlockTemplePillar(Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return switch (state.getValue(AXIS)) {
            case X -> SHAPE_X;
            case Y -> SHAPE_Y;
            case Z -> SHAPE_Z;
        };
    }
}

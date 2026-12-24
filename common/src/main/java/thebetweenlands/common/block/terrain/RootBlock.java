package thebetweenlands.common.block.terrain;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import thebetweenlands.common.block.WaterloggableBlock;
import thebetweenlands.common.registries.WorldgenRegistry;

public final class RootBlock extends WaterloggableBlock {
    private static final VoxelShape SUBMERGED_SHAPE = box(4, 0, 4, 12, 16, 12);

    public RootBlock(Properties properties, boolean legacyUnderwater) {
        super(properties.noOcclusion(), legacyUnderwater);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        var placement = super.getStateForPlacement(context);
        return placement == null ? null
                : withWater(WorldgenRegistry.block("root").defaultBlockState(), placement.getFluidState());
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.getValue(WATERLOGGED) ? Shapes.empty() : super.getCollisionShape(state, level, pos, context);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.getValue(WATERLOGGED) ? SUBMERGED_SHAPE : super.getShape(state, level, pos, context);
    }
}

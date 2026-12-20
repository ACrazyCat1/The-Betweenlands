package thebetweenlands.common.block.misc;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class BlockWithBounds extends Block {
    private final VoxelShape outline;
    private final VoxelShape collision;

    public BlockWithBounds(Properties properties, double[] outline, double[] collision, boolean nonSolid) {
        super(properties.noOcclusion().dynamicShape());
        this.outline = outline == null ? Shapes.block() : bounds(outline);
        this.collision = collision == null ? nonSolid ? Shapes.empty() : this.outline : bounds(collision);
    }

    private static VoxelShape bounds(double[] box) {
        if (box.length == 0) return Shapes.empty();
        return Shapes.box(box[0], box[1], box[2], box[3], box[4], box[5]);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return outline;
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return collision;
    }
}

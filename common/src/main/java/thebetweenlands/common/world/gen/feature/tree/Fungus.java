package thebetweenlands.common.world.gen.feature.tree;
import java.util.Stack;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;

public class Fungus {
    private int posX;
    private int posY;
    private int posZ;

    private int radius;

    public Fungus(BlockPos pos, int radius) {
        this.posX = pos.getX();
        this.posY = pos.getY();
        this.posZ = pos.getZ();
        this.radius = radius;
    }

    public void generate(TreeBlocks world) {
        BlockState fungus = TreeBlocks.block("shelf_fungus").defaultBlockState();
        for (int y = posY; y > posY - radius; y -= 2) {
            if (radius > 1) {
                radius--;
            }
            BlockPos center = new BlockPos(posX, y, posZ);
            Stack<BlockPos> pendingCoords = new Stack<BlockPos>();
            pendingCoords.add(center);
            while (!pendingCoords.isEmpty()) {
                BlockPos coord = pendingCoords.pop();
                if (world.getBlockState(coord).canBeReplaced() || world.getBlockState(coord.above()).canBeReplaced()) {
                    world.setBlockState(coord, fungus);
                }
                for (Direction direction : WorldGenGiantTreeTrunk.DIRECTIONS) {
                    BlockPos neighborCoord = coord.relative(direction);
                    BlockState block = world.getBlockState(neighborCoord);
                    BlockState above = world.getBlockState(neighborCoord.above());
                    if (!pendingCoords.contains(neighborCoord) && getDistanceBetweenChunkCoordinates(center, neighborCoord) <= radius && (block.canBeReplaced() || (above.canBeReplaced() && block.getBlock() != fungus.getBlock()))) {
                        pendingCoords.add(neighborCoord);
                    }
                }
            }
        }
    }

    private int getDistanceBetweenChunkCoordinates(BlockPos a, BlockPos b) {
        return (int) Math.round(Math.sqrt(a.distSqr(b)));
    }
}

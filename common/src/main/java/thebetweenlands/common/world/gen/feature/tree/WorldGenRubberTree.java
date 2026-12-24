package thebetweenlands.common.world.gen.feature.tree;
import net.minecraft.core.BlockPos;
import thebetweenlands.common.block.terrain.BetweenlandsLeavesBlock;
import thebetweenlands.common.block.terrain.RubberLogBlock;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.world.gen.feature.structure.StructurePlacement;
import static thebetweenlands.common.world.gen.biome.decorator.BiomeDecoratorBetweenlands.state;


public class WorldGenRubberTree {
    private BlockState log;
    private BlockState leaves;

    private MutableBlockPos checkPos = new MutableBlockPos();

    private void createBranch(StructurePlacement world, RandomSource rand, int x, int y, int z, int dir, int branchLength) {
        for (int i = 0; i <= branchLength; ++i) {

            if (i >= 1) {
                y++;
            }

            if (dir == 1) {
                world.setBlock(new BlockPos(x + i, y, z), log);
                world.setBlock(new BlockPos(x + i + 1, y, z), log);
            }

            if (dir == 2) {
                world.setBlock(new BlockPos(x - i, y, z), log);
                world.setBlock(new BlockPos(x - i - 1, y, z), log);
            }

            if (dir == 3) {
                world.setBlock(new BlockPos(x, y, z + i), log);
                world.setBlock(new BlockPos(x, y, z + i + 1), log);
            }

            if (dir == 4) {
                world.setBlock(new BlockPos(x, y, z - i), log);
                world.setBlock(new BlockPos(x, y, z - i - 1), log);
            }

        }
    }

    private void createMainCanopy(StructurePlacement world, RandomSource rand, int x, int y, int z, int maxRadius) {
        for (int x1 = x - maxRadius; x1 <= x + maxRadius; x1++)
            for (int z1 = z - maxRadius; z1 <= z + maxRadius; z1++)
                for (int y1 = y; y1 < y + maxRadius; y1++) {
                    double dSq = Math.pow(x1 - x, 2.0D) + Math.pow(z1 - z, 2.0D) + Math.pow(y1 - y, 2.0D);
                    if (Math.round(Math.sqrt(dSq)) <= maxRadius)
                        if (world.getBlockState(this.checkPos.set(x1, y1, z1)).getBlock() != log.getBlock() && rand.nextInt(5) != 0)
                            world.setBlock(new BlockPos(x1, y1, z1), leaves);
                }
    }

    public boolean generate(StructurePlacement world, RandomSource rand, BlockPos position) {
        int x = position.getX();
        int y = position.getY();
        int z = position.getZ();

        int height = rand.nextInt(8) + 8;
        int maxRadius = 4;

        this.log = state("log_rubber").setValue(RubberLogBlock.NATURAL, true);
        this.leaves = state("leaves_rubber_tree").setValue(BetweenlandsLeavesBlock.CHECK_DECAY, false);



        for (int xx = x - maxRadius; xx <= x + maxRadius; xx++)
            for (int zz = z - maxRadius; zz <= z + maxRadius; zz++)
                for (int yy = y + 2; yy < y + height; yy++)
                    if (!world.isAirBlock(checkPos.set(xx, yy, zz)) && !world.getBlockState(checkPos.set(xx, yy, zz)).canBeReplaced())
                        return false;

        for (int yy = y; yy < y + height; ++yy) {
            world.setBlock(new BlockPos(x, yy, z), log);

            if (yy == y + height - 1)
                createMainCanopy(world, rand, x, yy, z, maxRadius);

            if (yy == y + height - 2) {
                createBranch(world, rand, x + 1, yy, z, 1, 1);
                createBranch(world, rand, x- 1, yy, z, 2, 1);
                createBranch(world, rand, x, yy, z + 1, 3, 1);
                createBranch(world, rand, x, yy, z - 1, 4, 1);
            }
        }
        return true;
    }

}

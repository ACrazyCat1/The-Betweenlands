package thebetweenlands.common.world.gen.feature.tree;
import net.minecraft.core.BlockPos;
import thebetweenlands.common.block.terrain.BetweenlandsLeavesBlock;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.block.terrain.BetweenlandsLogBlock;
import thebetweenlands.common.block.terrain.BetweenlandsLogBlock.LogAxis;
import thebetweenlands.common.world.gen.feature.structure.StructurePlacement;
import static thebetweenlands.common.world.gen.biome.decorator.BiomeDecoratorBetweenlands.state;


public class WorldGenSapTree {
    private BlockState logX, logY, logZ, roots;
    private BlockState  leaves;

    public boolean generate(StructurePlacement world, RandomSource rand, BlockPos pos) {
        int height = rand.nextInt(3) + 16;
        int maxRadius = 6;

        this.logX = state("log_sap").trySetValue(BetweenlandsLogBlock.AXIS, LogAxis.X);
        this.logY = state("log_sap").trySetValue(BetweenlandsLogBlock.AXIS, LogAxis.Y);
        this.logZ = state("log_sap").trySetValue(BetweenlandsLogBlock.AXIS, LogAxis.Z);
        this.roots = state("log_sap").trySetValue(BetweenlandsLogBlock.AXIS, LogAxis.NONE);
        this.leaves = state("leaves_sap_tree").setValue(BetweenlandsLeavesBlock.CHECK_DECAY, false);

        for (int xx = - maxRadius; xx <= maxRadius; xx++)
            for (int zz = - maxRadius; zz <= maxRadius; zz++)
                for (int yy = 2; yy < height; yy++)
                    if (!world.isAirBlock(pos.offset(xx, yy, zz)) && !world.getBlockState(pos.offset(xx, yy, zz)).canBeReplaced())
                        return false;

        for (int yy = 0; yy < height; ++yy) {
            world.setBlock(pos.offset(0, yy, 0), logY);

            if (yy == 0)
                createRoots(world, pos);

            if (yy == height - 1)
                createLeaves(world, pos.offset(0, yy, 0), true);

            if (yy == height - 8 || yy == height - 12) {
                if (rand.nextBoolean()) {
                    createBranch(world, rand, pos.offset(1, yy - rand.nextInt(2), 0), 1, 2);
                    createBranch(world, rand, pos.offset(- 1, yy - rand.nextInt(2), 0), 2, 2);
                    createBranch(world, rand, pos.offset(0, yy - rand.nextInt(2), 1), 3, 2);
                    createBranch(world, rand, pos.offset(0, yy - rand.nextInt(2), - 1), 4, 2);
                } else {
                    createBranch(world, rand, pos.offset(2, yy - rand.nextInt(2), 2), 5, 2);
                    createBranch(world, rand, pos.offset(- 2, yy - rand.nextInt(2), - 2), 6, 2);
                    createBranch(world, rand, pos.offset(- 2, yy - rand.nextInt(2), 2), 7, 2);
                    createBranch(world, rand, pos.offset(2, yy - rand.nextInt(2), - 2), 8, 2);
                }
            }

            if (yy == height - 4) {
                if (rand.nextBoolean()) {
                    createBranch(world, rand, pos.offset(1, yy - rand.nextInt(2), 0), 1, 1);
                    createBranch(world, rand, pos.offset(- 1, yy - rand.nextInt(2), 0), 2, 1);
                    createBranch(world, rand, pos.offset(0, yy - rand.nextInt(2), 1), 3, 1);
                    createBranch(world, rand, pos.offset(0, yy - rand.nextInt(2), - 1), 4, 1);
                } else {
                    createBranch(world, rand, pos.offset(2, yy - rand.nextInt(2), 2), 5, 1);
                    createBranch(world, rand, pos.offset(- 2, yy - rand.nextInt(2), - 2), 6, 1);
                    createBranch(world, rand, pos.offset(- 2, yy - rand.nextInt(2), 2), 7, 1);
                    createBranch(world, rand, pos.offset(2, yy - rand.nextInt(2), - 2), 8, 1);
                }
            }
        }
        return true;
    }

    private void createBranch(StructurePlacement world, RandomSource rand, BlockPos pos, int dir, int branchLength) {
        boolean branchBend = false;
        int y = 0;
        for (int i = 0; i <= branchLength; ++i) {

            if (i >= 1) {
                y++;
                branchBend = true;
            }

            if (dir == 1) {
                world.setBlock(pos.offset(i, y, 0), branchBend ? logY : logX);
                if(i == branchLength) {
                    createLeaves(world, pos.offset(i, y, 0), false);
                }
            }

            if (dir == 2) {
                world.setBlock(pos.offset(- i, y, 0), branchBend ? logY : logX);
                if(i == branchLength) {
                    createLeaves(world, pos.offset(- i, y, 0), false);
                }
            }

            if (dir == 3) {
                world.setBlock(pos.offset(0, y, i), branchBend ? logY : logZ);
                if(i == branchLength) {
                    createLeaves(world, pos.offset(0, y, i), false);
                }
            }

            if (dir == 4) {
                world.setBlock(pos.offset(0, y, - i), branchBend ? logY : logZ);
                if(i == branchLength) {
                    createLeaves(world, pos.offset(0, y, - i), false);
                }
            }

            if (dir == 5) {
                world.setBlock(pos.offset(i - 1, y, i - 1),branchBend ? logY : logX);
                if(i == branchLength) {
                    createLeaves(world, pos.offset(i - 1, y, i - 1), false);
                }
            }

            if (dir == 6) {
                world.setBlock(pos.offset(- i + 1, y, - i + 1), branchBend ? logY : logX);
                if(i == branchLength) {
                    createLeaves(world, pos.offset(- i + 1, y, - i + 1), false);
                }
            }

            if (dir == 7) {
                world.setBlock(pos.offset(- i + 1, y, i - 1), branchBend ? logY : logZ);
                if(i == branchLength) {
                    createLeaves(world, pos.offset(- i + 1, y, i - 1), false);
                }
            }

            if (dir == 8) {
                world.setBlock(pos.offset(i - 1, y, - i + 1), branchBend ? logY : logZ);
                if(i == branchLength) {
                    createLeaves(world, pos.offset(i - 1, y, - i + 1), false);
                }
            }
        }
    }

    private void createLeaves(StructurePlacement world, BlockPos pos, boolean top) {
        world.setBlock(pos.offset(0, 0, 1), leaves);
        world.setBlock(pos.offset(0, 0, - 1), leaves);
        world.setBlock(pos.offset(1, 0, 0), leaves);
        world.setBlock(pos.offset(- 1, 0, 0), leaves);

        if(top)
            world.setBlock(pos.offset(0, 1, 0), leaves);
        else
            world.setBlock(pos.offset(0, - 1, 0), leaves);
    }

    private void createRoots(StructurePlacement world, BlockPos pos) {
        world.setBlock(pos.offset(0, 0, 1), roots);
        world.setBlock(pos.offset(0, 0, - 1), roots);
        world.setBlock(pos.offset(1, 0, 0), roots);
        world.setBlock(pos.offset(- 1, 0, 0), roots);
    }

}

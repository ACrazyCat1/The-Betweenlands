package thebetweenlands.common.world.gen.feature;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import thebetweenlands.common.world.gen.feature.structure.StructurePlacement;
import static thebetweenlands.common.world.gen.biome.decorator.BiomeDecoratorBetweenlands.state;


public class WorldGenRottenWeedwoodTree {
    private BlockState log;
    private BlockState bark;
    private BlockState wood;
    private BlockState ivy;

    public boolean generate(StructurePlacement world, RandomSource rand, BlockPos pos) {
        int radius = rand.nextInt(2) + 3;
        int height = rand.nextInt(2) + 15;
        int maxRadius = 9;

        this.log = state("log_rotten_bark");
        this.bark = state("log_rotten_bark");
        this.wood = state("weedwood");
        this.ivy = state("poison_ivy");

        if (!world.isAreaLoaded(pos.offset(-maxRadius, 0, -maxRadius), pos.offset(maxRadius, 0, maxRadius)))
            return false;

        int x = pos.getX();
        int y = pos.getY();
        int z = pos.getZ();

        boolean hasPoisonIvy = rand.nextInt(2) == 0;

        for (int xx = x - maxRadius; xx <= x + maxRadius; xx++)
            for (int zz = z - maxRadius; zz <= z + maxRadius; zz++)
                for (int yy = y + 2; yy < y + height; yy++)
                    if (!world.isAirBlock(new BlockPos(xx, yy, zz)) && !world.getBlockState(new BlockPos(xx, yy, zz)).canBeReplaced())
                        return false;


        for (int yy = y; yy < y + height; ++yy) {
            if (yy % 5 == 0 && radius > 1)
                --radius;

            for (int i = radius * -1; i <= radius; ++i)
                for (int j = radius * -1; j <= radius; ++j) {
                    double dSq = i * i + j * j;
                    if (Math.round(Math.sqrt(dSq)) < radius && yy <= y + height - 2)
                        world.setBlock(new BlockPos(x + i, yy, z + j), wood);
                    if (Math.round(Math.sqrt(dSq)) == radius && yy == y || Math.round(Math.sqrt(dSq)) == radius && yy <= y + height - 1)
                        world.setBlock(new BlockPos(x + i, yy, z + j), bark);
                }

            if (yy == y + height/2 + 2) {
                createBranch(world, rand, x + radius + 1, yy - rand.nextInt(1), z, 1, false, rand.nextInt(2) + 4, hasPoisonIvy);
                createBranch(world, rand, x - radius - 1, yy - rand.nextInt(1), z, 2, false, rand.nextInt(2) + 4, hasPoisonIvy);
                createBranch(world, rand, x, yy - rand.nextInt(1), z + radius + 1, 3, false, rand.nextInt(2) + 4, hasPoisonIvy);
                createBranch(world, rand, x, yy - rand.nextInt(1), z - radius - 1, 4, false, rand.nextInt(2) + 4, hasPoisonIvy);

                createBranch(world, rand, x + radius + 1, yy - rand.nextInt(1), z + radius + 1, 5, false, rand.nextInt(2) + 3, hasPoisonIvy);
                createBranch(world, rand, x - radius - 1, yy - rand.nextInt(1), z - radius - 1, 6, false, rand.nextInt(2) + 3, hasPoisonIvy);
                createBranch(world, rand, x - radius - 1, yy - rand.nextInt(1), z + radius + 1, 7, false, rand.nextInt(2) + 3, hasPoisonIvy);
                createBranch(world, rand, x + radius + 1, yy - rand.nextInt(1), z - radius - 1, 8, false, rand.nextInt(2) + 3, hasPoisonIvy);
            }

            if (yy == y + height/2 + 4) {
                createSmallBranch(world, rand, x + radius + 1, yy - rand.nextInt(1), z, 1, 4);
                createSmallBranch(world, rand, x - radius - 1, yy - rand.nextInt(1), z, 2, 4);
                createSmallBranch(world, rand, x, yy - rand.nextInt(1), z + radius + 1, 3, 4);
                createSmallBranch(world, rand, x, yy - rand.nextInt(1), z - radius - 1, 4, 4);

                createSmallBranch(world, rand, x + radius + 1, yy - rand.nextInt(1), z + radius + 1, 5, 3);
                createSmallBranch(world, rand, x - radius - 1, yy - rand.nextInt(1), z - radius - 1, 6, 3);
                createSmallBranch(world, rand, x - radius - 1, yy - rand.nextInt(1), z + radius + 1, 7, 3);
                createSmallBranch(world, rand, x + radius + 1, yy - rand.nextInt(1), z - radius - 1, 8, 3);
            }

            if (yy == y + height/2 + 7) {
                createSmallBranch(world, rand, x + radius + 1, yy - rand.nextInt(2), z, 1, 2);
                createSmallBranch(world, rand, x - radius - 1, yy - rand.nextInt(2), z, 2, 2);
                createSmallBranch(world, rand, x, yy - rand.nextInt(3), z + radius + 1, 3, 2);
                createSmallBranch(world, rand, x, yy - rand.nextInt(3), z - radius - 1, 4, 2);

                createSmallBranch(world, rand, x + radius + 1, yy - rand.nextInt(1), z + radius + 1, 5, 2);
                createSmallBranch(world, rand, x - radius - 1, yy - rand.nextInt(1), z - radius - 1, 6, 2);
                createSmallBranch(world, rand, x - radius - 1, yy - rand.nextInt(1), z + radius + 1, 7, 2);
                createSmallBranch(world, rand, x + radius + 1, yy - rand.nextInt(1), z - radius - 1, 8, 2);
            }

            if (yy == y + 1) {
                createBranch(world, rand, x + radius + 1, yy - rand.nextInt(3), z, 1, true, rand.nextInt(2) + 3, hasPoisonIvy);
                createBranch(world, rand, x - radius - 1, yy - rand.nextInt(3), z, 2, true, rand.nextInt(2) + 3, hasPoisonIvy);
                createBranch(world, rand, x, yy - rand.nextInt(3), z + radius + 1, 3, true, rand.nextInt(2) + 3, hasPoisonIvy);
                createBranch(world, rand, x, yy - rand.nextInt(3), z - radius - 1, 4, true, rand.nextInt(2) + 3, hasPoisonIvy);

                createBranch(world, rand, x + radius + 1, yy - rand.nextInt(2), z + radius + 1, 5, true, rand.nextInt(2) + 3, hasPoisonIvy);
                createBranch(world, rand, x - radius - 1, yy - rand.nextInt(2), z - radius - 1, 6, true, rand.nextInt(2) + 3, hasPoisonIvy);
                createBranch(world, rand, x - radius - 1, yy - rand.nextInt(2), z + radius + 1, 7, true, rand.nextInt(2) + 3, hasPoisonIvy);
                createBranch(world, rand, x + radius + 1, yy - rand.nextInt(2), z - radius - 1, 8, true, rand.nextInt(2) + 3, hasPoisonIvy);
            }
        }
        return true;
    }

    private void createSmallBranch(StructurePlacement world, RandomSource rand, int x, int y, int z, int dir, int branchLength) {
        for (int i = 0; i <= branchLength; ++i) {
            if (dir == 1)
                world.setBlock(new BlockPos(x + i, y, z), log);

            if (dir == 2)
                world.setBlock(new BlockPos(x - i, y, z), log);

            if (dir == 3)
                world.setBlock(new BlockPos(x, y, z + i), log);

            if (dir == 4)
                world.setBlock(new BlockPos(x, y, z - i), log);

            if (dir == 5)
                world.setBlock(new BlockPos(x + i - 1, y, z + i - 1), log);

            if (dir == 6)
                world.setBlock(new BlockPos(x - i + 1, y, z - i + 1), log);

            if (dir == 7)
                world.setBlock(new BlockPos(x - i + 1, y, z + i - 1), log);

            if (dir == 8)
                world.setBlock(new BlockPos(x + i - 1, y, z - i + 1), log);
        }
    }


    private void createBranch(StructurePlacement world, RandomSource rand, int x, int y, int z, int dir, boolean root, int branchLength, boolean ivy) {
        for (int i = 0; i <= branchLength; ++i) {

            if (i >= 3) {
                if(!root)
                    y++;
                else
                    y--;
            }

            if (dir == 1)
                if (!root) {
                    world.setBlock(new BlockPos(x + i, y, z), log);
                    if (i <= branchLength && ivy)
                        addVines(world, rand, x + i, y - 1, z, Direction.WEST);
                } else {
                    world.setBlock(new BlockPos(x + i, y, z), log);
                    world.setBlock(new BlockPos(x + i, y - 1, z), log);
                }

            if (dir == 2)
                if (!root) {
                    world.setBlock(new BlockPos(x - i, y, z), log);
                    if (i <= branchLength && ivy)
                        addVines(world, rand, x - i, y - 1, z, Direction.EAST);
                } else {
                    world.setBlock(new BlockPos(x - i, y, z), log);
                    world.setBlock(new BlockPos(x - i, y - 1, z), log);
                }

            if (dir == 3)
                if (!root) {
                    world.setBlock(new BlockPos(x, y, z + i), log);
                    if (i <= branchLength && ivy)
                        addVines(world, rand, x, y - 1, z + i, Direction.NORTH);
                } else {
                    world.setBlock(new BlockPos(x, y, z + i), log);
                    world.setBlock(new BlockPos(x, y - 1, z + i), log);
                }

            if (dir == 4)
                if (!root) {
                    world.setBlock(new BlockPos(x, y, z - i), log);
                    if (i <= branchLength && ivy)
                        addVines(world, rand, x, y - 1, z - i, Direction.SOUTH);
                } else {
                    world.setBlock(new BlockPos(x, y, z - i), log);
                    world.setBlock(new BlockPos(x, y - 1, z - i), log);
                }

            if (dir == 5)
                if (!root) {
                    world.setBlock(new BlockPos(x + i - 1, y, z + i - 1), log);
                    if (i <= branchLength && ivy)
                        addVines(world, rand, x + i - 1, y - 1, z + i - 1, Direction.WEST);
                } else {
                    world.setBlock(new BlockPos(x + i - 1, y, z + i - 1), log);
                    world.setBlock(new BlockPos(x + i - 1, y - 1, z + i - 1), log);
                }

            if (dir == 6)
                if (!root) {
                    world.setBlock(new BlockPos(x - i + 1, y, z - i + 1), log);
                    if (i <= branchLength && ivy)
                        addVines(world, rand, x - i + 1, y - 1, z - i + 1, Direction.SOUTH);
                } else {
                    world.setBlock(new BlockPos(x - i + 1, y, z - i + 1), log);
                    world.setBlock(new BlockPos(x - i + 1, y - 1, z - i + 1), log);
                }

            if (dir == 7)
                if (!root) {
                    world.setBlock(new BlockPos(x - i + 1, y, z + i - 1), log);
                    if (i <= branchLength && ivy)
                        addVines(world, rand, x - i + 1, y - 1, z + i - 1, Direction.EAST);
                } else {
                    world.setBlock(new BlockPos(x - i + 1, y, z + i - 1), log);
                    world.setBlock(new BlockPos(x - i + 1, y - 1, z + i - 1), log);
                }

            if (dir == 8)
                if (!root) {
                    world.setBlock(new BlockPos(x + i - 1, y, z - i + 1), log);
                    if (i <= branchLength && ivy)
                        addVines(world, rand, x + i - 1, y - 1, z - i + 1, Direction.NORTH);
                } else {
                    world.setBlock(new BlockPos(x + i - 1, y, z - i + 1), log);
                    world.setBlock(new BlockPos(x + i - 1, y - 1, z - i + 1), log);
                }
        }
    }

    private void addVines(StructurePlacement world, RandomSource rand, int x, int y, int z, Direction... dirs) {
        BlockState state = this.ivy;
        for(Direction dir : dirs) {
            switch(dir) {
            default:
            case NORTH:
                state = state.trySetValue(BlockStateProperties.NORTH, true);
                break;
            case SOUTH:
                state = state.trySetValue(BlockStateProperties.SOUTH, true);
                break;
            case EAST:
                state = state.trySetValue(BlockStateProperties.EAST, true);
                break;
            case WEST:
                state = state.trySetValue(BlockStateProperties.WEST, true);
                break;
            case UP:
                state = state.trySetValue(BlockStateProperties.UP, true);
                break;
            }
        }
        if (world.isFullBlock(new BlockPos(x, y, z).relative(dirs[0])) && rand.nextInt(4) != 0) {
            int length = rand.nextInt(4) + 4;
            for (int yy = y; yy > y - length; --yy)
                if (world.isAirBlock(new BlockPos(x, yy, z))) {
                    world.setBlock(new BlockPos(x, yy, z), state);
                } else {
                    break;
                }
        }
    }
}

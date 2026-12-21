package thebetweenlands.common.world.gen.feature.structure;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import thebetweenlands.common.fluid.BetweenlandsLiquid;

final class WorldGenTarPoolDungeon extends WorldGenHelper {
    @Override
    public boolean generate(StructurePlacement world, RandomSource rand, BlockPos pos) {
        byte height = 10;
        int halfSize = 7;

        int x = pos.getX();
        int y = pos.getY();
        int z = pos.getZ();

        if (!world.isAreaLoaded(pos.offset(-8, -1, -8), pos.offset(8, height + 1, 8)))
            return false;

        if (y + height + 1 >= 120 - height || y - 1 <= 15 + height)
            return false;

        for (int xx = x - halfSize - 1; xx <= x + halfSize + 1; ++xx)
            for (int yy = y - 1; yy <= y + height + 1; ++yy)
                for (int zz = z - halfSize - 1; zz <= z + halfSize + 1; ++zz) {
                    if ((yy == y - 1 || yy == y + height + 1) && !world.isFullBlock(new BlockPos(xx, yy, zz)))
                        return false;
                }

        for (int x1 = x - halfSize; x1 <= x + halfSize; x1++)
            for (int z1 = z - halfSize; z1 <= z + halfSize; z1++)
                for (int y1 = y; y1 < y + height; y1++) {
                    double dSq = Math.pow(x1 - x, 2.0D) + Math.pow(z1 - z, 2.0D) + Math.pow(y1 - y, 2.0D);
                    if (Math.round(Math.sqrt(dSq)) <= halfSize && y1 >= y + 3)
                        world.setBlock(new BlockPos(x1, y1, z1), Blocks.AIR.defaultBlockState());
                }

        for (int yy = y + 2; yy >= y; --yy) {
            for (int xx = halfSize * -1; xx <= halfSize; ++xx) {
                for (int zz = halfSize * -1; zz <= halfSize; ++zz) {
                    double dSq = xx * xx + zz * zz;
                    if (Math.round(Math.sqrt(dSq)) == halfSize - 2 && yy >= y + 1) {
                        world.setBlock(new BlockPos(x + xx, yy, z + zz), state("betweenstone_tiles"));
                        if (rand.nextBoolean() && yy == y + 2)
                            if ((xx % 4 == 0 || zz % 4 == 0 || xx % 3 == 0 || zz % 3 == 0 ) && world.getBlockState(new BlockPos(x + xx,  y + 6, z + zz)).is(state("betweenstone").getBlock()))
                                placePillar(world, x + xx, y + 3, z + zz, rand);
                    }
                    if (Math.round(Math.sqrt(dSq)) <= halfSize && Math.round(Math.sqrt(dSq)) >= halfSize -1 && yy <= y + 2)
                        world.setBlock(new BlockPos(x + xx, yy, z + zz), state("betweenstone"));
                    if (Math.round(Math.sqrt(dSq)) < halfSize - 2 && yy >= y + 1)
                        world.setBlock(new BlockPos(x + xx, yy, z + zz), BetweenlandsLiquid.TAR.sourceBlock());
                    if (Math.round(Math.sqrt(dSq)) < halfSize - 2 && yy == y) {
                        if (rand.nextBoolean() && rand.nextBoolean())
                            world.setBlock(new BlockPos(x + xx, yy, z + zz), state("tar_solid"));
                        else
                            world.setBlock(new BlockPos(x + xx, yy, z + zz), state("betweenstone"));
                        if (rand.nextInt(18) == 0) {
                            int variant = rand.nextInt(3);
                            var facing = Direction.from2DDataValue(rand.nextInt(4));
                            world.setLoot(new BlockPos(x + xx, yy, z + zz), vessel("tar_loot_pot", facing, variant),
                                    loot("tar_pool_pot"), rand.nextLong());
                        }
                    }
                }
            }
        }

        world.setBlock(new BlockPos(x + rand.nextInt(halfSize - 2) - rand.nextInt(halfSize - 2), y, z + rand.nextInt(halfSize - 2) - rand.nextInt(halfSize - 2)), state("tar_beast_spawner"));


        return true;
    }

    private void placePillar(StructurePlacement world, int x, int y, int z, RandomSource rand) {
        int randHeight = rand.nextInt(3);
        for (int yy = y; randHeight + y >= yy; ++yy)
            world.setBlock(new BlockPos(x, yy, z), state("betweenstone_brick_wall"));
    }

}

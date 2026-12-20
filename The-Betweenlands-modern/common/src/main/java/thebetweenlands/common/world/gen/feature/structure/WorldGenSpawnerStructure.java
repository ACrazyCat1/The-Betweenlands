package thebetweenlands.common.world.gen.feature.structure;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.StairBlock;

final class WorldGenSpawnerStructure extends WorldGenHelper {
    @Override
    public boolean generate(StructurePlacement world, RandomSource random, BlockPos position) {
        return generateStructure1(world, random, position);
    }

    public boolean generateStructure1(StructurePlacement world, RandomSource random, BlockPos pos) {
        BlockPos.MutableBlockPos checkPos = new BlockPos.MutableBlockPos();

        int x = pos.getX();
        int y = pos.getY();
        int z = pos.getZ();

        int surfaceBlocks = 0;
        for (int xx = x; xx < x + 5; xx++) {
            for (int zz = z; zz < z + 5; zz++) {
                for (int yy = y; yy < y + 5; yy++) {
                    if(yy == y && SurfaceType.MIXED_GROUND.matches(world.getBlockState(checkPos.set(xx, y - 1, zz))))
                        surfaceBlocks++;
                    if (!world.isAirBlock(checkPos.set(xx, yy, zz)) && !isReplaceable(world.getBlockState(checkPos.set(xx, yy, zz))))
                        return false;
                }
                for (int yy = y; yy >= y - 5; yy--) {
                    if(!world.isAirBlock(checkPos.set(xx, yy, zz)) && !isReplaceable(world.getBlockState(checkPos.set(xx, yy, zz))))
                        break;
                    if(yy <= y - 5)
                        return false;
                }
            }
        }
        if(surfaceBlocks < 8)
            return false;

        for (int xx = x; xx < x + 5; xx++) {
            for (int zz = z; zz < z + 5; zz++) {
                for (int yy = y; yy >= y - 5; yy--) {
                    if(!world.isAirBlock(checkPos.set(xx, yy, zz)) && !isReplaceable(world.getBlockState(checkPos.set(xx, yy, zz))))
                        break;
                    world.setBlock(new BlockPos(xx, yy, zz), state("betweenstone_bricks"));
                }
            }
        }

        for (int yy = y; yy < y + 5; yy++) {
            if (yy == y) {
                world.setBlock(new BlockPos(x, yy, z), state("betweenstone_bricks"));
                world.setBlock(new BlockPos(x + 4, yy, z), state("betweenstone_bricks"));
                world.setBlock(new BlockPos(x + 4, yy, z + 4), state("betweenstone_bricks"));
                world.setBlock(new BlockPos(x, yy, z + 4), state("betweenstone_bricks"));
                for (int xx = x + 1; xx < x + 4; xx++) {
                    world.setBlock(new BlockPos(xx, yy, z), state("betweenstone_brick_stairs").setValue(StairBlock.FACING, Direction.SOUTH));
                    world.setBlock(new BlockPos(xx, yy, z + 4), state("betweenstone_brick_stairs").setValue(StairBlock.FACING, Direction.NORTH));
                }
                for (int zz = z + 1; zz < z + 4; zz++) {
                    world.setBlock(new BlockPos(x, yy, zz), state("betweenstone_brick_stairs").setValue(StairBlock.FACING, Direction.EAST));
                    world.setBlock(new BlockPos(x + 1, yy, zz), state("betweenstone_tiles"));
                    if (zz != z + 2)
                        world.setBlock(new BlockPos(x + 2, yy, zz), state("betweenstone_tiles"));
                    else {
                        world.setBlock(new BlockPos(x + 2, yy, zz), state("betweenstone_chiseled"));
                        world.setBlock(new BlockPos(x + 2, yy + 2, zz), state("mob_spawner"));
                    }
                    world.setBlock(new BlockPos(x + 3, yy, zz), state("betweenstone_tiles"));
                    world.setBlock(new BlockPos(x + 4, yy, zz), state("betweenstone_brick_stairs").setValue(StairBlock.FACING, Direction.WEST));
                }

                int corner = random.nextInt(4);
                var chest = new BlockPos(x + (corner < 2 ? 1 : 3), yy + 1, z + ((corner & 1) == 0 ? 1 : 3));
                world.setLoot(chest, state("weedwood_chest"), loot("spawner_chest"), random.nextLong());
            } else if (yy < y + 4) {
                world.setBlock(new BlockPos(x, yy, z), state("betweenstone_tiles"));
                world.setBlock(new BlockPos(x + 4, yy, z), state("betweenstone_tiles"));
                world.setBlock(new BlockPos(x + 4, yy, z + 4), state("betweenstone_tiles"));
                world.setBlock(new BlockPos(x, yy, z + 4), state("betweenstone_tiles"));
            } else {
                world.setBlock(new BlockPos(x, yy, z), state("betweenstone_brick_slab"));
                world.setBlock(new BlockPos(x + 4, yy, z), state("betweenstone_brick_slab"));
                world.setBlock(new BlockPos(x + 4, yy, z + 4), state("betweenstone_brick_slab"));
                world.setBlock(new BlockPos(x, yy, z + 4), state("betweenstone_brick_slab"));
                for (int xx = x + 1; xx < x + 4; xx++) {
                    world.setBlock(new BlockPos(xx, yy, z), state("betweenstone_tiles"));
                    world.setBlock(new BlockPos(xx, yy, z + 4), state("betweenstone_tiles"));
                }
                for (int zz = z + 1; zz < z + 4; zz++) {
                    world.setBlock(new BlockPos(x, yy, zz), state("betweenstone_tiles"));
                    world.setBlock(new BlockPos(x + 4, yy, zz), state("betweenstone_tiles"));
                }
            }
        }

        return true;
    }
}

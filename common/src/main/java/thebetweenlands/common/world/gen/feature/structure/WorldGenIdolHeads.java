package thebetweenlands.common.world.gen.feature.structure;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Half;
import thebetweenlands.common.block.terrain.BlockCragrock;

final class WorldGenIdolHeads extends WorldGenHelper {
    private BlockState solid = state("smooth_cragrock");
    private BlockState slab = state("smooth_cragrock_slab");
    private BlockState stairs = state("smooth_cragrock_stairs");
    private BlockState octine = state("octine_block");






    public WorldGenIdolHeads() {
        depth = 8;
        width = 8;

    }

    public boolean generateStructure(StructurePlacement world, RandomSource rand, int x, int y, int z) {
        // air check
        BlockPos.MutableBlockPos checkPos = new BlockPos.MutableBlockPos();
        for (int xx = x - depth / 2; xx <= x + depth / 2; ++xx) {
            for(int zz = z - width / 2; zz <= z + width / 2; ++zz) {
                for(int yy = y + 1; yy < y + 8; ++yy ) {
                    if(!world.isAirBlock(checkPos.set(xx, yy, zz)) && !isReplaceable(world.getBlockState(checkPos.set(xx, yy, zz)))) {
                        return false;
                    }
                }
                for (int yy = y; yy >= y - 5; yy--) {
                    if(!world.isAirBlock(checkPos.set(xx, yy, zz)) && !isReplaceable(world.getBlockState(checkPos.set(xx, yy, zz))))
                        break;
                    if(yy <= y - 5)
                        return false;
                }
            }
        }

        int direction = rand.nextInt(4);
        int headType = rand.nextInt(3);
        int xx = x;//- depth / 2;
        int zz = z;//- width / 2;

        switch (headType) {
        case 0:// Gold Head
            rotatedCubeVolume(world, xx, y, zz, 1, 0, 2, solid, 6, 4, 5, direction);
            rotatedCubeVolume(world, xx, y, zz, 0, 3, 4, solid, 1, 2, 2, direction);
            rotatedCubeVolume(world, xx, y, zz, 7, 3, 4, solid, 1, 2, 2, direction);
            rotatedCubeVolume(world, xx, y, zz, 1, 5, 1, solid, 6, 2, 6, direction);
            rotatedCubeVolume(world, xx, y, zz, 1, 4, 3, solid, 6, 1, 4, direction);
            rotatedCubeVolume(world, xx, y, zz, 3, 3, 0, solid, 2, 4, 3, direction);
            rotatedCubeVolume(world, xx, y, zz, 2, 3, 1, solid, 1, 1, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 5, 3, 1, solid, 1, 1, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 3, 7, 1, solid, 2, 1, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 3, 7, 3, solid, 2, 1, 2, direction);
            rotatedCubeVolume(world, xx, y, zz, 3, 7, 6, solid, 2, 1, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 3, 6, 7, solid, 2, 1, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 3, 4, 7, solid, 2, 1, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 2, 4, 3, octine, 1, 1, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 5, 4, 3, octine, 1, 1, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 2, 1, 1, slab, 4, 1, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 2, 2, 1, topSlab(slab), 4, 1, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 1, 1, 1,
                    direction == 0 ? stairs.setValue(StairBlock.FACING, Direction.WEST) :
                        direction == 2 ? stairs.setValue(StairBlock.FACING, Direction.EAST) :
                            direction == 1 ? stairs.setValue(StairBlock.FACING, Direction.NORTH) :
                                stairs.setValue(StairBlock.FACING, Direction.SOUTH), 1, 1, 1, direction); //bottom right
            rotatedCubeVolume(world, xx, y, zz, 6, 1, 1,
                    direction == 0 ? stairs.setValue(StairBlock.FACING, Direction.EAST) :
                        direction == 2 ? stairs.setValue(StairBlock.FACING, Direction.WEST) :
                            direction == 1 ? stairs.setValue(StairBlock.FACING, Direction.SOUTH) :
                                stairs.setValue(StairBlock.FACING, Direction.NORTH), 1, 1, 1, direction); //bottom left
            rotatedCubeVolume(world, xx, y, zz, 1, 2, 1,
                    direction == 0 ? stairs.setValue(StairBlock.FACING, Direction.WEST).setValue(StairBlock.HALF, Half.TOP) :
                        direction == 2 ? stairs.setValue(StairBlock.FACING, Direction.EAST).setValue(StairBlock.HALF, Half.TOP) :
                            direction == 1 ? stairs.setValue(StairBlock.FACING, Direction.NORTH).setValue(StairBlock.HALF, Half.TOP) :
                                stairs.setValue(StairBlock.FACING, Direction.SOUTH).setValue(StairBlock.HALF, Half.TOP), 1, 1, 1, direction); //top right
            rotatedCubeVolume(world, xx, y, zz, 6, 2, 1,
                    direction == 0 ? stairs.setValue(StairBlock.FACING, Direction.EAST).setValue(StairBlock.HALF, Half.TOP) :
                        direction == 2 ? stairs.setValue(StairBlock.FACING, Direction.WEST).setValue(StairBlock.HALF, Half.TOP) :
                            direction == 1 ? stairs.setValue(StairBlock.FACING, Direction.SOUTH).setValue(StairBlock.HALF, Half.TOP) :
                                stairs.setValue(StairBlock.FACING, Direction.NORTH).setValue(StairBlock.HALF, Half.TOP), 1, 1, 1, direction); //top left
            break;

        case 1:// Silver Head
            rotatedCubeVolume(world, xx, y, zz, 1, 0, 2, solid, 6, 4, 5, direction);
            rotatedCubeVolume(world, xx, y, zz, 0, 1, 4, solid, 1, 5, 2, direction);
            rotatedCubeVolume(world, xx, y, zz, 7, 1, 4, solid, 1, 5, 2, direction);
            rotatedCubeVolume(world, xx, y, zz, 3, 1, 7, solid, 2, 5, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 1, 4, 3, solid, 6, 3, 4, direction);
            rotatedCubeVolume(world, xx, y, zz, 1, 7, 1, solid, 2, 1, 6, direction);
            rotatedCubeVolume(world, xx, y, zz, 1, 6, 1, topSlab(slab), 2, 1, 2, direction);
            rotatedCubeVolume(world, xx, y, zz, 3, 7, 1, slab, 2, 1, 6, direction);
            rotatedCubeVolume(world, xx, y, zz, 5, 7, 1, solid, 2, 1, 6, direction);
            rotatedCubeVolume(world, xx, y, zz, 5, 6, 1, topSlab(slab), 2, 1, 2, direction);
            rotatedCubeVolume(world, xx, y, zz, 3, 3, 0, solid, 2, 3, 3, direction);
            rotatedCubeVolume(world, xx, y, zz, 3, 6, 1, solid, 2, 1, 2, direction);
            rotatedCubeVolume(world, xx, y, zz, 1, 4, 2, slab, 2, 1, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 5, 4, 2, slab, 2, 1, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 2, 3, 1, solid, 4, 1, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 2, 5, 3, octine, 1, 1, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 5, 5, 3, octine, 1, 1, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 3, 1, 1,
                    direction == 0 ? stairs.setValue(StairBlock.FACING, Direction.WEST) :
                        direction == 2 ? stairs.setValue(StairBlock.FACING, Direction.EAST) :
                            direction == 1 ? stairs.setValue(StairBlock.FACING, Direction.NORTH) :
                                stairs.setValue(StairBlock.FACING, Direction.SOUTH), 1, 1, 1, direction); //bottom right
            rotatedCubeVolume(world, xx, y, zz, 4, 1, 1,
                    direction == 0 ? stairs.setValue(StairBlock.FACING, Direction.EAST) :
                        direction == 2 ? stairs.setValue(StairBlock.FACING, Direction.WEST) :
                            direction == 1 ? stairs.setValue(StairBlock.FACING, Direction.SOUTH) :
                                stairs.setValue(StairBlock.FACING, Direction.NORTH), 1, 1, 1, direction); //bottom left
            rotatedCubeVolume(world, xx, y, zz, 3, 2, 1,
                    direction == 0 ? stairs.setValue(StairBlock.FACING, Direction.WEST).setValue(StairBlock.HALF, Half.TOP) :
                        direction == 2 ? stairs.setValue(StairBlock.FACING, Direction.EAST).setValue(StairBlock.HALF, Half.TOP) :
                            direction == 1 ? stairs.setValue(StairBlock.FACING, Direction.NORTH).setValue(StairBlock.HALF, Half.TOP) :
                                stairs.setValue(StairBlock.FACING, Direction.SOUTH).setValue(StairBlock.HALF, Half.TOP), 1, 1, 1, direction); //top right
            rotatedCubeVolume(world, xx, y, zz, 4, 2, 1,
                    direction == 0 ? stairs.setValue(StairBlock.FACING, Direction.EAST).setValue(StairBlock.HALF, Half.TOP) :
                        direction == 2 ? stairs.setValue(StairBlock.FACING, Direction.WEST).setValue(StairBlock.HALF, Half.TOP) :
                            direction == 1 ? stairs.setValue(StairBlock.FACING, Direction.SOUTH).setValue(StairBlock.HALF, Half.TOP) :
                                stairs.setValue(StairBlock.FACING, Direction.NORTH).setValue(StairBlock.HALF, Half.TOP), 1, 1, 1, direction); //top left
            break;

        case 2://Bronze Head
            rotatedCubeVolume(world, xx, y, zz, 1, 0, 2, solid, 6, 4, 5, direction);
            rotatedCubeVolume(world, xx, y, zz, 0, 1, 4, solid, 1, 5, 2, direction);
            rotatedCubeVolume(world, xx, y, zz, 7, 1, 4, solid, 1, 5, 2, direction);
            rotatedCubeVolume(world, xx, y, zz, 2, 2, 7, solid, 4, 4, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 1, 6, 1, solid, 6, 1, 6, direction);
            rotatedCubeVolume(world, xx, y, zz, 2, 7, 1, solid, 4, 1, 2, direction);
            rotatedCubeVolume(world, xx, y, zz, 2, 7, 4, solid, 4, 1, 2, direction);
            rotatedCubeVolume(world, xx, y, zz, 1, 4, 3, solid, 6, 2, 4, direction);
            rotatedCubeVolume(world, xx, y, zz, 3, 3, 0, solid, 2, 4, 3, direction);
            rotatedCubeVolume(world, xx, y, zz, 1, 4, 2, slab, 2, 1, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 5, 4, 2, slab, 2, 1, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 2, 3, 1, solid, 4, 1, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 2, 5, 3, octine, 1, 1, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 5, 5, 3, octine, 1, 1, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 3, 1, 1, slab, 2, 1, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 3, 2, 1, topSlab(slab), 2, 1, 1, direction);
            rotatedCubeVolume(world, xx, y, zz, 2, 1, 1,
                    direction == 0 ? stairs.setValue(StairBlock.FACING, Direction.WEST) :
                        direction == 2 ? stairs.setValue(StairBlock.FACING, Direction.EAST) :
                            direction == 1 ? stairs.setValue(StairBlock.FACING, Direction.NORTH) :
                                stairs.setValue(StairBlock.FACING, Direction.SOUTH), 1, 1, 1, direction); //bottom right
            rotatedCubeVolume(world, xx, y, zz, 5, 1, 1,
                    direction == 0 ? stairs.setValue(StairBlock.FACING, Direction.EAST) :
                        direction == 2 ? stairs.setValue(StairBlock.FACING, Direction.WEST) :
                            direction == 1 ? stairs.setValue(StairBlock.FACING, Direction.SOUTH) :
                                stairs.setValue(StairBlock.FACING, Direction.NORTH), 1, 1, 1, direction); //bottom left
            rotatedCubeVolume(world, xx, y, zz, 2, 2, 1,
                    direction == 0 ? stairs.setValue(StairBlock.FACING, Direction.WEST).setValue(StairBlock.HALF, Half.TOP) :
                        direction == 2 ? stairs.setValue(StairBlock.FACING, Direction.EAST).setValue(StairBlock.HALF, Half.TOP) :
                            direction == 1 ? stairs.setValue(StairBlock.FACING, Direction.NORTH).setValue(StairBlock.HALF, Half.TOP) :
                                stairs.setValue(StairBlock.FACING, Direction.SOUTH).setValue(StairBlock.HALF, Half.TOP), 1, 1, 1, direction); //top right
            rotatedCubeVolume(world, xx, y, zz, 5, 2, 1,
                    direction == 0 ? stairs.setValue(StairBlock.FACING, Direction.EAST).setValue(StairBlock.HALF, Half.TOP) :
                        direction == 2 ? stairs.setValue(StairBlock.FACING, Direction.WEST).setValue(StairBlock.HALF, Half.TOP) :
                            direction == 1 ? stairs.setValue(StairBlock.FACING, Direction.SOUTH).setValue(StairBlock.HALF, Half.TOP) :
                                stairs.setValue(StairBlock.FACING, Direction.NORTH).setValue(StairBlock.HALF, Half.TOP), 1, 1, 1, direction); //top left
            break;
        }

        for (int i = 0; i < 40 + rand.nextInt(160); i++) {
            int type = rand.nextInt(4);
            var origin = new BlockPos(x - 3 + rand.nextInt(6), y + 3 + rand.nextInt(6), z - 3 + rand.nextInt(6));
            switch (type) {
                case 0 -> replaceCluster(world, rand, origin, solid, state("cragrock"));
                case 1 -> replaceCluster(world, rand, origin, slab, state("cragrock_brick_slab"));
                case 2 -> replaceCluster(world, rand, origin, stairs, state("cragrock_brick_stairs"));
                case 3 -> replaceCluster(world, rand, origin, solid, state("cragrock").setValue(BlockCragrock.VARIANT, 2));
                default -> throw new IllegalStateException();
            }
            if (rand.nextInt(4) == 0) {
                var plant = state(rand.nextInt(8) == 0 ? "lichen" : "moss");
                var plantOrigin = new BlockPos(x - 3 + rand.nextInt(6), y + 3 + rand.nextInt(6), z - 3 + rand.nextInt(6));
                growMoss(world, rand, plantOrigin, plant);
            }
        }
        world.setLoot(new BlockPos(x, y - 1, z), state("weedwood_chest"), loot("idol_heads_chest"), rand.nextLong());
        return true;
    }

    private void replaceCluster(StructurePlacement world, RandomSource random, BlockPos origin,
            BlockState target, BlockState replacement) {
        origin = descend(world, origin);
        for (int i = 0; i < 128; i++) {
            var pos = sample(random, origin);
            var previous = world.getBlockState(pos);
            if (previous.is(target.getBlock())) {
                var state = replacement;
                if (previous.hasProperty(SlabBlock.TYPE)) state = state.setValue(SlabBlock.TYPE, previous.getValue(SlabBlock.TYPE));
                if (previous.hasProperty(StairBlock.FACING)) {
                    state = state.setValue(StairBlock.FACING, previous.getValue(StairBlock.FACING))
                            .setValue(StairBlock.HALF, previous.getValue(StairBlock.HALF))
                            .setValue(StairBlock.SHAPE, previous.getValue(StairBlock.SHAPE));
                }
                world.setBlock(pos, state);
            }
        }
    }

    private void growMoss(StructurePlacement world, RandomSource random, BlockPos origin, BlockState plant) {
        origin = descend(world, origin);
        for (int i = 0; i < 256; i++) {
            var pos = sample(random, origin);
            if (world.isAirBlock(pos) && world.isFullBlock(pos.below())) world.setBlock(pos, plant);
        }
    }

    private static BlockPos descend(StructurePlacement world, BlockPos pos) {
        while (pos.getY() > 0 && world.isAirBlock(pos)) pos = pos.below();
        return pos;
    }

    private static BlockPos sample(RandomSource random, BlockPos origin) {
        return origin.offset(random.nextInt(8) - random.nextInt(8), random.nextInt(5) - random.nextInt(5),
                random.nextInt(8) - random.nextInt(8));
    }

    @Override
    public boolean generate(StructurePlacement worldIn, RandomSource rand, BlockPos position) {
        return generateStructure(worldIn, rand, position.getX(), position.getY(), position.getZ());
    }
}

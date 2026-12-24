package thebetweenlands.common.world.gen.feature.structure;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.block.plant.BetweenlandsPlantBlock;
import thebetweenlands.common.block.plant.EdgePlantBlock;
import thebetweenlands.common.block.terrain.BlockCragrock;

final class WorldGenChiromawNest extends WorldGenHelper {

    public BlockState CRAGROCK = state("cragrock");
    public BlockState NESTING_BLOCK_BONES = state("nesting_block_bones");
    public BlockState NESTING_BLOCK_STICKS = state("nesting_block_sticks");
    public BlockState ROOT = state("root");

    //shrooms
    public BlockState BLACK_HAT_MUSHROOM = state("black_hat_mushroom");
    public BlockState FLAT_HEAD_MUSHROOM = state("flat_head_mushroom");
    public BlockState ROTBULB = state("rotbulb");

    //floor plants
    public BlockState SWAMP_TALLGRASS = state("swamp_tallgrass");
    public BlockState SHOOTS = state("shoots");

    //wall plants
    public BlockState MOSS = state("dead_moss");
    public BlockState LICHEN = state("dead_lichen");

    //edge plants
    public BlockState EDGE_SHROOM = state("edge_shroom");
    public BlockState EDGE_MOSS = state("edge_moss");
    public BlockState EDGE_LEAF = state("edge_leaf");

    //ground item loot
    public BlockState GROUND_ITEM = state("ground_item");

    @Override
    public boolean generate(StructurePlacement world, RandomSource rand, BlockPos pos) {
        for(int xo = -4; xo <= 4; xo++) {
            for(int zo = -4; zo <= 4; zo++) {
                BlockPos checkPos = pos.offset(xo, -1, zo);
                if(xo*xo + zo*zo <= 16 && (world.isAirBlock(checkPos) || !world.getBlockState(checkPos).getFluidState().isEmpty())) {
                    return false;
                }
            }
        }

        for(int xo = -2; xo <= 2; xo++) {
            for(int yo = 3; yo <= 6; yo++) {
                for(int zo = -2; zo <= 2; zo++) {
                    BlockPos checkPos = pos.offset(xo, yo, zo);
                    BlockState state = world.getBlockState(checkPos);

                    if(!isReplaceable(state) && !SurfaceType.MIXED_GROUND.matches(state) && state.getBlock() instanceof BetweenlandsPlantBlock == false) {
                        return false;
                    }
                }
            }
        }

        generateRockPile(world, rand, pos);
        generateNest(world, rand, pos.above(6));

        return true;
    }

    public void generateNest(StructurePlacement world, RandomSource rand, BlockPos pos) {
        for (int xx = -3; xx <= 3; xx++) {
            for (int zz = -3; zz <= 3; zz++) {
                for (int yy = 0; yy > -3; yy--) {
                    double dSqDome = Math.pow(xx, 2.0D) + Math.pow(zz, 2.0D) + Math.pow(yy, 2.0D);

                    if (Math.round(Math.sqrt(dSqDome)) < 4) {
                        world.setBlock(pos.offset(xx, yy, zz), rand.nextInt(4) == 0 ? NESTING_BLOCK_BONES : NESTING_BLOCK_STICKS);

                        if (yy == 0 && Math.round(Math.sqrt(dSqDome)) == 1) {
                            world.setBlock(pos.offset(xx, yy, zz), Blocks.AIR.defaultBlockState());
                            markNestContents(world, rand, pos.offset(xx, yy, zz));
                        }
                    }
                    world.setBlock(pos.offset(0, yy, 0),  CRAGROCK.setValue(BlockCragrock.VARIANT, getCragrockForYLevel(rand, yy + 3)));
                }
            }
        }
    }

    private void markNestContents(StructurePlacement world, RandomSource random, BlockPos pos) {
        if (random.nextBoolean()) {
            // Keep the original egg variant draw while the hatchling entity is pending.
            random.nextBoolean();
        } else if (!(random.nextBoolean() && random.nextBoolean())) {
            world.setBlock(pos, GROUND_ITEM);
        }
    }

    public void generateRockPile(StructurePlacement world, RandomSource rand, BlockPos pos) {
        for (int xx = -6; xx <= 6; xx++) {
            for (int zz = -6; zz <= 6; zz++) {
                for (int yy = 0; yy < 4; yy++) {
                    double dSqDome = Math.pow(xx, 2.0D) + Math.pow(zz, 2.0D) + Math.pow(yy, 2.0D);

                    if (yy == 0 && rand.nextBoolean() && Math.round(Math.sqrt(dSqDome)) == 5)
                        world.setBlock(pos.offset(xx, yy, zz), CRAGROCK.setValue(BlockCragrock.VARIANT, getCragrockForYLevel(rand, 1)));

                    if (yy == 0 && rand.nextBoolean() && Math.round(Math.sqrt(dSqDome)) == 6)
                        if (isPlantableAbove(world, pos.offset(xx, yy, zz)))
                            setRandomRoot(world, pos.offset(xx, yy, zz), rand);

                    if (Math.round(Math.sqrt(dSqDome)) < 5)
                        world.setBlock(pos.offset(xx, yy, zz), CRAGROCK.setValue(BlockCragrock.VARIANT, getCragrockForYLevel(rand, yy)));
                }
            }
        }

        for (int yy = -1; yy < 4; yy++) {
            addGroundPlants(world, pos.offset(-5, 0, -5), rand, 11, yy, 11, false, true, true);
            addEdgePlant(world, pos.offset(-5, 0, -5), rand, 11, yy, 11);
        }

        addWallPlants(world, pos.offset(2, 0, -2), rand, 3, 4, 5, Direction.EAST);
        addWallPlants(world, pos.offset(-4, 0, -2), rand, 3, 4, 5, Direction.WEST);
        addWallPlants(world, pos.offset(-2, 0, -4), rand, 5, 4, 3, Direction.NORTH);
        addWallPlants(world, pos.offset(-2, 0, 2), rand, 5, 4, 3, Direction.SOUTH);

    }

    public void setRandomRoot(StructurePlacement world, BlockPos pos, RandomSource rand) {
        int rnd = rand.nextInt(32);
        if (rnd < 8) {
            world.setBlock(pos, ROOT);
        } else if (rnd < 16) {
            world.setBlock(pos, ROOT);
            if (world.isAirBlock(pos.above(1)))
                world.setBlock(pos.above(1), ROOT);
        } else if (rnd < 24) {
            world.setBlock(pos, ROOT);
            if (world.isAirBlock(pos.above(1)) && world.isAirBlock(pos.above(2))) {
                world.setBlock(pos.above(1), ROOT);
                world.setBlock(pos.above(2), ROOT);
            }
        } else {
            world.setBlock(pos, ROOT);
            if (world.isAirBlock(pos.above(1)) && world.isAirBlock(pos.above(2)) && world.isAirBlock(pos.above(3))) {
                world.setBlock(pos.above(1), ROOT);
                world.setBlock(pos.above(2), ROOT);
                world.setBlock(pos.above(3), ROOT);
            }
        }
    }

    public void addGroundPlants(StructurePlacement world, BlockPos pos, RandomSource rand, int x, int y, int z, boolean addMoss, boolean addWeeds, boolean addMushrooms) {
        for (int horizontalX = 0; horizontalX < x; horizontalX++)
            for (int horizontalZ = 0; horizontalZ < z; horizontalZ++) {
                if (isPlantableAbove(world, pos.offset(horizontalX, y, horizontalZ)))
                    if (addWeeds && plantingChance(rand))
                        world.setBlock(pos.offset(horizontalX, y + 1, horizontalZ), getRandomFloorPlant(rand));
                    else if (addMushrooms && plantingChance(rand))
                        world.setBlock(pos.offset(horizontalX, y + 1, horizontalZ), getRandomMushroom(rand));
                    else if (addMoss && rand.nextBoolean())
                        world.setBlock(pos.offset(horizontalX, y + 1, horizontalZ), MOSS);
            }
    }

    public void addEdgePlant(StructurePlacement world, BlockPos pos, RandomSource rand, int x, int y, int z) {
        for (int horizontalX = 0; horizontalX < x; horizontalX++)
            for (int horizontalZ = 0; horizontalZ < z; horizontalZ++) {
                BlockPos ground = pos.offset(horizontalX, y, horizontalZ);
                BlockPos plant = ground.above();
                for (Direction facing : Direction.Plane.HORIZONTAL) {
                    Direction outward = facing.getOpposite();
                    if (world.isFaceSturdy(plant.relative(facing), outward) && plantingChance(rand) && isPlantableAbove(world, ground)) {
                        world.setBlock(plant, getRandomEdgePlant(rand).setValue(EdgePlantBlock.FACING, outward));
                    }
                }
            }
    }

    public void addWallPlants(StructurePlacement world, BlockPos pos, RandomSource rand, int x, int y, int z, Direction facing) {
        for (int horizontalX = 0; horizontalX < x; horizontalX++)
            for (int horizontalZ = 0; horizontalZ < z; horizontalZ++)
                for (int vertical = 0; vertical < y; vertical++)
                    if (plantingChance(rand) && isPlantableWall(world, pos.offset(horizontalX, vertical, horizontalZ), facing))
                        world.setBlock(pos.offset(horizontalX, vertical, horizontalZ).relative(facing), MOSS);
    }

    public boolean isPlantableAbove(StructurePlacement world, BlockPos pos) {
        BlockState state = world.getBlockState(pos);
        return SurfaceType.MIXED_GROUND.matches(state) && world.isAirBlock(pos.above());
    }

    public boolean isPlantableWall(StructurePlacement world, BlockPos pos, Direction facing) {
        BlockState state = world.getBlockState(pos);
        return world.isFullBlock(pos) && world.isAirBlock(pos.relative(facing));
    }

    public boolean plantingChance(RandomSource rand) {
        return rand.nextBoolean() && rand.nextBoolean();
    }

    private int getCragrockForYLevel(RandomSource rand, int y) {
        return y < 1 ? 0 : y >= 1 && y < 3 ? (rand.nextBoolean() ? 0 : 2) : 1;
    }

    public BlockState getRandomFloorPlant(RandomSource rand) {
        return rand.nextBoolean() ? SWAMP_TALLGRASS : SHOOTS; //what plants do we want
    }

    public BlockState getRandomMushroom(RandomSource rand) {
        int type = rand.nextInt(30);
        if (type < 10)
            return FLAT_HEAD_MUSHROOM;
        else if (type < 20)
            return BLACK_HAT_MUSHROOM;
        else
            return ROTBULB;
    }

    public BlockState getRandomEdgePlant(RandomSource rand) {
        int type = rand.nextInt(3);
        switch (type) {
        case 0:
            return EDGE_SHROOM;
        case 1:
            return EDGE_MOSS;
        case 2:
            return EDGE_LEAF;
        }
        return EDGE_SHROOM;
    }

}

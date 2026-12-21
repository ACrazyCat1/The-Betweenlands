package thebetweenlands.common.world.gen.feature.structure;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.block.WaterloggableBlock;
import thebetweenlands.common.block.plant.StackableAquaticPlantBlock;
import thebetweenlands.common.block.plant.SwampReedBlock;

final class WorldGenUnderwaterRuins extends WorldGenHelper {

    private final BlockState cragrockBrick = state("cragrock_bricks");
    private final BlockState cragrockBrickCracked = state("cragrock_bricks_cracked");
    private final BlockState cragrockBrickMossy = state("cragrock_bricks_mossy");
    private final BlockState cragrockTile = state("cragrock_tiles");
    private final BlockState cragrockTileCracked = state("cragrock_tiles_cracked");
    private final BlockState cragrockTileMossy = state("cragrock_tiles_mossy");
    private final BlockState cragrockChisel = state("cragrock_chiseled");
    private final BlockState cragrockBrickStairs = state("cragrock_brick_stairs");
    private static final List<BlockState> UNDERWATER_PLANTS = List.of(state("swamp_reed"), state("water_weeds"), state("swamp_kelp"));

    public WorldGenUnderwaterRuins() {
        super();
    }

    @Override
    public boolean generate(StructurePlacement world, RandomSource rand, BlockPos position) {

        //Pick a random feature
        boolean generated;
        switch (rand.nextInt(5)) {
            case 1:
                generated = structureArch(world, rand, position);
                break;
            case 2:
                generated = structurePillars(world, rand, position);
                break;
            case 3:
                generated = structureRing(world, rand, position);
                break;
            case 4:
                generated = structureShrine(world, rand, position);
                break;
            case 0:
            default:
                generated = structureShelter(world, rand, position);
                break;
        }

        if (generated) {
            //Decorate some plants
            for (int x = -8; x <= 8; x++) {
                for (int z = -8; z <= 8; z++) {
                    if (rand.nextInt(4) == 0) {
                        BlockState plant = UNDERWATER_PLANTS.get(rand.nextInt(UNDERWATER_PLANTS.size()));
                        BlockPos pos = position.offset(x, 0, z);

                        boolean reed = plant.getBlock() instanceof SwampReedBlock;
                        if (reed || plant == state("swamp_kelp")) {
                            if (SurfaceType.DIRT.matches(world.getBlockState(pos))) {
                                int height = rand.nextInt(6) + 3;
                                for (int y = 0; y <= height; y++) {
                                    BlockPos plantPos = pos.above(y + 1);
                                    BlockState state = world.getBlockState(plantPos);
                                    if(state.getBlock() != Blocks.AIR && !SurfaceType.WATER.matches(state)) {
                                        break;
                                    }
                                    if(SurfaceType.WATER.matches(state) && isReplaceable(state)) {
                                        if (reed) {
                                            world.setBlock(plantPos, SwampReedBlock.placementState(state,
                                                    world.getBlockState(plantPos.above())));
                                            var below = world.getBlockState(plantPos.below());
                                            if (below.getBlock() instanceof SwampReedBlock) {
                                                world.setBlock(plantPos.below(), below.setValue(SwampReedBlock.TOP, false));
                                            }
                                        } else {
                                            world.setBlock(plantPos, WaterloggableBlock.withWater(plant, state.getFluidState()));
                                            var below = world.getBlockState(plantPos.below());
                                            if (below.getBlock() instanceof StackableAquaticPlantBlock) {
                                                world.setBlock(plantPos.below(), below.setValue(StackableAquaticPlantBlock.TOP, false));
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            //We assume that other plants do not have a stacking height
                            BlockState state = world.getBlockState(pos.above());
                            if (SurfaceType.DIRT.matches(world.getBlockState(pos)) && SurfaceType.WATER.matches(state) && isReplaceable(state)) {
                                world.setBlock(pos.above(), WaterloggableBlock.withWater(plant, state.getFluidState()));
                            }
                        }
                    }
                }
            }

        }

        return generated;
    }

    //generate a ring with 4 corner pillars
    private boolean structureRing(StructurePlacement world, RandomSource rand, BlockPos position) {
        //NOTE: Ring size is 3, 5, 7. Generate 2-7, ring size 7 has a middle pillar
        int ringsize = Mth.clamp(rand.nextInt(6) + 2, 4, 7); // 0, 1, 2, 3, 4, 5 -> 2, 3, 4, 5, 6, 7
        int center = ringsize / 2;
        int pillarheight = ringsize + rand.nextInt(3); // + 0, 1, 2

        if (!checkValidSpace(world, position.getX(), position.getY(), position.getZ(), ringsize, pillarheight + 1, ringsize))
            return false;

        //floor
        for (int fx = -center; fx <= center; fx++) {
            for (int fz = -center; fz <= center; fz++) {
                //floor
                world.setBlock(position.offset(fx, 0, fz), getTileGrade(rand));

                //put a pot in the middle of the ring
                if (fx > -center + 1 && fx < center - 1) {
                    //do not put a pot in the middle, especially for ringsize = 7
                    if (fx != 0 && fz != 0) {
                        if (rand.nextInt(7) == 0) {
                            setLootPot(world, rand, position.offset(fx, 1, fz));
                        }
                    }
                }

                //ring
                if (!(Math.abs(fx) == center && Math.abs(fz) == center)) {
                    if (Math.abs(fx) == center || Math.abs(fz) == center) {
                        world.setBlock(position.offset(fx, 1, fz), getBrickGrade(rand));

                        //put a pot on the ring
                        if (rand.nextInt(5) == 0) {
                            setLootPot(world, rand, position.offset(fx, 2, fz));
                        }
                    }
                } else {
                    //pillar
                    buildPillar(world, rand, position.offset(fx, 1, fz), pillarheight);
                }

                //middle pillar
                if (ringsize >= 7 && (fx == 0 && fz == 0)) {
                    buildPillar(world, rand, position.offset(fx, 1, fz), ringsize);
                }
            }
        }

        return true;
    }

    private void buildPillar(StructurePlacement world, RandomSource rand, BlockPos pos, int height) {
        for (int y = 0; y <= height; y++) {
            world.setBlock(pos.offset(0, y, 0), getTileGrade(rand));
        }
        //put a pot on top
        if (rand.nextInt(4) == 0) {
            setLootPot(world, rand, pos.offset(0, height + 1, 0));
        }
    }

    //generate a pillar ring
    private boolean structurePillars(StructurePlacement world, RandomSource rand, BlockPos position) {
        if (!checkValidSpace(world, position.getX(), position.getY(), position.getZ(), 7, 9, 7))
            return false;

        //7x7 grid, 5x5 grid of tiles
        int basepillar = 3; //max height 8

        //floor
        for (int x = -2; x <= 2; x++) {
            for (int z = -2; z <= 2; z++) {
                if (rand.nextInt(3) == 0) {
                    world.setBlock(position.offset(x, 0, z), getTileGrade(rand));
                }
                if (rand.nextInt(8) == 0) {
                    setMudLootPot(world, rand, position.offset(x, 0, z));
                }
            }
        }
        world.setBlock(position.offset(-1, 0, 0), getBrickGrade(rand));
        world.setBlock(position.offset(1, 0, 0), getBrickGrade(rand));
        world.setBlock(position.offset(0, 0, -1), getBrickGrade(rand));
        world.setBlock(position.offset(0, 0, 1), getBrickGrade(rand));

        position.offset(0, 1, 0);

        //north
        buildPillar2(world, rand, position.offset(0, 0, -3), rand.nextInt(6) + basepillar);
        //ne
        buildPillar2(world, rand, position.offset(2, 0, -2), rand.nextInt(6) + basepillar);
        //east
        buildPillar2(world, rand, position.offset(3, 0, 0), rand.nextInt(6) + basepillar);
        //se
        buildPillar2(world, rand, position.offset(2, 0, 2), rand.nextInt(6) + basepillar);
        //south
        buildPillar2(world, rand, position.offset(0, 0, 3), rand.nextInt(6) + basepillar);
        //sw
        buildPillar2(world, rand, position.offset(-2, 0, 2), rand.nextInt(6) + basepillar);
        //west
        buildPillar2(world, rand, position.offset(-3, 0, 0), rand.nextInt(6) + basepillar);
        //nw
        buildPillar2(world, rand, position.offset(-2, 0, -2), rand.nextInt(6) + basepillar);

        return true;
    }

    private void buildPillar2(StructurePlacement world, RandomSource rand, BlockPos pos, int height) {
        for (int y = 0; y <= height; y++) {
            //if we hit the top, make it chiselled
            world.setBlock(pos.offset(0, y, 0), y == height ? cragrockChisel : getTileGrade(rand));
        }
        //put a pot on top
        if (rand.nextInt(4) == 0) {
            setLootPot(world, rand, pos.offset(0, height + 1, 0));
        }
    }

    //generate some arches
    private boolean structureArch(StructurePlacement world, RandomSource rand, BlockPos pos) {
        if (!checkValidSpace(world, pos.getX(), pos.getY(), pos.getZ(), 7, 7, 7))
            return false;

        boolean north, south, east, west;
        do {
            north = buildArch(world, rand, pos.offset(1, 0, 1), Direction.NORTH); //north
            east = buildArch(world, rand, pos.offset(1, 0, 0), Direction.EAST); //east
            south = buildArch(world, rand, pos, Direction.SOUTH); //south
            west = buildArch(world, rand, pos.offset(0, 0, 1), Direction.WEST); //west
        } while (!north && !south && !east && !west);

        for (int x = -3; x <= 3; x++) {
            for (int z = -3; z <= 3; z++) {
                if (rand.nextInt(9) == 0) {
                    world.setBlock(pos.offset(x, 0, z), state("pearl_block"));
                }
            }
        }

        return true;
    }

    private boolean buildArch(StructurePlacement world, RandomSource rand, BlockPos pos, Direction directionIn) {
        if (rand.nextBoolean()) {
            int direction = directionIn.get2DDataValue();
            int x = pos.getX();
            int y = pos.getY();
            int z = pos.getZ();

            rotatedCubeVolume(world, x, y, z, 0, 0, -3, getBrickGrade(rand), 1, 4, 1, direction);
            rotatedCubeVolume(world, x, y, z, 0, 4, -3, getStateFromRotation(3, direction, cragrockBrickStairs, EnumRotationSequence.STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 0, 4, -2, getStateFromRotation(1, direction, cragrockBrickStairs, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 0, 5, -2, getStateFromRotation(3, direction, cragrockBrickStairs, EnumRotationSequence.STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 0, 5, -1, getStateFromRotation(1, direction, cragrockBrickStairs, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);

            return true;
        }

        return false;
    }

    //generate a shelter
    private boolean structureShelter(StructurePlacement world, RandomSource random, BlockPos pos) {
        int length = (random.nextInt(3) + 7) / 2;
        int width = (random.nextInt(3) + 7) / 2;
        boolean basement = random.nextInt(5) == 0;

        if (!checkValidSpace(world, pos.getX(), pos.getY(), pos.getZ(), length * 2, 5, width * 2))
            return false;

        for (int x = -length; x <= length; x++) {
            for (int z = -width; z <= width; z++) {
                world.setBlock(pos.offset(x, 0, z), getTileGrade(random));

                //build wall
                if (Math.abs(x) == length || Math.abs(z) == width) {
                    int height = random.nextInt(3) + 2;
                    for (int y = 0; y <= height; y++) {
                        world.setBlock(pos.offset(x, y + 1, z), getBrickGrade(random));
                    }
                }

                //floor pots
                if ((Math.abs(x) != length || Math.abs(z) != width)) {
                    if (random.nextInt(10) == 0) {
                        setMudLootPot(world, random, pos.offset(x, 0, z));
                    }
                }

                //basement
                if (basement) {
                    for (int y = -1; y >= -3; y--) {

                        if (Math.abs(x) == length || Math.abs(z) == width) { //underground wall
                            world.setBlock(pos.offset(x, y, z), getBrickGrade(random));
                        } else if (y == -3) { //floor
                            world.setBlock(pos.offset(x, y, z), getTileGrade(random));
                        } else { //clear, make it water
                            world.setBlock(pos.offset(x, y, z), state("swamp_water"));
                        }

                        //pots
                        if ((Math.abs(x) != length || Math.abs(z) != width) && y == -2) {
                            if (random.nextInt(3) == 0) {
                                setLootPot(world, random, pos.offset(x, y, z));
                            }
                        }
                    }
                }
            }
        }

        return true;
    }

    //generate a large ring of pillars with a small shrine. Spawner?
    private boolean structureShrine(StructurePlacement world, RandomSource random, BlockPos pos) {
        int basepillar = 5;

        if (!checkValidSpace(world, pos.getX(), pos.getY(), pos.getZ(), 10, basepillar + 5, 10))
            return false;

        //make floor
        for (int fx = -4; fx <= 4; fx++) {
            for (int fz = -4; fz <= 4; fz++) {
                if (random.nextBoolean()) {
                    world.setBlock(pos.offset(fx, 0, fz), getTileGrade(random));
                }
            }
        }

        //make pillar ring
        //n
        buildPillar3(world, random, pos.offset(-2 , 0, -5), random.nextInt(4) + basepillar);
        buildPillar3(world, random, pos.offset(0, 0, -5), random.nextInt(4) + basepillar);
        buildPillar3(world, random, pos.offset(2, 0, -5), random.nextInt(4) + basepillar);
        //e
        buildPillar3(world, random, pos.offset(-5, 0, -2), random.nextInt(4) + basepillar);
        buildPillar3(world, random, pos.offset(-5, 0, 0), random.nextInt(4) + basepillar);
        buildPillar3(world, random, pos.offset(-5, 0, 2), random.nextInt(4) + basepillar);
        //s
        buildPillar3(world, random, pos.offset(-2 , 0, 5), random.nextInt(4) + basepillar);
        buildPillar3(world, random, pos.offset(0, 0, 5), random.nextInt(4) + basepillar);
        buildPillar3(world, random, pos.offset(2, 0, 5), random.nextInt(4) + basepillar);
        //w
        buildPillar3(world, random, pos.offset(5, 0, -2), random.nextInt(4) + basepillar);
        buildPillar3(world, random, pos.offset(5, 0, 0), random.nextInt(4) + basepillar);
        buildPillar3(world, random, pos.offset(5, 0, 2), random.nextInt(4) + basepillar);
        //corners
        buildPillar3(world, random, pos.offset(-4, 0, -4), random.nextInt(4) + basepillar);
        buildPillar3(world, random, pos.offset(4, 0, -4), random.nextInt(4) + basepillar);
        buildPillar3(world, random, pos.offset(-4, 0, 4), random.nextInt(4) + basepillar);
        buildPillar3(world, random, pos.offset(4, 0, 4), random.nextInt(4) + basepillar);

        //shrine
        for (int sx = -2; sx <= 2; sx++) {
            for (int sz = -2; sz <= 2; sz++) {
                for (int sy = 1; sy <= 5; sy++) {
                    if ((Math.abs(sx) != 2 || Math.abs(sz) != 2) && sy == 1) {
                        world.setBlock(pos.offset(sx, sy, sz), getTileGrade(random));
                    }

                    if ((Math.abs(sx) == 2 && Math.abs(sz) == 2) && sy <= 3) {
                        world.setBlock(pos.offset(sx, sy, sz), getBrickGrade(random));
                    }

                    if (!(Math.abs(sx) == 2 && Math.abs(sz) == 2) && sy == 4) {
                        if (Math.abs(sx) == 2 || Math.abs(sz) == 2) {
                            world.setBlock(pos.offset(sx, sy, sz), getBrickGrade(random));
                        }
                    }

                    if (((Math.abs(sx) == 2 && Math.abs(sz) == 0) || (Math.abs(sx) == 0 && Math.abs(sz) == 2)) && sy == 5) {
                        world.setBlock(pos.offset(sx, sy, sz), getBrickGrade(random));
                    }

                    if (sx == 0 && sz == 0 && sy == 2) {
                        BlockPos spawnerpos = pos.offset(sx, sy, sz);
                        world.setBlock(spawnerpos, state("mob_spawner"));
                        random.nextInt(3);
                    }
                }
            }
        }

        return true;
    }

    private void buildPillar3(StructurePlacement world, RandomSource rand, BlockPos pos, int height) {
        for (int y = 0; y <= height; y++) {
            world.setBlock(pos.offset(0, y, 0), getBrickGrade(rand));
        }
        if (rand.nextInt(4) == 0) {
            setLootPot(world, rand, pos.offset(0, height + 1, 0));
        }
    }


    private boolean checkValidSpace(StructurePlacement world, int posX, int posY, int posZ, int width, int height, int depth) {
        int x = width / 2;
        int z = depth / 2;

        //Check the area for suitable placement.
        BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();
        for (int mx = posX - x; mx <= posX + x; mx++) {
            for (int mz = posZ - z; mz <= posZ + z; mz++) {
                for (int my = posY; my <= posY + height; my++) {
                    mutable.set(mx, my, mz);
                    if (my <= posY + 1) {
                        if (!world.isFullBlock(mutable.below())) {
                            return false;
                        }
                    } else {
                        if (!world.isAirBlock(mutable) && !isReplaceable(world.getBlockState(mutable))) {
                            return false;
                        }
                    }
                }
            }
        }

        return true;
    }

    //degrades Cragrock Bricks
    private BlockState getBrickGrade(RandomSource rand) {
        switch (rand.nextInt(3)) {
            case 0:
                return cragrockBrick;
            case 1:
                return cragrockBrickCracked;
            case 2:
                return cragrockBrickMossy;
        }
        return cragrockBrick;
    }

    //degrades Cragrock Tiles
    private BlockState getTileGrade(RandomSource rand) {
        switch (rand.nextInt(3)) {
            case 0:
                return cragrockTile;
            case 1:
                return cragrockTileCracked;
            case 2:
                return cragrockTileMossy;
        }
        return cragrockTile;
    }

    private void setLootPot(StructurePlacement world, RandomSource random, BlockPos pos) {
        if (SurfaceType.WATER.matches(world.getBlockState(pos))) {
            if (random.nextInt(4) == 0) {
                world.setBlock(pos, state("pearl_block"));
                return;
            }
            placeVessel(world, random, pos, "mud_loot_pot", "cave_pot");
        } else {
            placeVessel(world, random, pos, "loot_pot", "cave_pot");
        }
    }

    private void setMudLootPot(StructurePlacement world, RandomSource random, BlockPos pos) {
        placeVessel(world, random, pos, "mud_loot_pot", "underwater_ruins_pot");
    }

    private void placeVessel(StructurePlacement world, RandomSource random, BlockPos pos, String block, String table) {
        var state = vessel(block, Direction.NORTH, random.nextInt(3));
        world.setLoot(pos, state, loot(table), random.nextLong());
    }
}

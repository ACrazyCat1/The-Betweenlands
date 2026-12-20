package thebetweenlands.common.world.gen.feature.structure;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.block.Blocks;

final class WorldGenSludgeWormLightTower extends WorldGenHelper {
    static final int CLEARING_RANGE = 45;
    static final int CLEARING_Y = 125;
    static final int CENTER_OFFSET = 12;

    @Override
    protected boolean generate(StructurePlacement world, RandomSource rand, BlockPos pos) {
        var center = pos.below().offset(CENTER_OFFSET, 0, CENTER_OFFSET);
        var originBlock = state("mud_tower_beam_origin").getBlock();
        for (var nearby : BlockPos.betweenClosed(center.offset(-31, 21, -31), center.offset(31, 21, 31))) {
            if (world.getBlockState(nearby).is(originBlock)) return false;
        }
        generateTower(world, rand, center, new LightTowerBuildParts(RandomSource.create(rand.nextLong())));
        return true;
    }

    private void generateTower(StructurePlacement world, RandomSource rand, BlockPos pos, LightTowerBuildParts lightTowerBuild) {
        var blockHelper = lightTowerBuild.blockHelper;
        int x = pos.getX();
        int y = pos.getY();
        int z = pos.getZ();

        int height = 16;
        int radius = 9;
        int radiusMud = 15;
        int level1 = 0;
        int level2 = 8;
        int level3 = 16;

        for (int yy = y + 1; y + 1 + height >= yy; yy++) {
            for (int i = radiusMud * -1; i <= radiusMud; ++i) {
                for (int j = radiusMud * -1; j <= radiusMud; ++j) {
                    world.setBlock(new BlockPos(x + i, yy, z + j), Blocks.AIR.defaultBlockState());
                }
            }
        }

        for (int i = radiusMud * -1; i <= radiusMud; ++i) {
            for (int j = radiusMud * -1; j <= radiusMud; ++j) {
                double dSq = i * i + j * j;
                if (Math.round(Math.sqrt(dSq)) == radiusMud -1)
                    world.setBlock(new BlockPos(x + i, y, z + j), blockHelper.getMudBricksForLevel(rand, 0, 1));
                if (Math.round(Math.sqrt(dSq)) == radiusMud)
                    world.setBlock(new BlockPos(x + i, y, z + j), rand.nextInt(3) == 0 ? blockHelper.getMudSlabsForLevel(rand, 0, SlabType.BOTTOM) : blockHelper.getMudBricksForLevel(rand, 0, 1));
            }
        }

        for (int yy = y; y + height >= yy; yy++) {
            for (int i = radius * -1; i <= radius; ++i) {
                for (int j = radius * -1; j <= radius; ++j) {
                    double dSq = i * i + j * j;

                    if (Math.round(Math.sqrt(dSq)) == radius && yy - y < level2)
                        world.setBlock(new BlockPos(x + i, yy, z + j), blockHelper.PITSTONE_BRICKS);

                    if (Math.round(Math.sqrt(dSq)) == radius && yy - y > level2 && yy - y < level3) {
                        if(yy == y + level2 + 1)
                            world.setBlock(new BlockPos(x + i, yy, z + j), blockHelper.getMudBricksForLevel(rand, 0, 2));
                        else if(yy == y + level2 + 6)
                            world.setBlock(new BlockPos(x + i, yy, z + j), blockHelper.getMudBricksForLevel(rand, 0, 3));
                        else
                            world.setBlock(new BlockPos(x + i, yy, z + j), blockHelper.getMudBricksForLevel(rand, 0, 1));
                    }

                    if (yy == y + level1)
                        if (Math.round(Math.sqrt(dSq)) <= radius - 8)
                            world.setBlock(new BlockPos(x + i, yy, z + j), blockHelper.PITSTONE_TILES);

                    if (yy == y + level2) {
                        if (Math.round(Math.sqrt(dSq)) == radius - 8)
                            world.setBlock(new BlockPos(x + i, yy, z + j), blockHelper.PITSTONE_TILES);
                        if (Math.round(Math.sqrt(dSq)) == radius)
                            world.setBlock(new BlockPos(x + i, yy, z + j), blockHelper.getRandomBeam(Direction.SOUTH, rand, 0, 0, false));
                    }

                    if (yy == y + level3)
                        if (Math.round(Math.sqrt(dSq)) == radius)
                            world.setBlock(new BlockPos(x + i, yy, z + j), blockHelper.getRandomBeam(Direction.SOUTH, rand, 0, 0, false));
                }
            }
        }

        lightTowerBuild.addTowerFloor(world, pos, Direction.SOUTH, rand, level1, 0);
        lightTowerBuild.addTowerFloor(world, pos, Direction.EAST, rand, level1, 0);
        lightTowerBuild.addTowerFloor(world, pos, Direction.NORTH, rand, level1, 0);
        lightTowerBuild.addTowerFloor(world, pos, Direction.WEST, rand, level1, 0);

        lightTowerBuild.addTowerFloor(world, pos, Direction.SOUTH, rand, level2, 0);
        lightTowerBuild.addTowerFloor(world, pos, Direction.EAST, rand, level2, 0);
        lightTowerBuild.addTowerFloor(world, pos, Direction.NORTH, rand, level2, 0);
        lightTowerBuild.addTowerFloor(world, pos, Direction.WEST, rand, level2, 0);

        lightTowerBuild.addTowerFloor(world, pos, Direction.SOUTH, rand, level3, 0);
        lightTowerBuild.addTowerFloor(world, pos, Direction.EAST, rand, level3, 0);
        lightTowerBuild.addTowerFloor(world, pos, Direction.NORTH, rand, level3, 0);
        lightTowerBuild.addTowerFloor(world, pos, Direction.WEST, rand, level3, 0);

        lightTowerBuild.addTowerDoorways(world, pos, Direction.SOUTH, rand, level1, 0);
        lightTowerBuild.addTowerDoorways(world, pos, Direction.SOUTH, rand, level2, 0);
        lightTowerBuild.addTowerDoorways(world, pos, Direction.EAST, rand, level1, 0);
        lightTowerBuild.addTowerDoorways(world, pos, Direction.EAST, rand, level2, 0);
        lightTowerBuild.addTowerDoorways(world, pos, Direction.NORTH, rand, level1, 0);
        lightTowerBuild.addTowerDoorways(world, pos, Direction.NORTH, rand, level2, 0);
        lightTowerBuild.addTowerDoorways(world, pos, Direction.WEST, rand, level1, 0);
        lightTowerBuild.addTowerDoorways(world, pos, Direction.WEST, rand, level2, 0);

        lightTowerBuild.buildsSpiralStairPart(world, pos, Direction.SOUTH, rand, level1, 0, false);
        lightTowerBuild.buildsSpiralStairPart(world, pos, Direction.EAST, rand, level2, 0, false);
        lightTowerBuild.buildsSpiralStairPart(world, pos, Direction.NORTH, rand, level3, 0, true);
        lightTowerBuild.buildsSpiralStairPart(world, pos, Direction.EAST, rand, level1, 0, false);
        lightTowerBuild.buildsSpiralStairPart(world, pos, Direction.NORTH, rand, level2, 0, false);
        lightTowerBuild.buildsSpiralStairPart(world, pos, Direction.WEST, rand, level3, 0, true);
        lightTowerBuild.buildsSpiralStairPart(world, pos, Direction.NORTH, rand, level1, 0, false);
        lightTowerBuild.buildsSpiralStairPart(world, pos, Direction.WEST, rand, level2, 0, false);
        lightTowerBuild.buildsSpiralStairPart(world, pos, Direction.SOUTH, rand, level3, 0, true);
        lightTowerBuild.buildsSpiralStairPart(world, pos, Direction.WEST, rand, level1, 0, false);
        lightTowerBuild.buildsSpiralStairPart(world, pos, Direction.SOUTH, rand, level2, 0, false);
        lightTowerBuild.buildsSpiralStairPart(world, pos, Direction.EAST, rand, level3, 0, true);

        lightTowerBuild.addLightBeams(world, pos, Direction.SOUTH, rand, level1, 0);
        lightTowerBuild.addLightBeams(world, pos, Direction.SOUTH, rand, level2, 0);
        lightTowerBuild.addLightBeams(world, pos, Direction.SOUTH, rand, level3, 0);

        lightTowerBuild.buildsMazeGate(world, pos.offset(12, 0, 10), Direction.WEST, rand, level1, 0);
    }
}

package thebetweenlands.common.world.gen.feature.structure;
import java.util.ArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.block.plant.BetweenlandsPlantBlock;

final class WorldGenSmallRuins extends WorldGenHelper {

    private static final BlockState ANGRY_BETWEENSTONE = state("angry_betweenstone");
    private static final BlockState BETWEENSTONE_TILES = state("betweenstone_tiles");
    private static final BlockState BETWEENSTONE_BRICKS = state("betweenstone_bricks");
    private static final BlockState BETWEENSTONE_BRICK_STAIRS = state("betweenstone_brick_stairs");
    private static final BlockState BETWEENSTONE_BRICK_SLAB = state("betweenstone_brick_slab");
    private static final BlockState BETWEENSTONE_BRICK_SLAB_UPSIDE_DOWN = topSlab(BETWEENSTONE_BRICK_SLAB);
    private static final BlockState CHISELED_BETWEENSTONE = state("betweenstone_chiseled");
    private static final BlockState BETWEENSTONE_PILLAR = state("betweenstone_pillar");
    private static final BlockState SMOOTH_BETWEENSTONE_WALL = state("smooth_betweenstone_wall");
    private static final BlockState WEEDWOOD_LOG = state("log_weedwood");
    private static final BlockState WEEDWOOD_PLANK_STAIRS = state("weedwood_plank_stairs");
    private static final BlockState WEEDWOOD_PLANK_SLAB = state("weedwood_plank_slab");
    private static final BlockState WEEDWOOD_PLANK_SLAB_UPSIDE_DOWN = topSlab(WEEDWOOD_PLANK_SLAB);
    private static final BlockState BETWEENSTONE_BRICK_WALL = state("betweenstone_brick_wall");
    private static final BlockState WEEDWOOD_FENCE = state("weedwood_plank_fence");
    private static final BlockState ROPE = state("rope");

    @Override
    protected boolean isReplaceable(BlockState state) {
        return super.isReplaceable(state) || state.getBlock() instanceof BetweenlandsPlantBlock;
    }

    @Override
    protected boolean generate(StructurePlacement world, RandomSource random, BlockPos origin) {
        var sites = new ArrayList<RuinLocation>();
        for (int attempt = 0; attempt <= 40; attempt++) {
            int x = origin.getX() + random.nextInt(16) - 8;
            int z = origin.getZ() + random.nextInt(16) - 8;
            int y = origin.getY() + random.nextInt(8) - 3;
            int layout = random.nextInt(50) == 0 ? 6 : random.nextInt(6);
            long seed = random.nextLong();
            var site = new RuinLocation(x, y, z, layout, seed);
            if (layout(world, site, false)) sites.add(site);
        }
        if (sites.size() < 3) return false;
        int placed = 0;
        for (var site : sites) {
            if (layout(world, site, true)) placed++;
        }
        return placed >= 3;
    }

    private boolean layout(StructurePlacement world, RuinLocation site, boolean build) {
        var random = RandomSource.create(site.seed());
        int x = site.x();
        int y = site.y();
        int z = site.z();
        return switch (site.layout()) {
            case 0 -> structure1(world, random, x, y, z, build);
            case 1 -> structure2(world, random, x, y, z, build);
            case 2 -> structure3(world, random, x, y, z, build);
            case 3 -> structure4(world, random, x, y, z, build);
            case 4 -> structure5(world, random, x, y, z, build);
            case 5 -> structure6(world, random, x, y, z, build);
            case 6 -> structure7(world, random, x, y, z, build);
            default -> throw new IllegalArgumentException("Unknown ruin layout " + site.layout());
        };
    }

    private boolean structure1(StructurePlacement world, RandomSource random, int x, int y, int z, boolean doGen) {
        int height = 9 + random.nextInt(2);
        width = 8;
        depth = 1;
        int direction = random.nextInt(4);
        if (rotatedCubeCantReplace(world, x, y, z, 0, 0, 0, width, height, depth, direction))
            return false;
        if (!rotatedCubeMatches(world, x, y, z, 2, -1, 0, 1, 1, 1, direction, SurfaceType.MIXED_GROUND) || !rotatedCubeMatches(world, x, y, z, 6, -1, 0, 1, 1, 1, direction, SurfaceType.MIXED_GROUND))
            return false;

        if (doGen) {

            rotatedCubeVolume(world, x, y, z, 2, 0, 0, BETWEENSTONE_TILES, 1, height - 5, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 0, 0, BETWEENSTONE_TILES, 1, height - 5, 1, direction);

            rotatedCubeVolume(world, x, y, z, 2, height - 5, 0, BETWEENSTONE_BRICKS, 1, 2, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, height - 5, 0, BETWEENSTONE_BRICKS, 1, 4, 1, direction);
            rotatedCubeVolume(world, x, y, z, 1, height - 5, 0, getStateFromRotation(0, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);

            rotatedCubeVolume(world, x, y, z, 0, height - 4, 0, BETWEENSTONE_BRICK_SLAB, 2, 1, 1, direction);

            rotatedCubeVolume(world, x, y, z, 2, height - 3, 0, getStateFromRotation(0, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 3, height - 3, 0, getStateFromRotation(2, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 4, height - 3, 0, BETWEENSTONE_BRICK_SLAB_UPSIDE_DOWN, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 5, height - 3, 0, getStateFromRotation(0, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);

            rotatedCubeVolume(world, x, y, z, 3, height - 2, 0, BETWEENSTONE_BRICK_SLAB, 3, 1, 1, direction);

            rotatedCubeVolume(world, x, y, z, 6, height - 1, 0, getStateFromRotation(0, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 7, height - 1, 0, getStateFromRotation(2, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedLootPot(world, random, x, y, z, 4, height - 2, 0, direction, 5, loot("marsh_ruins_pot"));
        }
        return true;
    }

    private boolean structure2(StructurePlacement world, RandomSource random, int x, int y, int z, boolean doGen) {
        int height = 13 + random.nextInt(2);
        width = 7;
        depth = 1;
        int direction = random.nextInt(4);
        if (rotatedCubeCantReplace(world, x, y, z, 0, 0, 0, width, height, depth, direction))
            return false;
        if (!rotatedCubeMatches(world, x, y, z, 2, -1, 0, 1, 1, 1, direction, SurfaceType.MIXED_GROUND) || !rotatedCubeMatches(world, x, y, z, 6, -1, 0, 1, 1, 1, direction, SurfaceType.MIXED_GROUND))
            return false;

        if (doGen) {

            rotatedCubeVolume(world, x, y, z, 2, 0, 0, BETWEENSTONE_TILES, 1, height - 9, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 0, 0, BETWEENSTONE_TILES, 1, height - 9, 1, direction);

            rotatedCubeVolume(world, x, y, z, 2, height - 9, 0, BETWEENSTONE_BRICKS, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, height - 9, 0, BETWEENSTONE_BRICKS, 1, 1, 1, direction);

            rotatedCubeVolume(world, x, y, z, 2, height - 8, 0, CHISELED_BETWEENSTONE, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, height - 8, 0, CHISELED_BETWEENSTONE, 1, 1, 1, direction);

            rotatedCubeVolume(world, x, y, z, 2, height - 7, 0, BETWEENSTONE_BRICKS, 1, 5, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, height - 7, 0, BETWEENSTONE_BRICKS, 1, 1, 1, direction);

            rotatedCubeVolume(world, x, y, z, 3, height - 6, 0, getStateFromRotation(2, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 4, height - 6, 0, BETWEENSTONE_BRICK_SLAB_UPSIDE_DOWN, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 5, height - 6, 0, getStateFromRotation(0, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, height - 6, 0, getStateFromRotation(2, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);

            rotatedCubeVolume(world, x, y, z, 3, height - 5, 0, BETWEENSTONE_BRICK_SLAB, 3, 1, 1, direction);

            rotatedCubeVolume(world, x, y, z, 2, height - 2, 0, getStateFromRotation(2, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 1, height - 2, 0, getStateFromRotation(0, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);

            rotatedCubeVolume(world, x, y, z, 0, height - 1, 0, BETWEENSTONE_BRICK_SLAB, 2, 1, 1, direction);

            if (random.nextInt(5) == 0) {
                rotatedCubeVolume(world, x, y, z, 0, height - 1, 0, BETWEENSTONE_BRICKS, 1, 1, 1, direction);
                rotatedLootPot(world, random, x, y, z, 0, height, 0, direction, 1, loot("marsh_ruins_pot"));
            }
        }
        return true;
    }

    private boolean structure3(StructurePlacement world, RandomSource random, int x, int y, int z, boolean doGen) {
        width = 7;
        depth = 5;
        int direction = random.nextInt(4);
        if (rotatedCubeCantReplace(world, x, y, z, 0, 0, 0, width, 7, depth, direction))
            return false;
        if (!rotatedCubeMatches(world, x, y, z, 2, -1, 0, 1, 1, 1, direction, SurfaceType.MIXED_GROUND) || !rotatedCubeMatches(world, x, y, z, 6, -1, 0, 1, 1, 1, direction, SurfaceType.MIXED_GROUND) || !rotatedCubeMatches(world, x, y, z, 2, -1, 4, 1, 1, 1, direction, SurfaceType.MIXED_GROUND) || !rotatedCubeMatches(world, x, y, z, 6, -1, 4, 1, 1, 1, direction, SurfaceType.MIXED_GROUND))
            return false;

        if (doGen) {

            rotatedCubeVolume(world, x, y, z, 2, 0, 0, BETWEENSTONE_TILES, 1, 4, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 0, 0, BETWEENSTONE_TILES, 1, 4, 1, direction);
            rotatedCubeVolume(world, x, y, z, 2, 0, 4, BETWEENSTONE_TILES, 1, 4, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 0, 4, BETWEENSTONE_TILES, 1, 4, 1, direction);

            rotatedCubeVolume(world, x, y, z, 1, 4, 0, getStateFromRotation(0, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 1, 4, 4, getStateFromRotation(0, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 2, 4, 0, BETWEENSTONE_BRICKS, 1, 2, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 4, 0, BETWEENSTONE_BRICKS, 1, 2, 1, direction);
            rotatedCubeVolume(world, x, y, z, 2, 4, 4, BETWEENSTONE_BRICKS, 1, 2, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 4, 4, BETWEENSTONE_BRICKS, 1, 2, 1, direction);

            rotatedCubeVolume(world, x, y, z, 0, 5, 0, BETWEENSTONE_BRICK_SLAB, 2, 1, 1, direction);

            rotatedCubeVolume(world, x, y, z, 3, 5, 0, getStateFromRotation(2, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 3, 5, 4, getStateFromRotation(2, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 5, 5, 0, getStateFromRotation(0, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 5, 5, 4, getStateFromRotation(0, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 2, 5, 1, getStateFromRotation(1, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 5, 1, getStateFromRotation(1, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 2, 5, 3, getStateFromRotation(3, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 5, 3, getStateFromRotation(3, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);

            rotatedCubeVolume(world, x, y, z, 3, 6, 0, BETWEENSTONE_BRICK_SLAB, 3, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 3, 6, 4, BETWEENSTONE_BRICK_SLAB, 3, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 2, 6, 1, BETWEENSTONE_BRICK_SLAB, 1, 1, 3, direction);
            rotatedCubeVolume(world, x, y, z, 6, 6, 1, BETWEENSTONE_BRICK_SLAB, 1, 1, 3, direction);
            rotatedLootPot(world, random, x, y, z, 2, 6, 0, direction, 5, loot("marsh_ruins_pot"));
            rotatedLootPot(world, random, x, y, z, 6, 6, 0, direction, 5, loot("marsh_ruins_pot"));
            rotatedLootPot(world, random, x, y, z, 2, 6, 4, direction, 5, loot("marsh_ruins_pot"));
            rotatedLootPot(world, random, x, y, z, 6, 6, 4, direction, 5, loot("marsh_ruins_pot"));
        }
        return true;
    }

    //TODO switch this to the new system at some point....
    private boolean structure4(StructurePlacement world, RandomSource random, int x, int y, int z, boolean doGen) {
        int height = 9 + random.nextInt(2);
        int width = 6;
        for (int zz = z; zz < z + width; zz++)
            for (int yy = y; yy < y + height; yy++)
                for (int xx = x; xx > x - width; xx--)
                    if (!world.isBlockLoaded(new BlockPos(xx, yy, zz)) || !(world.getBlockState(new BlockPos(xx, yy, zz)).getBlock() == Blocks.AIR || (world.getBlockState(new BlockPos(xx, yy, zz)).is(state("swamp_water").getBlock()) && yy < y + height - 2)))
                        return false;

        if (!SurfaceType.MIXED_GROUND.matches(world.getBlockState(new BlockPos(x - width, y - 1, z + 1))) || !SurfaceType.MIXED_GROUND.matches(world.getBlockState(new BlockPos(x - width, y - 1, z + width - 1))) || !SurfaceType.MIXED_GROUND.matches(world.getBlockState(new BlockPos(x - 1, y - 1, z + width))) || !SurfaceType.MIXED_GROUND.matches(world.getBlockState(new BlockPos(x - 1, y - 1, z + width))))
            return false;
        if (doGen) {


            for (int yy = y; yy < y + height; yy++) {
                if (yy <= y + height - 5) {
                    if (yy == y)
                        world.setBlock(new BlockPos(x - width, yy, z + 1), BETWEENSTONE_TILES);
                    else
                        world.setBlock(new BlockPos(x - width, yy, z + 1), BETWEENSTONE_BRICK_WALL);
                    world.setBlock(new BlockPos(x - width + 1, yy, z + 1), BETWEENSTONE_TILES);
                } else if (yy == y + height - 4) {
                    world.setBlock(new BlockPos(x - width, yy, z + 1), BETWEENSTONE_BRICK_WALL);
                    world.setBlock(new BlockPos(x - width + 1, yy, z + 1), BETWEENSTONE_BRICKS);
                } else if (yy == y + height - 3) {
                    world.setBlock(new BlockPos(x - width + 1, yy, z + 1), getStateFromRotation(3, 0, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR));
                    world.setBlock(new BlockPos(x - width + 1, yy, z + 2), getStateFromRotation(1, 0, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR));
                    world.setBlock(new BlockPos(x - width + 1, yy + 1, z + 2), BETWEENSTONE_BRICK_SLAB);
                    int zz;
                    for (zz = z + 3; zz <= z + width - 3; zz++) {
                        world.setBlock(new BlockPos(x - width + 1, yy + 1, zz), BETWEENSTONE_BRICK_SLAB);
                        world.setBlock(new BlockPos(x - width + 1, yy, zz), BETWEENSTONE_BRICK_SLAB_UPSIDE_DOWN);
                    }
                    world.setBlock(new BlockPos(x - width + 1, yy, zz), getStateFromRotation(3, 0, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR));
                    world.setBlock(new BlockPos(x - width + 1, yy + 1, zz), BETWEENSTONE_BRICK_SLAB);
                }
            }

            for (int yy = y; yy < y + height; yy++) {
                if (yy <= y + height - 5) {
                    if (yy == y) {
                        world.setBlock(new BlockPos(x - width, yy, z + width - 1), BETWEENSTONE_TILES);
                        world.setBlock(new BlockPos(x - width + 1, yy, z + width), BETWEENSTONE_TILES);
                    } else {
                        world.setBlock(new BlockPos(x - width, yy, z + width - 1), BETWEENSTONE_BRICK_WALL);
                        world.setBlock(new BlockPos(x - width + 1, yy, z + width), BETWEENSTONE_BRICK_WALL);
                    }
                    world.setBlock(new BlockPos(x - width + 1, yy, z + width - 1), BETWEENSTONE_TILES);
                } else if (yy <= y + height - 2) {
                    if (yy == y + height - 4) {
                        world.setBlock(new BlockPos(x - width, yy, z + width - 1), BETWEENSTONE_BRICK_WALL);
                        world.setBlock(new BlockPos(x - width + 1, yy, z + width), BETWEENSTONE_BRICK_WALL);
                    }
                    world.setBlock(new BlockPos(x - width + 1, yy, z + width - 1), BETWEENSTONE_BRICKS);
                } else if (yy <= y + height - 1) {

                    world.setBlock(new BlockPos(x - width + 1, yy, z + width - 1), BETWEENSTONE_BRICK_STAIRS);
                    world.setBlock(new BlockPos(x - width + 2, yy, z + width - 1), getStateFromRotation(2, 0, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR));
                    world.setBlock(new BlockPos(x - width + 2, yy + 1, z + width - 1), BETWEENSTONE_BRICK_SLAB);
                    int xx;
                    for (xx = x - width + 3; xx <= x - 3; xx++) {
                        world.setBlock(new BlockPos(xx, yy, z + width - 1), BETWEENSTONE_BRICK_SLAB_UPSIDE_DOWN);
                        if (random.nextInt(8) == 0) {
                            generateLoot(world, random, xx, yy + 1, z + width - 1);
                        } else
                            world.setBlock(new BlockPos(xx, yy + 1, z + width - 1), BETWEENSTONE_BRICK_SLAB);
                    }

                    world.setBlock(new BlockPos(xx, yy, z + width - 1), getStateFromRotation(0, 0, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR));
                    world.setBlock(new BlockPos(xx, yy + 1, z + width - 1), BETWEENSTONE_BRICK_SLAB);
                }
            }

            for (int yy = y; yy < y + height; yy++) {
                if (yy <= y + height - 5) {
                    if (yy == y) {
                        world.setBlock(new BlockPos(x - 1, yy, z + width), BETWEENSTONE_TILES);
                    } else {
                        world.setBlock(new BlockPos(x - 1, yy, z + width), BETWEENSTONE_BRICK_WALL);
                    }
                    world.setBlock(new BlockPos(x - 1, yy, z + width - 1), BETWEENSTONE_TILES);
                } else if (yy <= y + height - 2) {
                    if (yy == y + height - 4) {
                        world.setBlock(new BlockPos(x - 1, yy, z + width), BETWEENSTONE_BRICK_WALL);
                    }
                    if (yy == y + height - 3) {
                        world.setBlock(new BlockPos(x, yy, z + width - 1), getStateFromRotation(2, 0, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR));
                    }
                    world.setBlock(new BlockPos(x - 1, yy, z + width - 1), BETWEENSTONE_BRICKS);
                } else if (yy == y + height - 1) {
                    world.setBlock(new BlockPos(x - 1, yy, z + width - 1), getStateFromRotation(2, 0, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR));
                }
            }
        }
        return true;
    }

    private boolean structure5(StructurePlacement world, RandomSource random, int x, int y, int z, boolean doGen) {
        int height = 5 + random.nextInt(2);
        width = 1;
        depth = 1;
        int direction = 0;
        if (rotatedCubeCantReplace(world, x, y, z, 0, 0, 0, width, height, depth, direction))
            return false;
        if (!rotatedCubeMatches(world, x, y, z, 0, -1, 0, 1, 1, 1, direction, SurfaceType.MIXED_GROUND))
            return false;

        if (doGen) {

            rotatedCubeVolume(world, x, y, z, 0, 0, 0, CHISELED_BETWEENSTONE, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 0, 1, 0, BETWEENSTONE_PILLAR, 1, height - 2, 1, direction);
            rotatedCubeVolume(world, x, y, z, 0, height - 1, 0, CHISELED_BETWEENSTONE, 1, 1, 1, direction);
            rotatedLootPot(world, random, x, y, z, 0, height, 0, direction, 5, loot("marsh_ruins_pot"));
        }
        return true;
    }

    private boolean structure6(StructurePlacement world, RandomSource random, int x, int y, int z, boolean doGen) {
        width = 5 + random.nextInt(2);
        depth = 1;
        int direction = random.nextInt(4);
        if (rotatedCubeCantReplace(world, x, y, z, 0, 0, 0, width, 1, depth, direction))
            return false;
        if (!rotatedCubeMatches(world, x, y, z, 0, -1, 0, 1, 1, 1, direction, SurfaceType.MIXED_GROUND) || !rotatedCubeMatches(world, x, y, z, width - 1, -1, 0, 1, 1, 1, direction, SurfaceType.MIXED_GROUND))
            return false;

        if (doGen) {

            rotatedCubeVolume(world, x, y, z, 0, 0, 0, CHISELED_BETWEENSTONE, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 1, 0, 0, getStateFromRotation(7, direction, BETWEENSTONE_PILLAR, EnumRotationSequence.PILLAR_SIDEWAYS), width - 2, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, width - 1, 0, 0, CHISELED_BETWEENSTONE, 1, 1, 1, direction);
            rotatedLootPot(world, random, x, y, z, 0, 1, 0, direction, 5, loot("marsh_ruins_pot"));
            rotatedLootPot(world, random, x, y, z, width - 1, 1, 0, direction, 5, loot("marsh_ruins_pot"));

        }
        return true;
    }

    private boolean structure7(StructurePlacement world, RandomSource random, int x, int y, int z, boolean doGen) {
        width = 12;
        depth = 12;
        int direction = random.nextInt(4);
        if (!rotatedCubeMatches(world, x, y, z, 0, -1, 0, width, 1, depth, direction, SurfaceType.MIXED_GROUND)) {
            y--;
            if (!rotatedCubeMatches(world, x, y, z, 0, -1, 0, width, 1, depth, direction, SurfaceType.MIXED_GROUND))
                return false;
        }

        if (rotatedCubeCantReplace(world, x, y, z, 2, 1, 2, width - 4, 13, depth - 4, direction))
            return false;

        if (doGen) {

            rotatedCubeVolume(world, x, y, z, 0, 0, 0, BETWEENSTONE_BRICKS, 1, 1, 4, direction);
            rotatedCubeVolume(world, x, y, z, 0, 1, 0, BETWEENSTONE_BRICKS, 1, 1, 3, direction);
            rotatedCubeVolume(world, x, y, z, 0, 1, 3, getStateFromRotation(3, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 0, 2, 0, getStateFromRotation(1, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 0, 2, 1, BETWEENSTONE_BRICKS, 1, 1, 2, direction);
            rotatedCubeVolume(world, x, y, z, 0, 2, 3, BETWEENSTONE_BRICK_SLAB, 1, 1, 1, direction);

            rotatedCubeVolume(world, x, y, z, 6, 0, 1, BETWEENSTONE_TILES, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 1, 1, SMOOTH_BETWEENSTONE_WALL, 1, 4, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 0, 1, BETWEENSTONE_TILES, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 1, 1, SMOOTH_BETWEENSTONE_WALL, 1, 4, 1, direction);

            rotatedCubeVolume(world, x, y, z, 6, 0, 2, BETWEENSTONE_TILES, 1, 4, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 4, 2, BETWEENSTONE_BRICKS, 1, 4, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 8, 2, getStateFromRotation(3, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 7, 0, 2, BETWEENSTONE_BRICKS, 1, 7, 1, direction);
            rotatedCubeVolume(world, x, y, z, 7, 7, 2, getStateFromRotation(2, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 8, 0, 2, BETWEENSTONE_BRICKS, 1, 2, 1, direction);
            rotatedCubeVolume(world, x, y, z, 8, 2, 2, getStateFromRotation(2, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 8, 3, 2, BETWEENSTONE_BRICKS, 1, 4, 1, direction);
            rotatedCubeVolume(world, x, y, z, 9, 0, 2, BETWEENSTONE_BRICKS, 1, 5, 1, direction);
            rotatedCubeVolume(world, x, y, z, 9, 5, 2, BETWEENSTONE_BRICK_SLAB, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 0, 2, BETWEENSTONE_TILES, 1, 4, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 4, 2, getStateFromRotation(1, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 11, 0, 2, BETWEENSTONE_TILES, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 11, 1, 2, SMOOTH_BETWEENSTONE_WALL, 1, 3, 1, direction);

            rotatedCubeVolume(world, x, y, z, 6, 5, 3, getStateFromRotation(1, direction, WEEDWOOD_PLANK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 8, 3, getStateFromRotation(1, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 9, 3, BETWEENSTONE_BRICK_SLAB, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 7, 5, 3, WEEDWOOD_PLANK_SLAB_UPSIDE_DOWN, 3, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 0, 3, BETWEENSTONE_BRICKS, 1, 6, 3, direction);
            rotatedCubeVolume(world, x, y, z, 10, 3, 3, getStateFromRotation(1, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 6, 3, BETWEENSTONE_BRICK_SLAB, 1, 1, 1, direction);

            rotatedCubeVolume(world, x, y, z, 6, 5, 4, WEEDWOOD_PLANK_SLAB_UPSIDE_DOWN, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 8, 4, BETWEENSTONE_BRICK_SLAB_UPSIDE_DOWN, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 9, 4, BETWEENSTONE_BRICK_SLAB, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 7, 3, 4, ROPE, 1, 2, 1, direction);
            rotatedCubeVolume(world, x, y, z, 7, 5, 4, getStateFromRotation(0, direction, WEEDWOOD_LOG, EnumRotationSequence.LOG_SIDEWAYS), 5, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 9, 4, 4, WEEDWOOD_FENCE, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 2, 4, CHISELED_BETWEENSTONE, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 6, 4, BETWEENSTONE_BRICKS, 1, 1, 1, direction);

            rotatedCubeVolume(world, x, y, z, 6, 5, 5, getStateFromRotation(3, direction, WEEDWOOD_PLANK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 8, 5, getStateFromRotation(3, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 9, 5, BETWEENSTONE_BRICK_SLAB, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 7, 5, 5, WEEDWOOD_PLANK_SLAB_UPSIDE_DOWN, 3, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 6, 5, getStateFromRotation(3, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);

            rotatedCubeVolume(world, x, y, z, 2, 0, 6, BETWEENSTONE_TILES, 1, 4, 1, direction);
            rotatedCubeVolume(world, x, y, z, 2, 4, 6, BETWEENSTONE_BRICKS, 1, 4, 1, direction);
            rotatedCubeVolume(world, x, y, z, 2, 8, 6, getStateFromRotation(0, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 3, 8, 6, getStateFromRotation(2, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 3, 9, 6, BETWEENSTONE_BRICK_SLAB, 3, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 4, 8, 6, BETWEENSTONE_BRICK_SLAB_UPSIDE_DOWN, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 5, 8, 6, getStateFromRotation(0, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 0, 6, BETWEENSTONE_TILES, 1, 4, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 4, 6, BETWEENSTONE_BRICKS, 1, 6, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 10, 6, getStateFromRotation(1, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 7, 5, 6, WEEDWOOD_PLANK_SLAB_UPSIDE_DOWN, 3, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 9, 0, 6, BETWEENSTONE_BRICKS, 1, 1, 1, direction);
            rotatedLootPot(world, random, x, y, z, 9, 1, 6, direction, 1, loot("marsh_ruins_pot"));
            rotatedCubeVolume(world, x, y, z, 10, 0, 6, BETWEENSTONE_TILES, 1, 4, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 4, 6, BETWEENSTONE_BRICKS, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 5, 6, getStateFromRotation(1, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 11, 0, 6, BETWEENSTONE_TILES, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 11, 1, 6, SMOOTH_BETWEENSTONE_WALL, 1, 4, 1, direction);

            rotatedCubeVolume(world, x, y, z, 6, 8, 7, getStateFromRotation(1, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 9, 7, BETWEENSTONE_BRICK_SLAB, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 7, 0, 7, BETWEENSTONE_BRICKS, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 8, 5, 7, WEEDWOOD_PLANK_SLAB_UPSIDE_DOWN, 2, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 0, 7, BETWEENSTONE_BRICKS, 1, 6, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 6, 7, BETWEENSTONE_BRICK_SLAB, 1, 1, 1, direction);

            rotatedCubeVolume(world, x, y, z, 5, 0, 8, BETWEENSTONE_BRICKS, 4, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 8, 8, BETWEENSTONE_BRICK_SLAB_UPSIDE_DOWN, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 9, 8, BETWEENSTONE_BRICK_SLAB, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 9, 4, 8, WEEDWOOD_FENCE, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 9, 5, 8, getStateFromRotation(0, direction, WEEDWOOD_LOG, EnumRotationSequence.LOG_SIDEWAYS), 3, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 0, 8, BETWEENSTONE_BRICKS, 1, 2, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 2, 8, CHISELED_BETWEENSTONE, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 3, 8, BETWEENSTONE_BRICKS, 1, 2, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 6, 8, BETWEENSTONE_BRICK_SLAB, 1, 1, 1, direction);

            rotatedCubeVolume(world, x, y, z, 3, 0, 9, BETWEENSTONE_BRICKS, 4, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 8, 9, getStateFromRotation(1, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 9, 9, BETWEENSTONE_BRICK_SLAB, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 7, 0, 9, ANGRY_BETWEENSTONE, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 8, 0, 9, BETWEENSTONE_BRICKS, 2, 1, 1, direction);
            rotatedLootPot(world, random, x, y, z, 9, 1, 9, direction, 1, loot("marsh_ruins_pot"));
            rotatedCubeVolume(world, x, y, z, 10, 0, 9, BETWEENSTONE_BRICKS, 1, 5, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 5, 9, getStateFromRotation(3, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 6, 9, BETWEENSTONE_BRICK_SLAB, 1, 1, 1, direction);

            rotatedCubeVolume(world, x, y, z, 2, 0, 10, BETWEENSTONE_TILES, 1, 4, 1, direction);
            rotatedCubeVolume(world, x, y, z, 2, 4, 10, getStateFromRotation(0, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 3, 0, 10, BETWEENSTONE_BRICKS, 7, 2, 1, direction);
            rotatedCubeVolume(world, x, y, z, 3, 2, 10, getStateFromRotation(2, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 4, 2, 10, BETWEENSTONE_BRICKS, 2, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 5, 3, 10, getStateFromRotation(0, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 5, 8, 10, getStateFromRotation(0, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 5, 9, 10, BETWEENSTONE_BRICK_SLAB, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 5, 11, 10, getStateFromRotation(0, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 4, 12, 10, BETWEENSTONE_BRICK_SLAB, 2, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 0, 10, BETWEENSTONE_TILES, 1, 4, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 4, 10, getStateFromRotation(3, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 5, 10, BETWEENSTONE_BRICKS, 1, 6, 1, direction);
            rotatedCubeVolume(world, x, y, z, 6, 11, 10, getStateFromRotation(2, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 7, 2, 10, getStateFromRotation(2, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 7, 6, 10, getStateFromRotation(2, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 7, 7, 10, BETWEENSTONE_BRICK_SLAB, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 8, 2, 10, BETWEENSTONE_BRICK_SLAB, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 8, 6, 10, BETWEENSTONE_BRICK_SLAB_UPSIDE_DOWN, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 8, 7, 10, BETWEENSTONE_BRICK_SLAB, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 9, 2, 10, BETWEENSTONE_BRICKS, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 9, 6, 10, getStateFromRotation(0, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 9, 7, 10, BETWEENSTONE_BRICK_SLAB, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 0, 10, BETWEENSTONE_TILES, 1, 4, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 4, 10, BETWEENSTONE_BRICKS, 1, 2, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 6, 10, getStateFromRotation(2, direction, BETWEENSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 11, 0, 10, BETWEENSTONE_TILES, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 11, 1, 10, SMOOTH_BETWEENSTONE_WALL, 1, 4, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 0, 11, BETWEENSTONE_TILES, 1, 1, 1, direction);
            rotatedCubeVolume(world, x, y, z, 10, 1, 11, SMOOTH_BETWEENSTONE_WALL, 1, 4, 1, direction);
        }
        return true;
    }

    private void generateLoot(StructurePlacement world, RandomSource random, int x, int y, int z) {
        var state = vessel("loot_pot", Direction.from2DDataValue(random.nextInt(4)), random.nextInt(3));
        world.setLoot(new BlockPos(x, y, z), state, loot("marsh_ruins_pot"), random.nextLong());
    }

    private record RuinLocation(int x, int y, int z, int layout, long seed) {}
}

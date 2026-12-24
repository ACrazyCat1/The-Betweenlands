package thebetweenlands.common.world.gen.feature.structure;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

final class WorldGenUndergroundRuins extends WorldGenHelper {
    public BlockState PITSTONE_TILES = state("pitstone_tiles");
    public BlockState PITSTONE_BRICKS = state("pitstone_bricks");
    public BlockState PITSTONE_PILLAR = state("pitstone_pillar");
    public BlockState PITSTONE_BRICK_WALL = state("pitstone_brick_wall");
    public BlockState PITSTONE_CHISELED = state("pitstone_pillar");
    public BlockState PITSTONE_BRICK_SLAB = state("pitstone_brick_slab");
    public BlockState PITSTONE_BRICK_SLAB_UPSIDE_DOWN = state("pitstone_brick_slab");
    public BlockState PITSTONE_BRICK_STAIRS = state("pitstone_brick_stairs");


    private boolean structure1(StructurePlacement world, RandomSource random, int x, int y, int z) {
        width = 7;
        depth = 6;
        int direction = random.nextInt(4);
        if (rotatedCubeCantReplace(world, x, y, z, 0, 0, 0, 1, 4, depth, direction)
                || rotatedCubeCantReplace(world, x, y, z, 6, 0, 0, 1, 4, depth, direction)
                || rotatedCubeCantReplace(world, x, y, z, 0, 0, 0, width, 4, 1, direction)
                || rotatedCubeCantReplace(world, x, y, z, 0, 0, 5, width, 4, 1, direction))
            return false;
        if (!makePitstoneSupport(world, x, y, z, 0, -1, 0, width, depth, direction, true))
            return false;


        makePitstoneSupport(world, x, y, z, 0, -1, 0, width, depth, direction, false);

        rotatedCubeVolume(world, x, y, z, 0, 0, 0, PITSTONE_TILES, 1, 1, 6, direction);
        rotatedCubeVolume(world, x, y, z, 6, 0, 0, PITSTONE_TILES, 1, 1, 6, direction);
        rotatedCubeVolume(world, x, y, z, 5, 0, 0, PITSTONE_TILES, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, 0, 0, PITSTONE_TILES, 2, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, 0, 5, PITSTONE_TILES, 5, 1, 1, direction);

        rotatedCubeVolume(world, x, y, z, 0, 1, 0, PITSTONE_BRICKS, 1, 1, 6, direction);
        rotatedCubeVolume(world, x, y, z, 1, 1, 5, PITSTONE_BRICKS, 5, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1 + random.nextInt(5), 1, 5, PITSTONE_CHISELED, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 6, 1, 0, PITSTONE_BRICKS, 1, 1, 6, direction);
        rotatedCubeVolume(world, x, y, z, 6, 1, 2 + random.nextInt(2), Blocks.AIR.defaultBlockState(), 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, 1, 0, PITSTONE_BRICKS, 1, 1, 1, direction);

        rotatedCubeVolume(world, x, y, z, 6, 2, 0, PITSTONE_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 0, 2, 5, PITSTONE_BRICKS, 7, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 2 + random.nextInt(4), 2, 5, Blocks.AIR.defaultBlockState(), 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 0, 2, 3, PITSTONE_BRICKS, 1, 1, 2, direction);
        rotatedCubeVolume(world, x, y, z, 0, 2, 0, PITSTONE_BRICKS, 1, 1, 1, direction);

        rotatedCubeVolume(world, x, y, z, 0, 3, 4, PITSTONE_BRICKS, 1, 1, 2, direction);

        rotatedLootPot(world, random, x, y, z, 1, 0, 1, direction, 3, loot("underground_ruins_pot"));
        rotatedLootPot(world, random, x, y, z, 5, 0, 1, direction, 3, loot("underground_ruins_pot"));
        rotatedLootPot(world, random, x, y, z, 1, 0, 4, direction, 3, loot("underground_ruins_pot"));
        rotatedLootPot(world, random, x, y, z, 5, 0, 4, direction, 3, loot("underground_ruins_pot"));
        return true;
    }

    private boolean structure2(StructurePlacement world, RandomSource random, int x, int y, int z) {
        width = 9;
        depth = 11;
        int direction = random.nextInt(4);
        int height = 6 + random.nextInt(2);
        if (rotatedCubeCantReplace(world, x, y, z, 4, height - 3, 0, 5, height - 3, depth, direction) || rotatedCubeCantReplace(world, x, y, z, 0, height - 3, 6, 4, height - 3, 5, direction))
            return false;
        if (!makePitstoneSupport(world, x, y, z, 0, -1, 6, 1, 1, direction, true)
                || !makePitstoneSupport(world, x, y, z, 0, -1, 10, 1, 1, direction, true)
                || !makePitstoneSupport(world, x, y, z, 4, -1, 6, 1, 1, direction, true)
                || !makePitstoneSupport(world, x, y, z, 4, -1, 10, 1, 1, direction, true)
                || !makePitstoneSupport(world, x, y, z, 4, -1, 2, 1, 1, direction, true)
                || !makePitstoneSupport(world, x, y, z, 8, -1, 6, 1, 1, direction, true)
                || !makePitstoneSupport(world, x, y, z, 8, -1, 10, 1, 1, direction, true)
                || !makePitstoneSupport(world, x, y, z, 8, -1, 2, 1, 1, direction, true))
            return false;


        makePitstoneSupport(world, x, y, z, 0, -1, 6, 1, 1, direction, false);
        makePitstoneSupport(world, x, y, z, 0, -1, 10, 1, 1, direction, false);
        makePitstoneSupport(world, x, y, z, 4, -1, 6, 1, 1, direction, false);
        makePitstoneSupport(world, x, y, z, 4, -1, 10, 1, 1, direction, false);
        makePitstoneSupport(world, x, y, z, 4, -1, 2, 1, 1, direction, false);
        makePitstoneSupport(world, x, y, z, 8, -1, 6, 1, 1, direction, false);
        makePitstoneSupport(world, x, y, z, 8, -1, 10, 1, 1, direction, false);
        makePitstoneSupport(world, x, y, z, 8, -1, 2, 1, 1, direction, false);

        rotatedCubeVolume(world, x, y, z, 0, 0, 6, PITSTONE_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 0, 0, 10, PITSTONE_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 4, 0, 6, PITSTONE_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 4, 0, 10, PITSTONE_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 4, 0, 2, PITSTONE_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 8, 0, 6, PITSTONE_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 8, 0, 10, PITSTONE_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 8, 0, 2, PITSTONE_BRICKS, 1, 1, 1, direction);

        rotatedCubeVolume(world, x, y, z, 0, 1, 6, PITSTONE_PILLAR, 1, 2 + random.nextInt(3), 1, direction);
        rotatedCubeVolume(world, x, y, z, 0, 1, 10, PITSTONE_PILLAR, 1, random.nextInt(3), 1, direction);
        rotatedCubeVolume(world, x, y, z, 4, 1, 6, PITSTONE_PILLAR, 1, height - 3, 1, direction);
        rotatedCubeVolume(world, x, y, z, 4, 1, 10, PITSTONE_PILLAR, 1, height - 3, 1, direction);
        rotatedCubeVolume(world, x, y, z, 4, 1, 2, PITSTONE_PILLAR, 1, height - 3, 1, direction);
        rotatedCubeVolume(world, x, y, z, 8, 1, 6, PITSTONE_PILLAR, 1, height - 3, 1, direction);
        rotatedCubeVolume(world, x, y, z, 8, 1, 10, PITSTONE_PILLAR, 1, height - 3, 1, direction);
        rotatedCubeVolume(world, x, y, z, 8, 1, 2, PITSTONE_PILLAR, 1, height - 3, 1, direction);

        rotatedCubeVolume(world, x, y, z, 1, height - 2, 10, PITSTONE_BRICKS, 8, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 2, height - 2, 9, PITSTONE_TILES, 6, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 3, height - 2, 8, PITSTONE_TILES, 5, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 2, height - 2, 7, PITSTONE_TILES, 6, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, height - 2, 6, PITSTONE_BRICKS, 4, 1, 1, direction);

        rotatedCubeVolume(world, x, y, z, 8, height - 2, 0, PITSTONE_BRICKS, 1, 1, 10, direction);
        rotatedCubeVolume(world, x, y, z, 7, height - 2, 1, PITSTONE_TILES, 1, 1, 6, direction);
        rotatedCubeVolume(world, x, y, z, 6, height - 2, 2, PITSTONE_TILES, 1, 1, 5, direction);
        rotatedCubeVolume(world, x, y, z, 5, height - 2, 3, PITSTONE_TILES, 1, 1, 4, direction);
        rotatedCubeVolume(world, x, y, z, 4, height - 2, 2, PITSTONE_BRICKS, 1, 1, 4, direction);

        rotatedCubeVolume(world, x, y, z, 8, height - 1, 10, PITSTONE_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 8, height - 1, 1, PITSTONE_BRICK_WALL, 1, 1, 9, direction);
        rotatedCubeVolume(world, x, y, z, 8, height - 1, 2 + random.nextInt(7), Blocks.AIR.defaultBlockState(), 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 4, height - 1, 2, PITSTONE_BRICK_WALL, 1, 1, 4, direction);
        rotatedCubeVolume(world, x, y, z, 4, height - 1, 3 + random.nextInt(2), Blocks.AIR.defaultBlockState(), 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 4, height - 1, 6, PITSTONE_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 2, height - 1, 10, PITSTONE_BRICK_WALL, 6, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 3 + random.nextInt(4), height - 1, 10, Blocks.AIR.defaultBlockState(), 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, height - 1, 6, PITSTONE_BRICK_WALL, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 3, height - 1, 6, PITSTONE_BRICK_WALL, 1, 1, 1, direction);
        if (random.nextBoolean())
            rotatedCubeVolume(world, x, y, z, 8, height, 10, PITSTONE_CHISELED, 1, 1, 1, direction);

        rotatedLootPot(world, random, x, y, z, 7, height - 1, 9, direction, 3, loot("underground_ruins_pot"));
        rotatedLootPot(world, random, x, y, z, 5, height - 1, 4, direction, 4, loot("underground_ruins_pot"));
        rotatedLootPot(world, random, x, y, z, 1, 0, 7, direction, 4, loot("underground_ruins_pot"));
        rotatedLootPot(world, random, x, y, z, 7, 0, 9, direction, 4, loot("underground_ruins_pot"));
        return true;
    }

    private boolean structure3(StructurePlacement world, RandomSource random, int x, int y, int z) {
        width = 6;
        depth = 6;
        int direction = 0;
        if (rotatedCubeCantReplace(world, x, y, z, 0, 0, 0, width, 7, depth, direction))
            return false;
        if (!makePitstoneSupport(world, x, y, z, 0, -1, 0, width, depth, direction, true))
            return false;


        makePitstoneSupport(world, x, y, z, 0, -1, 0, width, depth, direction, false);

        rotatedCubeVolume(world, x, y, z, 1, 0, 1, PITSTONE_TILES, 4, 1, 4, direction);
        rotatedCubeVolume(world, x, y, z, 0, 0, 0, PITSTONE_BRICKS, 1, 2, 1, direction);
        rotatedCubeVolume(world, x, y, z, 0, 0, 5, PITSTONE_BRICKS, 1, 2, 1, direction);
        rotatedCubeVolume(world, x, y, z, 5, 0, 0, PITSTONE_BRICKS, 1, 2, 1, direction);
        rotatedCubeVolume(world, x, y, z, 5, 0, 5, PITSTONE_BRICKS, 1, 2, 1, direction);

        rotatedCubeVolume(world, x, y, z, 1, 0, 0, getStateFromRotation(3, direction, PITSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 4, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 0, 0, 1, getStateFromRotation(0, direction, PITSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 4, direction);
        rotatedCubeVolume(world, x, y, z, 1, 0, 5, getStateFromRotation(1, direction, PITSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 4, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 5, 0, 1, getStateFromRotation(2, direction, PITSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 4, direction);

        rotatedCubeVolume(world, x, y, z, 0, 2, 0, PITSTONE_PILLAR, 1, 3, 1, direction);
        rotatedCubeVolume(world, x, y, z, 0, 2, 5, PITSTONE_PILLAR, 1, 3, 1, direction);
        rotatedCubeVolume(world, x, y, z, 5, 2, 0, PITSTONE_PILLAR, 1, 3, 1, direction);
        rotatedCubeVolume(world, x, y, z, 5, 2, 5, PITSTONE_PILLAR, 1, 3, 1, direction);

        rotatedCubeVolume(world, x, y, z, 0, 5, 0, PITSTONE_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 0, 5, 5, PITSTONE_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 5, 5, 0, PITSTONE_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 5, 5, 5, PITSTONE_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, 5, 0, PITSTONE_BRICK_SLAB_UPSIDE_DOWN, 4, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 0, 5, 1, PITSTONE_BRICK_SLAB_UPSIDE_DOWN, 1, 1, 4, direction);
        rotatedCubeVolume(world, x, y, z, 1, 5, 5, PITSTONE_BRICK_SLAB_UPSIDE_DOWN, 4, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 5, 5, 1, PITSTONE_BRICK_SLAB_UPSIDE_DOWN, 1, 1, 4, direction);

        rotatedCubeVolume(world, x, y, z, 1, 6, 0, PITSTONE_BRICK_SLAB, 4, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 0, 6, 1, PITSTONE_BRICK_SLAB, 1, 1, 4, direction);
        rotatedCubeVolume(world, x, y, z, 1, 6, 5, PITSTONE_BRICK_SLAB, 4, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 5, 6, 1, PITSTONE_BRICK_SLAB, 1, 1, 4, direction);

        rotatedLootPot(world, random, x, y, z, 1, 1, 1, 0, 3, loot("underground_ruins_pot"));
        rotatedLootPot(world, random, x, y, z, 4, 1, 1, 0, 3, loot("underground_ruins_pot"));
        rotatedLootPot(world, random, x, y, z, 1, 1, 4, 0, 3, loot("underground_ruins_pot"));
        rotatedLootPot(world, random, x, y, z, 4, 1, 4, 0, 3, loot("underground_ruins_pot"));
        return true;
    }

    private boolean structure4(StructurePlacement world, RandomSource random, int x, int y, int z) {
        depth = 11;
        width = 5;
        int direction = random.nextInt(4);
        if (rotatedCubeCantReplace(world, x, y, z, 0, 0, 0, width, 4, depth, direction))
            return false;
        if (!makePitstoneSupport(world, x, y, z, 0, -1, 0, width, depth, direction, true))
            return false;


        makePitstoneSupport(world, x, y, z, 0, -1, 0, width, depth, direction, false);

        rotatedCubeVolume(world, x, y, z, 0, 0, 0, PITSTONE_BRICKS, 1, 1, 11, direction);
        rotatedCubeVolume(world, x, y, z, 1, 0, 4, PITSTONE_BRICKS, 1, 4, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, 0, 10, PITSTONE_BRICKS, 1, 4, 1, direction);
        rotatedCubeVolume(world, x, y, z, 3, 0, 4, PITSTONE_BRICKS, 1, 4, 1, direction);
        rotatedCubeVolume(world, x, y, z, 3, 0, 10, PITSTONE_BRICKS, 1, 4, 1, direction);
        rotatedCubeVolume(world, x, y, z, 4, 0, 2, PITSTONE_BRICKS, 1, 1, 9, direction);
        rotatedCubeVolume(world, x, y, z, 2, 0, 10, PITSTONE_BRICKS, 1, 1, 1, direction);

        rotatedCubeVolume(world, x, y, z, 0, 1, 2, PITSTONE_BRICKS, 1, 1, 9, direction);
        rotatedCubeVolume(world, x, y, z, 4, 1, 3, PITSTONE_BRICKS, 1, 1, 8, direction);
        rotatedCubeVolume(world, x, y, z, 1, 1, 5, PITSTONE_BRICK_SLAB, 1, 1, 5, direction);
        rotatedCubeVolume(world, x, y, z, 3, 1, 5, PITSTONE_BRICK_SLAB, 1, 1, 5, direction);
        rotatedCubeVolume(world, x, y, z, 2, 1, 10, PITSTONE_CHISELED, 1, 1, 1, direction);

        rotatedCubeVolume(world, x, y, z, 1, 2, 5, PITSTONE_BRICK_SLAB_UPSIDE_DOWN, 1, 1, 5, direction);
        rotatedCubeVolume(world, x, y, z, 3, 2, 5, PITSTONE_BRICK_SLAB_UPSIDE_DOWN, 1, 1, 5, direction);
        rotatedCubeVolume(world, x, y, z, 0, 2, 3, PITSTONE_BRICKS, 1, 1, 8, direction);
        rotatedCubeVolume(world, x, y, z, 4, 2, 4, PITSTONE_BRICKS, 1, 1, 7, direction);
        rotatedCubeVolume(world, x, y, z, 2, 2, 10, PITSTONE_BRICKS, 1, 2, 1, direction);

        //TODO: Check stairs
        rotatedCubeVolume(world, x, y, z, 2, 2, 4, getStateFromRotation(3, direction, PITSTONE_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 1, direction);

        rotatedCubeVolume(world, x, y, z, 1, 3, 4, PITSTONE_BRICKS, 1, 1, 6, direction);
        rotatedCubeVolume(world, x, y, z, 2, 3, 4, PITSTONE_BRICKS, 1, 1, 6, direction);
        rotatedCubeVolume(world, x, y, z, 3, 3, 4, PITSTONE_BRICKS, 1, 1, 6, direction);

        for (int i = 0; i <= 4; i++) {
            rotatedLootPot(world, random, x, y, z, 1, 0, 5 + i, direction, 4, loot("underground_ruins_pot"));
            rotatedLootPot(world, random, x, y, z, 3, 0, 5 + i, direction, 4, loot("underground_ruins_pot"));
        }
        return true;
    }

    private boolean structure5(StructurePlacement world, RandomSource random, int x, int y, int z) {
        depth = 8;
        width = 7;
        int direction = random.nextInt(4);

        if (rotatedCubeCantReplace(world, x, y, z, 0, 0, 0, width, 5, depth, direction))
            return false;
        if (!makePitstoneSupport(world, x, y, z, 0, -1, 0, width, depth, direction, true))
            return false;


        makePitstoneSupport(world, x, y, z, 0, -1, 0, width, depth, direction, false);

        rotatedCubeVolume(world, x, y, z, 1, 0, 0, PITSTONE_BRICKS, 7, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, 0, 6, PITSTONE_BRICKS, 7, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, 0, 0, PITSTONE_BRICKS, 1, 1, 7, direction);
        rotatedCubeVolume(world, x, y, z, 7, 0, 0, PITSTONE_BRICKS, 1, 1, 7, direction);
        rotatedCubeVolume(world, x, y, z, 0, 0, 2, PITSTONE_BRICK_WALL, 1, 2, 1, direction);
        rotatedCubeVolume(world, x, y, z, 0, 0, 4, PITSTONE_BRICK_WALL, 1, 2, 1, direction);
        rotatedCubeVolume(world, x, y, z, 2, 0, 1, PITSTONE_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 3, 0, 1, PITSTONE_BRICK_SLAB_UPSIDE_DOWN, 3, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 6, 0, 1, PITSTONE_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 2, 0, 5, PITSTONE_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 3, 0, 5, PITSTONE_BRICK_SLAB_UPSIDE_DOWN, 3, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 6, 0, 5, PITSTONE_BRICKS, 1, 1, 1, direction);

        rotatedCubeVolume(world, x, y, z, 1, 1, 0, PITSTONE_TILES, 7, 2, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, 1, 6, PITSTONE_TILES, 7, 2, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, 1, 0, PITSTONE_TILES, 1, 2, 7, direction);
        rotatedCubeVolume(world, x, y, z, 7, 1, 0, PITSTONE_TILES, 1, 2, 7, direction);
        rotatedCubeVolume(world, x, y, z, 4, 1, 0, PITSTONE_BRICK_WALL, 1, 2, 1, direction);
        rotatedCubeVolume(world, x, y, z, 4, 1, 6, PITSTONE_BRICK_WALL, 1, 2, 1, direction);
        rotatedCubeVolume(world, x, y, z, 7, 1, 3, PITSTONE_BRICK_WALL, 1, 2, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, 1, 1, PITSTONE_BRICK_WALL, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, 1, 5, PITSTONE_BRICK_WALL, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, 0, 3, Blocks.AIR.defaultBlockState(), 1, 2, 1, direction);

        //TODO: Check stairs
        rotatedCubeVolume(world, x, y, z, 0, 2, 2, getStateFromRotation(3, direction, PITSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 0, 2, 3, getStateFromRotation(0, direction, PITSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 0, 2, 4, getStateFromRotation(1, direction, PITSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);

        rotatedCubeVolume(world, x, y, z, 1, 3, 0, getStateFromRotation(3, direction, PITSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 7, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, 3, 1, getStateFromRotation(0, direction, PITSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 6, direction);
        rotatedCubeVolume(world, x, y, z, 2, 3, 6, getStateFromRotation(1, direction, PITSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 6, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 7, 3, 1, getStateFromRotation(2, direction, PITSTONE_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 5, direction);

        rotatedCubeVolume(world, x, y, z, 2, 4, 1, PITSTONE_BRICK_SLAB, 5, 1, 5, direction);

        rotatedLootPot(world, random, x, y, z, 2, 1, 1, direction, 3, loot("underground_ruins_pot"));
        rotatedLootPot(world, random, x, y, z, 2, 1, 5, direction, 3, loot("underground_ruins_pot"));
        rotatedLootPot(world, random, x, y, z, 6, 1, 1, direction, 3, loot("underground_ruins_pot"));
        rotatedLootPot(world, random, x, y, z, 6, 1, 5, direction, 3, loot("underground_ruins_pot"));
        return true;
    }

    private boolean structure6(StructurePlacement world, RandomSource random, int x, int y, int z) {
        width = 7;
        depth = 7;
        int direction = random.nextInt(4);
        if (rotatedCubeCantReplace(world, x, y, z, 0, 0, 0, 3, 2, 1, direction)
                || rotatedCubeCantReplace(world, x, y, z, 1, 0, 0, 1, 1, 1, direction)
                || rotatedCubeCantReplace(world, x, y, z, 6, 0, 3, 1, 2, 3, direction)
                || rotatedCubeCantReplace(world, x, y, z, 2, 0, 6, 4, 3, 1, direction))
            return false;
        if (!makePitstoneSupport(world, x, y, z, 0, -1, 0, width, depth, direction, true))
            return false;


        makePitstoneSupport(world, x, y, z, 0, -1, 0, width, depth, direction, false);

        rotatedCubeVolume(world, x, y, z, 0, 0, 0, PITSTONE_BRICKS, 1, 1, 3, direction);
        rotatedCubeVolume(world, x, y, z, 1, 0, 0, PITSTONE_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 6, 0, 3, PITSTONE_BRICKS, 1, 1, 4, direction);
        rotatedCubeVolume(world, x, y, z, 2, 0, 6, PITSTONE_BRICKS, 4, 1, 1, direction);

        rotatedCubeVolume(world, x, y, z, 0, 1, 0, PITSTONE_BRICKS, 1, 1, 2, direction);
        rotatedCubeVolume(world, x, y, z, 6, 1, 4, PITSTONE_BRICKS, 1, 1, 4, direction);
        rotatedCubeVolume(world, x, y, z, 3, 1, 6, PITSTONE_BRICKS, 3, 1, 1, direction);

        rotatedCubeVolume(world, x, y, z, 5, 2, 6, PITSTONE_BRICKS, 2, 1, 1, direction);

        rotatedLootPot(world, random, x, y, z, 5, 0, 5, direction, 3, loot("underground_ruins_pot"));
        rotatedLootPot(world, random, x, y, z, 1, 0, 1, direction, 3, loot("underground_ruins_pot"));
        return true;
    }



    private boolean makePitstoneSupport(StructurePlacement world, int x, int y, int z, int offsetX, int offsetY,
            int offsetZ, int sizeWidth, int sizeDepth, int direction, boolean simulate) {
        for (int dx = 0; dx < sizeWidth; dx++) {
            for (int dz = 0; dz < sizeDepth; dz++) {
                var pos = rotatePos(x, y, z, offsetX + dx, offsetY, offsetZ + dz, direction);
                if (!world.isBlockLoaded(pos)) return false;
                for (int length = 0; isReplaceable(world.getBlockState(pos)); length++, pos = pos.below()) {
                    if (length == 5) {
                        if (simulate) return false;
                        break;
                    }
                    if (!simulate) world.setBlock(pos, state("pitstone"));
                }
            }
        }
        return true;
    }

    @Override
    public boolean generate(StructurePlacement world, RandomSource random, BlockPos position) {
        boolean shouldStop = true;
        int x = position.getX();
        int y = position.getY();
        int z = position.getZ();
        while (y > 15) {
            if (world.getBlockState(new BlockPos(x, y - 1, z)).is(state("pitstone").getBlock()) && world.isAirBlock(new BlockPos(x, y, z))) {
                shouldStop = false;
                break;
            }
            y--;
        }
        if (shouldStop)
            return false;

        boolean generated = false;

        int randomInt = random.nextInt(6);
        switch (randomInt) {
        case 0:
            generated = structure1(world, random, x, y, z);
            break;
        case 1:
            generated = structure2(world, random, x, y, z);
            break;
        case 2:
            generated = structure3(world, random, x, y, z);
            break;
        case 3:
            generated = structure4(world, random, x, y, z);
            break;
        case 4:
            generated = structure5(world, random, x, y, z);
            break;
        case 5:
            generated = structure6(world, random, x, y, z);
            break;
        default:
        }

        if(generated) {

            return true;
        }

        return false;
    }
}

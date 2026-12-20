package thebetweenlands.common.world.gen.feature.structure;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;

final class WorldGenMudStructures extends WorldGenHelper {
    private static final BlockState MUD_BRICKS = state("mud_bricks");
    private static final BlockState MUD_BRICK_SLAB = state("mud_brick_slab");
    private static final BlockState MUD_BRICK_SLAB_UPSIDE_DOWN = topSlab(MUD_BRICK_SLAB);
    private static final BlockState MUD_BRICK_STAIRS = state("mud_brick_stairs");
    private static final BlockState MUD_FLOWER_POT = state("mud_flower_pot");
    private static final BlockState ROTTEN_BARK = state("log_rotten_bark");
    private static final BlockState GECKO_CAGE = state("gecko_cage");

    @Override
    public boolean generate(StructurePlacement worldIn, RandomSource rand, BlockPos position) {
        int randomInt = rand.nextInt(3);

        int x = position.getX();
        int y = position.getY();
        int z = position.getZ();

        boolean generated = false;

        switch (randomInt) {
        case 0:
            generated = structure1(worldIn, rand, x, y, z);
            break;
        case 1:
            generated = structure2(worldIn, rand, x, y, z);
            break;
        case 2:
            generated = structure3(worldIn, rand, x, y, z);
            break;
        default:
            generated = false;
        }

        return generated;
    }

    private boolean structure1(StructurePlacement world, RandomSource random, int x, int y, int z) {
        width = 7;
        depth = 5;
        int direction = random.nextInt(4);

        if (rotatedCubeCantReplace(world, x, y, z, 0, 0, 0, width, 2, depth, direction))
            return false;
        if (!rotatedCubeMatches(world, x, y, z, 0, -1, 0, width, 1, depth, direction, SurfaceType.MIXED_GROUND))
            return false;

        rotatedCubeVolumeExtendedDown(world, x, y, z, 0, -1, 0, MUD_BRICKS, width, 1, depth, direction);

        rotatedCubeVolume(world, x, y, z, 0, 0, 0, MUD_BRICKS, 4, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 0, 1, 0, getStateFromRotation(3, direction, MUD_BRICK_STAIRS, EnumRotationSequence.STAIR), 3, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 3, 1, 0, MUD_FLOWER_POT, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 0, 1, 1, getStateFromRotation(0, direction, MUD_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 0, 0, 1, MUD_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 6, 0, 1, MUD_BRICK_SLAB, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 0, 0, 3, MUD_BRICKS, 1, 1, 2, direction);
        rotatedCubeVolume(world, x, y, z, 0, 1, 3, getStateFromRotation(0, direction, MUD_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 2, direction);
        rotatedCubeVolume(world, x, y, z, 1, 0, 4, MUD_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, 1, 4, getStateFromRotation(1, direction, MUD_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 4, 0, 4, MUD_BRICKS, 3, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 4, 1, 4, MUD_BRICK_SLAB, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 5, 1, 4, getStateFromRotation(1, direction, MUD_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 6, 1, 4, getStateFromRotation(2, direction, MUD_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 6, 0, 3, MUD_BRICKS, 1, 1, 1, direction);
        rotatedLootUrn(world, random, x, y, z, 5, 0, 3, direction, 2, loot("sludge_plains_ruins_urn"));

        return true;
    }

    private boolean structure2(StructurePlacement world, RandomSource random, int x, int y, int z) {
        width = 6;
        depth = 6;
        int direction = random.nextInt(4);

        if (rotatedCubeCantReplace(world, x, y, z, 0, 0, 0, width, 2, depth, direction))
            return false;
        if (!rotatedCubeMatches(world, x, y, z, 0, -1, 0, width, 1, depth, direction, SurfaceType.MIXED_GROUND))
            return false;

        rotatedCubeVolumeExtendedDown(world, x, y, z, 0, -1, 1, MUD_BRICKS, width, 1, depth - 1, direction);
        rotatedCubeVolumeExtendedDown(world, x, y, z, 1, -1, 0, MUD_BRICKS, width - 2, 1, 1, direction);

        rotatedCubeVolume(world, x, y, z, 1, 0, 0, MUD_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, 1, 0, getStateFromRotation(3, direction, MUD_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 0, 0, 1, MUD_BRICKS, 1, 1, 5, direction);
        rotatedCubeVolume(world, x, y, z, 0, 1, 1, getStateFromRotation(0, direction, MUD_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 5, direction);
        rotatedCubeVolume(world, x, y, z, 1, 0, 1, MUD_BRICKS, 1, 2, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, 2, 1, MUD_BRICK_SLAB, 4, 1, 4, direction);
        rotatedCubeVolume(world, x, y, z, 1, 0, 5, MUD_BRICKS, 5, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, 1, 5,  getStateFromRotation(1, direction, MUD_BRICK_STAIRS, EnumRotationSequence.STAIR), 5, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 4, 0, 1, MUD_BRICKS, 1, 2, 1, direction);
        rotatedCubeVolume(world, x, y, z, 5, 0, 1, MUD_BRICKS, 1, 1, 5, direction);
        rotatedCubeVolume(world, x, y, z, 5, 1, 1, getStateFromRotation(2, direction, MUD_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 4, direction);
        rotatedCubeVolume(world, x, y, z, 4, 0, 0, MUD_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 4, 1, 0,  getStateFromRotation(3, direction, MUD_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);

        rotatedCubeVolume(world, x, y, z, 1, 1, 2, getStateFromRotation(2, direction, MUD_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 3, direction);
        rotatedCubeVolume(world, x, y, z, 4, 1, 2, getStateFromRotation(0, direction, MUD_BRICK_STAIRS, EnumRotationSequence.UPSIDE_DOWN_STAIR), 1, 1, 3, direction);
        rotatedLootUrn(world, random, x, y, z, 1, 0, 2, direction, 3, loot("sludge_plains_ruins_urn"));
        rotatedLootUrn(world, random, x, y, z, 1, 0, 3, direction, 3, loot("sludge_plains_ruins_urn"));
        rotatedLootUrn(world, random, x, y, z, 1, 0, 4, direction, 3, loot("sludge_plains_ruins_urn"));
        rotatedLootUrn(world, random, x, y, z, 4, 0, 2, direction, 3, loot("sludge_plains_ruins_urn"));
        rotatedLootUrn(world, random, x, y, z, 4, 0, 3, direction, 3, loot("sludge_plains_ruins_urn"));
        rotatedLootUrn(world, random, x, y, z, 4, 0, 4, direction, 3, loot("sludge_plains_ruins_urn"));

        return true;
    }

    private boolean structure3(StructurePlacement world, RandomSource random, int x, int y, int z) {
        width = 8;
        depth = 8;
        int direction = random.nextInt(4);

        if (rotatedCubeCantReplace(world, x, y, z, 0, 0, 0, width, 2, depth, direction))
            return false;
        if (!rotatedCubeMatches(world, x, y, z, 0, -1, 0, width, 1, depth, direction, SurfaceType.MIXED_GROUND))
            return false;

        rotatedCubeVolumeExtendedDown(world, x, y, z, 0, -1, 1, MUD_BRICKS, width, 1, depth - 2, direction);

        rotatedCubeVolume(world, x, y, z, 1, 0, 1, MUD_BRICKS, 4, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, 1, 1, getStateFromRotation(3, direction, MUD_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 2, 2, 1, ROTTEN_BARK, 1, 1, 7, direction);
        rotatedCubeVolume(world, x, y, z, 4, 1, 1, MUD_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 4, 2, 1, getStateFromRotation(0, direction, MUD_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 6, 0, 1, MUD_BRICKS, 1, 2, 1, direction);
        rotatedCubeVolume(world, x, y, z, 7, 0, 1, MUD_BRICKS, 1, 1, 6, direction);
        rotatedCubeVolume(world, x, y, z, 7, 0, 0, getStateFromRotation(3, direction, MUD_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);

        rotatedCubeVolume(world, x, y, z, 0, 0, 2, MUD_BRICKS, 3, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 0, 1, 2, getStateFromRotation(0, direction, MUD_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, 1, 2, MUD_BRICKS, 2, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, 2, 2, getStateFromRotation(3, direction, MUD_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 3, 2, 2, MUD_BRICK_SLAB_UPSIDE_DOWN, 1, 1, 4, direction);

        rotatedCubeVolume(world, x, y, z, 1, 2, 3, MUD_BRICK_SLAB_UPSIDE_DOWN, 1, 1, 3, direction);
        rotatedCubeVolume(world, x, y, z, 2, 0, 3, MUD_BRICKS, 1, 2, 1, direction);
        rotatedCubeVolume(world, x, y, z, 7, 1, 3, getStateFromRotation(3, direction, MUD_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);

        rotatedCubeVolume(world, x, y, z, 4, 2, 4, MUD_BRICK_SLAB_UPSIDE_DOWN, 1, 1, 2, direction);
        rotatedCubeVolume(world, x, y, z, 7, 0, 4, MUD_BRICKS, 1, 2, 1, direction);

        rotatedCubeVolume(world, x, y, z, 2, 0, 5, MUD_BRICKS, 1, 2, 1, direction);
        rotatedCubeVolume(world, x, y, z, 5, 2, 5, ROTTEN_BARK, 1, 1, 3, direction);
        rotatedCubeVolume(world, x, y, z, 6, 0, 5, GECKO_CAGE, 1, 1, 1, direction);

        rotatedCubeVolume(world, x, y, z, 0, 0, 6, MUD_BRICKS, 4, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 0, 1, 6, getStateFromRotation(0, direction, MUD_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, 1, 6, MUD_BRICKS, 3, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 1, 2, 6, MUD_BRICKS, 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 3, 2, 6, MUD_BRICKS, 2, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 5, 0, 6, MUD_BRICKS, 2, 2, 1, direction);
        rotatedCubeVolume(world, x, y, z, 6, 2, 6, getStateFromRotation(2, direction, MUD_BRICK_STAIRS, EnumRotationSequence.STAIR), 1, 1, 1, direction);
        rotatedCubeVolume(world, x, y, z, 7, 1, 6, MUD_BRICK_SLAB, 1, 1, 1, direction);
        rotatedLootUrn(world, random, x, y, z, 1, 0, 3, direction, 2, loot("sludge_plains_ruins_urn"));

        return true;
    }
}

package thebetweenlands.common.world.gen.feature.structure;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.level.storage.loot.LootTable;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.block.container.BlockLootVessel;
import thebetweenlands.common.block.structure.BlockWoodenSupportBeam;
import static thebetweenlands.common.world.gen.feature.structure.WorldGenHelper.state;

final class LightTowerBuildParts {
    private static final ResourceKey<LootTable> URN_LOOT = ResourceKey.create(Registries.LOOT_TABLE,
            BlockRegistry.id("loot/sludge_worm_dungeon_urn"));
    final SludgeWormMazeBlockHelper blockHelper = new SludgeWormMazeBlockHelper();
    private final RandomSource lootRandom;

    LightTowerBuildParts(RandomSource lootRandom) {
        this.lootRandom = lootRandom;
    }

    void buildsMazeGate(StructurePlacement world, BlockPos pos, Direction facing, RandomSource rand, int level, int layer) {

        rotatedCubeVolume(world, rand, pos, 1, 0 + level, -2, blockHelper.getMudBricksForLevel(rand, 0, 0), 6, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 6, 0 + level, -4, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 1, 0 + level, -4, blockHelper.getMudBricksForLevel(rand, 0, 0), 2, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 3, 0 + level, -4, blockHelper.getTilesForLevel(rand, 0), 3, 1, 1, facing);

        rotatedCubeVolume(world, rand, pos, 4, 0 + level, -1, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 4, 0 + level, 0, blockHelper.getMudSlabsForLevel(rand, 0, SlabType.BOTTOM), 2, 1, 4, facing);
        rotatedCubeVolume(world, rand, pos, 4, 4 + level, -3, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 4, 1, facing);
        rotatedCubeVolume(world, rand, pos, 4, 5 + level, -2, blockHelper.getStairsForLevel(rand, 0, facing.getOpposite(), Half.TOP), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 4, 5 + level, -4, blockHelper.getStairsForLevel(rand, 0, facing, Half.TOP), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 4, 6 + level, -3, facing(blockHelper.MUD_TOWER_BEAM_RELAY, facing), 1, 1, 2, facing);
        rotatedCubeVolume(world, rand, pos, 4, 6 + level, -4, blockHelper.getPillarsForLevel(rand, 0, 3), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 3, 6 + level, -3, facing(blockHelper.MUD_TOWER_BEAM_RELAY, facing.getOpposite().getClockWise()), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 5, 6 + level, -3, blockHelper.getMudBricksForLevel(rand, 0, 2), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 4, 7 + level, -2, blockHelper.MUD_BRICK_WALL, 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 4, 7 + level, -4, blockHelper.MUD_BRICK_WALL, 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 3, 7 + level, -3, blockHelper.MUD_BRICK_WALL, 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 5, 7 + level, -3, blockHelper.MUD_BRICK_WALL, 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 3, 7 + level, -2, blockHelper.MUD_BRICK_WALL, 1, 2, 1, facing);
        rotatedCubeVolume(world, rand, pos, 3, 7 + level, -4, blockHelper.MUD_BRICK_WALL, 1, 2, 1, facing);
        rotatedCubeVolume(world, rand, pos, 5, 7 + level, -2, blockHelper.MUD_BRICK_WALL, 1, 2, 1, facing);
        rotatedCubeVolume(world, rand, pos, 5, 7 + level, -4, blockHelper.MUD_BRICK_WALL, 1, 2, 1, facing);
        rotatedCubeVolume(world, rand, pos, 4, 8 + level, -3, blockHelper.ROOT, 1, 3, 1, facing);
        rotatedCubeVolume(world, rand, pos, 3, 0 + level, 4, blockHelper.getStairsForLevel(rand, 0, facing, Half.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 4, 0 + level, 4, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 5, 0 + level, 4, blockHelper.getStairsForLevel(rand, 0, facing, Half.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 6, 0 + level, 4, blockHelper.getMudSlabsForLevel(rand, 0, SlabType.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 3, 0 + level, 1, blockHelper.getMudSlabsForLevel(rand, 0, SlabType.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 6, 0 + level, 2, blockHelper.getStairsForLevel(rand, 0, facing.getOpposite().getClockWise(), Half.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 3, 0 + level, 5, blockHelper.getMudBricksForLevel(rand, 0, 0), 3, 2, 1, facing);
        rotatedCubeVolume(world, rand, pos, 6, 0 + level, 5, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 6, 1 + level, 5, blockHelper.getStairsForLevel(rand, 0, facing.getClockWise(), Half.TOP), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 6, 2 + level, 5, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 6, 3 + level, 5, blockHelper.MUD_BRICK_WALL, 1, 2, 1, facing);
        rotatedCubeVolume(world, rand, pos, 6, 5 + level, 5, blockHelper.getStairsForLevel(rand, 0, facing.getClockWise(), Half.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 5, 6 + level, 5, blockHelper.getStairsForLevel(rand, 0, facing.getClockWise(), Half.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 4, 7 + level, 5, blockHelper.getMudSlabsForLevel(rand, 0, SlabType.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 5, 5 + level, 5, blockHelper.getRandomSupportBeam(facing.getClockWise(), true, rand), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 4, 6 + level, 5, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 3, 5 + level, 5, blockHelper.getRandomSupportBeam(facing.getOpposite().getClockWise(), true, rand), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 3, 6 + level, 5, blockHelper.getStairsForLevel(rand, 0, facing.getOpposite().getClockWise(), Half.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 5, 2 + level, 5, blockHelper.getRandomSupportBeam(facing.getClockWise(), false, rand), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 4, 2 + level, 5, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 3, 2 + level, 5, blockHelper.getRandomSupportBeam(facing.getOpposite().getClockWise(), false, rand), 1, 1, 1, facing);

        // FL
        rotatedCubeVolume(world, rand, pos, 2, 0 + level, -1, blockHelper.getMudSlabsForLevel(rand, 0, SlabType.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 3, 0 + level, -1, blockHelper.getStairsForLevel(rand, 0, facing.getOpposite(), Half.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 2, 1 + level, -2, blockHelper.getMudBricksForLevel(rand, 0, 2), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 2, 2 + level, -2, blockHelper.getPillarsForLevel(rand, 0, 1), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 2, 3 + level, -2, blockHelper.getMudBricksForLevel(rand, 0, 2), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 2, 4 + level, -2, blockHelper.getStairsForLevel(rand, 0, facing.getOpposite().getClockWise(), Half.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 3, 4 + level, -2, blockHelper.getStairsForLevel(rand, 0, facing.getClockWise(), Half.TOP), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 3, 5 + level, -2, blockHelper.getStairsForLevel(rand, 0, facing.getOpposite().getClockWise(), Half.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 3, 6 + level, -2, blockHelper.getStairsForLevel(rand, 0, facing.getOpposite().getClockWise(), Half.TOP), 1, 1, 1, facing);

        //FR
        rotatedCubeVolume(world, rand, pos, 6, 0 + level, -1, blockHelper.getMudSlabsForLevel(rand, 0, SlabType.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 5, 0 + level, -1, blockHelper.getStairsForLevel(rand, 0, facing.getOpposite(), Half.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 6, 1 + level, -2, blockHelper.getMudBricksForLevel(rand, 0, 2), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 6, 2 + level, -2, blockHelper.getPillarsForLevel(rand, 0, 1), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 6, 3 + level, -2, blockHelper.getMudBricksForLevel(rand, 0, 2), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 6, 4 + level, -2, blockHelper.getStairsForLevel(rand, 0, facing.getClockWise(), Half.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 5, 4 + level, -2, blockHelper.getStairsForLevel(rand, 0, facing.getOpposite().getClockWise(), Half.TOP), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 5, 5 + level, -2, blockHelper.getStairsForLevel(rand, 0, facing.getClockWise(), Half.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 5, 6 + level, -2, blockHelper.getStairsForLevel(rand, 0, facing.getClockWise(), Half.TOP), 1, 1, 1, facing);

        //MID L
        rotatedCubeVolume(world, rand, pos, 0, 0 + level, -3, blockHelper.getMudSlabsForLevel(rand, 0, SlabType.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 1, 0 + level, -3, blockHelper.getStairsForLevel(rand, 0, facing.getOpposite().getClockWise(), Half.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 2, 0 + level, -3, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 2, 1 + level, -3, blockHelper.getMudSlabsForLevel(rand, 0, SlabType.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 2, 3 + level, -3, blockHelper.getStairsForLevel(rand, 0, facing.getOpposite().getClockWise(), Half.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 3, 4 + level, -3, blockHelper.getStairsForLevel(rand, 0, facing.getOpposite().getClockWise(), Half.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 3, 5 + level, -3, blockHelper.getStairsForLevel(rand, 0, facing.getOpposite().getClockWise(), Half.TOP), 1, 1, 1, facing);

        //MID R
        rotatedCubeVolume(world, rand, pos, 6, 0 + level, -3, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 6, 1 + level, -3, blockHelper.getMudSlabsForLevel(rand, 0, SlabType.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 6, 3 + level, -3, blockHelper.getStairsForLevel(rand, 0, facing.getClockWise(), Half.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 5, 4 + level, -3, blockHelper.getStairsForLevel(rand, 0, facing.getClockWise(), Half.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 5, 5 + level, -3, blockHelper.getStairsForLevel(rand, 0, facing.getClockWise(), Half.TOP), 1, 1, 1, facing);

        //BL
        rotatedCubeVolume(world, rand, pos, 2, 1 + level, -4, blockHelper.getMudBricksForLevel(rand, 0, 2), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 2, 2 + level, -4, blockHelper.getPillarsForLevel(rand, 0, 1), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 2, 3 + level, -4, blockHelper.getMudBricksForLevel(rand, 0, 2), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 2, 4 + level, -4, blockHelper.getStairsForLevel(rand, 0, facing.getOpposite().getClockWise(), Half.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 3, 4 + level, -4, blockHelper.getStairsForLevel(rand, 0, facing.getClockWise(), Half.TOP), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 3, 5 + level, -4, blockHelper.getStairsForLevel(rand, 0, facing.getOpposite().getClockWise(), Half.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 3, 6 + level, -4, blockHelper.getStairsForLevel(rand, 0, facing.getOpposite().getClockWise(), Half.TOP), 1, 1, 1, facing);

        //BR
        rotatedCubeVolume(world, rand, pos, 6, 1 + level, -4, blockHelper.getMudBricksForLevel(rand, 0, 2), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 6, 2 + level, -4, blockHelper.getPillarsForLevel(rand, 0, 1), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 6, 3 + level, -4, blockHelper.getMudBricksForLevel(rand, 0, 2), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 6, 4 + level, -4, blockHelper.getStairsForLevel(rand, 0, facing.getClockWise(), Half.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 5, 4 + level, -4, blockHelper.getStairsForLevel(rand, 0, facing.getOpposite().getClockWise(), Half.TOP), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 5, 5 + level, -4, blockHelper.getStairsForLevel(rand, 0, facing.getClockWise(), Half.BOTTOM), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 5, 6 + level, -4, blockHelper.getStairsForLevel(rand, 0, facing.getClockWise(), Half.TOP), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 3, 1 + level, -4, blockHelper.MUD_BRICK_WALL, 3, 3, 1, facing);
        rotatedCubeVolume(world, rand, pos, 3, 0 + level, -3, blockHelper.AIR, 3, 1, 1, facing);  //Not sure if this is needed

        world.setBlock(pos.offset(3, 2 + level, 4), blockHelper.DUNGEON_DOOR_WEST);

    }

    void buildsSpiralStairPart(StructurePlacement world, BlockPos pos, Direction facing, RandomSource rand, int level, int layer, boolean topEnd) {
        if(topEnd) {
            rotatedCubeVolume(world, rand, pos, 13, 0 + level, -2, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 12, 0 + level, -3, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 9, 0 + level, -4, blockHelper.getMudBricksForLevel(rand, 0, 0), 3, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 10, 1 + level, -2, blockHelper.ROTTEN_PLANK_SLAB_LOWER, 3, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 10, 1 + level, -3, blockHelper.ROTTEN_PLANK_SLAB_LOWER, 2, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 13, 1 + level, -2, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 12, 1 + level, -3, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 11, 1 + level, -4, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 10, 1 + level, -4, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 9, 1 + level, -4, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 13, 2 + level, -2, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 12, 2 + level, -3, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 9, 2 + level, -4, blockHelper.getMudBricksForLevel(rand, 0, 0), 3, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 12, 3 + level, -3, blockHelper.ROOT, 1, 5, 1, facing);
            rotatedCubeVolume(world, rand, pos, 10, 3 + level, -4, blockHelper.ROOT, 1, 5, 1, facing);
        }
        rotatedCubeVolume(world, rand, pos, 10, 0 + level, 0, blockHelper.ROTTEN_PLANK_SLAB_UPPER, 4, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 10, 1 + level, -1, blockHelper.ROTTEN_PLANK_SLAB_LOWER, 4, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 14, -1 + level, 0, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 14, 0 + level, -1, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 14, 0 + level, 0, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 14, 1 + level, -1, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 14, 1 + level, 0, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 14, 2 + level, -1, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
        rotatedCubeVolume(world, rand, pos, 14, 3 + level, -1, blockHelper.ROOT, 1, 5, 1, facing);

        if(level < 16) {
            rotatedCubeVolume(world, rand, pos, 8, 4 + level, -6, level == 0 ? blockHelper.PITSTONE_BRICKS : blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 8, 5 + level, -6, blockHelper.getRandomLootUrn(rand, facing), 1, 1, 1, facing);
        }
        if (level == 0) {
            rotatedCubeVolume(world, rand, pos, 10, level, 1, blockHelper.ROTTEN_PLANKS, 6, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 10, level, 2, blockHelper.ROTTEN_PLANKS, 5, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 10, level, 3, blockHelper.ROTTEN_PLANKS, 4, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 11, level, 4, blockHelper.ROTTEN_PLANKS, 2, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 13, 1 + level, -5, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 13, 1 + level, -6, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 12, 1 + level, -7, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 2, 1, facing);
            rotatedCubeVolume(world, rand, pos, 11, 1 + level, -8, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 2, 1, facing);
            rotatedCubeVolume(world, rand, pos, 11, 1 + level, -9, blockHelper.ROOT, 1, 2, 1, facing);
            rotatedCubeVolume(world, rand, pos, 9, 1 + level, -10, blockHelper.ROOT, 1, 2, 1, facing);
            rotatedCubeVolume(world, rand, pos, 7, 1 + level, -12, blockHelper.ROOT, 1, 3, 1, facing);
            rotatedCubeVolume(world, rand, pos, 5, 1 + level, -13, blockHelper.ROOT, 1, 4, 1, facing);
            rotatedCubeVolume(world, rand, pos, 3, 1 + level, -14, blockHelper.ROOT, 1, 5, 1, facing);
        }

        if(!topEnd) {
            rotatedCubeVolume(world, rand, pos, 10, 1 + level, -2, blockHelper.ROTTEN_PLANK_SLAB_UPPER, 4, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 10, 2 + level, -3, blockHelper.ROTTEN_PLANK_SLAB_LOWER, 4, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 9, 2 + level, -4, blockHelper.ROTTEN_PLANK_SLAB_UPPER, 4, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 9, 3 + level, -5, blockHelper.ROTTEN_PLANK_SLAB_LOWER, 4, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 9, 3 + level, -6, blockHelper.ROTTEN_PLANK_SLAB_UPPER, 4, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 14, 2 + level, -2, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 14, 3 + level, -3, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 13, 3 + level, -4, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 13, 4 + level, -5, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 13, 4 + level, -6, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 14, 1 + level, -2, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 14, 2 + level, -3, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 13, 2 + level, -4, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 13, 3 + level, -5, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 13, 3 + level, -6, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 14, 0 + level, -2, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 14, 1 + level, -3, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 13, 1 + level, -4, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 13, 2 + level, -5, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 13, 2 + level, -6, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 14, 4 + level, -3, blockHelper.ROOT, 1, 5, 1, facing);
            rotatedCubeVolume(world, rand, pos, 13, 5 + level, -5, blockHelper.ROOT, 1, 5, 1, facing);

            rotatedCubeVolume(world, rand, pos, 9, 4 + level, -7, blockHelper.ROTTEN_PLANK_SLAB_LOWER, 3, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 9, 4 + level, -8, blockHelper.ROTTEN_PLANK_SLAB_LOWER, 2, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 9, 4 + level, -9, blockHelper.ROTTEN_PLANK_SLAB_LOWER, 2, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 9, 4 + level, -10, blockHelper.ROTTEN_PLANK_SLAB_LOWER, 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 12, 3 + level, -7, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 11, 3 + level, -8, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 11, 3 + level, -9, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 10, 3 + level, -10, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 9, 3 + level, -10, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 12, 4 + level, -7, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 11, 4 + level, -8, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 11, 4 + level, -9, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 10, 4 + level, -10, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 9, 4 + level, -10, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 12, 5 + level, -7, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 11, 5 + level, -8, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 11, 5 + level, -9, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 10, 5 + level, -10, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 9, 5 + level, -10, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 12, 6 + level, -7, blockHelper.ROOT, 1, 5, 1, facing);
            rotatedCubeVolume(world, rand, pos, 11, 6 + level, -9, blockHelper.ROOT, 1, 5, 1, facing);
            rotatedCubeVolume(world, rand, pos, 9, 6 + level, -10, blockHelper.ROOT, 1, 5, 1, facing);

            rotatedCubeVolume(world, rand, pos, 8, 4 + level, -10, blockHelper.ROTTEN_PLANK_SLAB_UPPER, 1, 1, 4, facing);
            rotatedCubeVolume(world, rand, pos, 7, 5 + level, -11, blockHelper.ROTTEN_PLANK_SLAB_LOWER, 1, 1, 5, facing);
            rotatedCubeVolume(world, rand, pos, 6, 5 + level, -12, blockHelper.ROTTEN_PLANK_SLAB_UPPER, 1, 1, 5, facing);

            rotatedCubeVolume(world, rand, pos, 8, 3 + level, -11, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 7, 4 + level, -12, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 6, 4 + level, -13, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 8, 4 + level, -11, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 7, 5 + level, -12, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 6, 5 + level, -13, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 8, 5 + level, -11, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 7, 6 + level, -12, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 6, 6 + level, -13, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 7, 7 + level, -12, blockHelper.ROOT, 1, 5, 1, facing);

            rotatedCubeVolume(world, rand, pos, 5, 6 + level, -12, blockHelper.ROTTEN_PLANK_SLAB_LOWER, 1, 1, 4, facing);
            rotatedCubeVolume(world, rand, pos, 4, 6 + level, -12, blockHelper.ROTTEN_PLANK_SLAB_UPPER, 1, 1, 4, facing);
            rotatedCubeVolume(world, rand, pos, 3, 7 + level, -13, blockHelper.ROTTEN_PLANK_SLAB_LOWER, 1, 1, 4, facing);
            rotatedCubeVolume(world, rand, pos, 2, 7 + level, -13, blockHelper.ROTTEN_PLANK_SLAB_UPPER, 1, 1, 4, facing);
            rotatedCubeVolume(world, rand, pos, 1, 8 + level, -13, blockHelper.ROTTEN_PLANK_SLAB_LOWER, 1, 1, 4, facing);

            rotatedCubeVolume(world, rand, pos, 5, 5 + level, -13, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 4, 5 + level, -13, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 3, 6 + level, -14, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 2, 6 + level, -14, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 1, 7 + level, -14, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 5, 6 + level, -13, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 4, 6 + level, -13, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 3, 7 + level, -14, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 2, 7 + level, -14, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 1, 8 + level, -14, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 5, 7 + level, -13, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 4, 7 + level, -13, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 3, 8 + level, -14, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 2, 8 + level, -14, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 1, 9 + level, -14, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 5, 8 + level, -13, blockHelper.ROOT, 1, 5, 1, facing);
            rotatedCubeVolume(world, rand, pos, 3, 9 + level, -14, blockHelper.ROOT, 1, 5, 1, facing);
            rotatedCubeVolume(world, rand, pos, 1, 10 + level, -14, blockHelper.ROOT, 1, 5, 1, facing);
        }
    }

    void addTowerFloor(StructurePlacement world, BlockPos pos, Direction facing, RandomSource rand, int level, int layer) {
        if (level == 0 || level == 8) {
            rotatedCubeVolume(world, rand, pos, 0, 1 + level, 0, blockHelper.ENERGY_BARRIER_MUD, 1, 7, 1, facing);
            rotatedCubeVolume(world, rand, pos, 8, 0 + level, 0, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite().getClockWise(), Half.BOTTOM, level == 0 ? false : true), 1, 1, 2, facing);
            rotatedCubeVolume(world, rand, pos, 8, 0 + level, 2, blockHelper.getStairsForTowerLevel(rand, level, facing, Half.BOTTOM, level == 0 ? false : true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 7, 0 + level, 2, blockHelper.getStairsForTowerLevel(rand, level, facing, Half.BOTTOM, level == 0 ? false : true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 7, 0 + level, 3, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite().getClockWise(), Half.BOTTOM, level == 0 ? false : true), 1, 1, 2, facing);
            rotatedCubeVolume(world, rand, pos, 6, 0 + level, 4, blockHelper.getStairsForTowerLevel(rand, level, facing, Half.BOTTOM, level == 0 ? false : true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 6, 0 + level, 5, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite().getClockWise(), Half.BOTTOM, level == 0 ? false : true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 6, 0 + level, 6, level == 0 ? blockHelper.SMOOTH_PITSTONE : blockHelper.PITSTONE_BRICKS, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 5, 0 + level, 6, blockHelper.getStairsForTowerLevel(rand, level, facing, Half.BOTTOM, level == 0 ? false : true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 4, 0 + level, 6, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite().getClockWise(), Half.BOTTOM, level == 0 ? false : true), 1, 1, 2, facing);
            rotatedCubeVolume(world, rand, pos, 3, 0 + level, 7, blockHelper.getStairsForTowerLevel(rand, level, facing, Half.BOTTOM, level == 0 ? false : true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 2, 0 + level, 7, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite().getClockWise(), Half.BOTTOM, level == 0 ? false : true), 1, 1, 2, facing);
            rotatedCubeVolume(world, rand, pos, 1, 0 + level, 8, blockHelper.getStairsForTowerLevel(rand, level, facing, Half.BOTTOM, level == 0 ? false : true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 2, 0 + level, 0, level == 0 ? blockHelper.SMOOTH_PITSTONE : blockHelper.PITSTONE_BRICKS, 6, 1, 2, facing);
            rotatedCubeVolume(world, rand, pos, 1, 0 + level, 2, level == 0 ? blockHelper.SMOOTH_PITSTONE : blockHelper.PITSTONE_BRICKS, 6, 1, 2, facing);
            rotatedCubeVolume(world, rand, pos, 1, 0 + level, 4, level == 0 ? blockHelper.SMOOTH_PITSTONE : blockHelper.PITSTONE_BRICKS, 5, 1, 2, facing);
            rotatedCubeVolume(world, rand, pos, 1, 0 + level, 6, level == 0 ? blockHelper.SMOOTH_PITSTONE : blockHelper.PITSTONE_BRICKS, 3, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 1, 0 + level, 7, level == 0 ? blockHelper.SMOOTH_PITSTONE : blockHelper.PITSTONE_BRICKS, 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 1, 1 + level, 1, blockHelper.getEnergyBarrier(facing == Direction.SOUTH || facing == Direction.NORTH), 1, 7, 1, facing);
            rotatedCubeVolume(world, rand, pos, 2, 1 + level, 2, blockHelper.getEnergyBarrier(facing == Direction.SOUTH || facing == Direction.NORTH), 1, 7, 1, facing);
            rotatedCubeVolume(world, rand, pos, 3, 1 + level, 3, blockHelper.getEnergyBarrier(facing == Direction.SOUTH || facing == Direction.NORTH), 1, 7, 1, facing);
            rotatedCubeVolume(world, rand, pos, 4, 1 + level, 4, blockHelper.getEnergyBarrier(facing == Direction.SOUTH || facing == Direction.NORTH), 1, 7, 1, facing);
            rotatedCubeVolume(world, rand, pos, 5, 1 + level, 5, blockHelper.getEnergyBarrier(facing == Direction.SOUTH || facing == Direction.NORTH), 1, 7, 1, facing);
            rotatedCubeVolume(world, rand, pos, 6, 1 + level, 6, blockHelper.getEnergyBarrier(facing == Direction.SOUTH || facing == Direction.NORTH), 1, 7, 1, facing);

            rotatedCubeVolume(world, rand, pos, 8, 7 + level, 0, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite().getClockWise(), Half.TOP, level == 0 ? false : true), 1, 1, 3, facing);
            rotatedCubeVolume(world, rand, pos, 7, 7 + level, 2, blockHelper.getStairsForTowerLevel(rand, level, facing, Half.TOP, level == 0 ? false : true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 7, 7 + level, 3, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite().getClockWise(), Half.TOP, level == 0 ? false : true), 1, 1, 2, facing);
            rotatedCubeVolume(world, rand, pos, 6, 7 + level, 4, blockHelper.getStairsForTowerLevel(rand, level, facing, Half.TOP, level == 0 ? false : true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 6, 7 + level, 5, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite().getClockWise(), Half.TOP, level == 0 ? false : true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 6, 7 + level, 6, level == 0 ? blockHelper.SMOOTH_PITSTONE : blockHelper.PITSTONE_BRICKS, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 5, 7 + level, 6, blockHelper.getStairsForTowerLevel(rand, level, facing, Half.TOP, level == 0 ? false : true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 4, 7 + level, 6, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite().getClockWise(), Half.TOP, level == 0 ? false : true), 1, 1, 2, facing);
            rotatedCubeVolume(world, rand, pos, 3, 7 + level, 7, blockHelper.getStairsForTowerLevel(rand, level, facing, Half.TOP, level == 0 ? false : true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 2, 7 + level, 7, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite().getClockWise(), Half.TOP, level == 0 ? false : true), 1, 1, 2, facing);
            rotatedCubeVolume(world, rand, pos, 1, 7 + level, 8, blockHelper.getStairsForTowerLevel(rand, level, facing, Half.TOP, level == 0 ? false : true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 0, 8 + level, 0, blockHelper.MUD_TOWER_BEAM_TUBE, 1, 1, 1, facing);
        }

        if (level == 16) {
            rotatedCubeVolume(world, rand, pos, 0, 0 + level, 1, blockHelper.SMOOTH_PITSTONE_SLAB_LOWER, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -1, 0 + level, 2, blockHelper.getStairsForTowerLevel(rand, level, facing, Half.BOTTOM, false), 2, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -1, 0 + level, 1, blockHelper.getStairsForTowerLevel(rand, level, facing.getClockWise(), Half.BOTTOM, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -2, 0 + level, 1, blockHelper.getStairsForTowerLevel(rand, level, facing, Half.BOTTOM, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -1, 0 + level, 3, blockHelper.getRandomBeam(facing, rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 0, 0 + level, 3, blockHelper.getRandomBeam(facing, rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -3, 0 + level, 1, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -2, 0 + level, 2, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -2, 0 + level, 3, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -2, 0 + level, 4, blockHelper.getRandomBeam(facing, rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -3, 0 + level, 4, blockHelper.getRandomBeam(facing, rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -4, 0 + level, 4, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -4, 0 + level, 3, blockHelper.getRandomBeam(facing.getClockWise(), rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -3, 0 + level, 2, blockHelper.getRandomBeam(facing, rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -4, 0 + level, 2, blockHelper.getRandomBeam(facing, rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -3, 0 + level, 5, blockHelper.LOG_ROTTEN_BARK.trySetValue(BlockStateProperties.AXIS, facing.getAxis()), 1, 1, 3, facing);
            rotatedCubeVolume(world, rand, pos, -7, 0 + level, 3, blockHelper.LOG_ROTTEN_BARK.trySetValue(BlockStateProperties.AXIS, facing.getClockWise().getAxis()), 3, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, -3, 0 + level, 3, blockHelper.PITSTONE_BRICKS, 1, 1, 1, facing); //braziers go above this
            rotatedCubeVolume(world, rand, pos, -3, 1 + level, 3, blockHelper.getRandomBeam(facing, rand, level, 0, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -3, 2 + level, 3, blockHelper.BRAZIER_BOTTOM, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -3, 3 + level, 3, blockHelper.BRAZIER_TOP, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -4, 1 + level, 3, blockHelper.PITSTONE_BRICKS, 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, -4, 1 + level, 2, blockHelper.getStairsForLevel(rand, level, facing.getOpposite().getClockWise(), Half.BOTTOM), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -4, 1 + level, 4, blockHelper.getStairsForLevel(rand, 0, facing.getOpposite().getClockWise(), Half.BOTTOM), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -2, 1 + level, 2, blockHelper.getStairsForLevel(rand, level, facing.getClockWise(), Half.BOTTOM), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -2, 1 + level, 3, blockHelper.getStairsForTowerLevel(rand, level, facing.getClockWise(), Half.BOTTOM, true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -2, 1 + level, 4, blockHelper.getStairsForLevel(rand, 0, facing.getClockWise(), Half.BOTTOM), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -3, 1 + level, 2, blockHelper.getStairsForTowerLevel(rand, level, facing, Half.BOTTOM, true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -3, 1 + level, 4, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite(), Half.BOTTOM, true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -4, 2 + level, 3, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite().getClockWise(), Half.BOTTOM, true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -5, 1 + level, 3, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite().getClockWise(), Half.BOTTOM, true), 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, -5, 0 + level, 6, blockHelper.PITSTONE_BRICKS, 1, 1, 2, facing);
            rotatedCubeVolume(world, rand, pos, -7, 0 + level, 5, blockHelper.PITSTONE_BRICKS, 2, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -7, 0 + level, 4, blockHelper.PITSTONE_BRICKS, 2, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -4, 0 + level, 5, blockHelper.PITSTONE_BRICKS, 1, 1, 3, facing);
            rotatedCubeVolume(world, rand, pos, -5, 0 + level, 4, blockHelper.PITSTONE_BRICKS, 1, 1, 2, facing);
            rotatedCubeVolume(world, rand, pos, -2, 0 + level, 5, blockHelper.PITSTONE_BRICKS, 5, 1, 3, facing);
            rotatedCubeVolume(world, rand, pos, -1, 0 + level, 4, blockHelper.PITSTONE_BRICKS, 3, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -2, 0 + level, 8, blockHelper.PITSTONE_BRICKS, 3, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -8, 0 + level, 1, blockHelper.PITSTONE_BRICKS, 1, 1, 2, facing);

            //top bit arches and stuff
            rotatedCubeVolume(world, rand, pos, -2, 1 + level, 8, blockHelper.PITSTONE_PILLAR, 1, 3, 1, facing);
            rotatedCubeVolume(world, rand, pos, -2, 4 + level, 8, blockHelper.PITSTONE_BRICKS, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -3, 4 + level, 7, blockHelper.getStairsForTowerLevel(rand, level, facing, Half.TOP, false), 3, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -1, 4 + level, 8, blockHelper.getStairsForTowerLevel(rand, level, facing.getClockWise(), Half.TOP, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 0, 4 + level, 8, blockHelper.getStairsForTowerLevel(rand, level, facing, Half.TOP, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -3, 4 + level, 8, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite().getClockWise(), Half.TOP, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -3, 5 + level, 8, blockHelper.SMOOTH_PITSTONE_SLAB_LOWER, 2, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -4, 5 + level, 8, blockHelper.getStairsForTowerLevel(rand, level, facing.getClockWise(), Half.BOTTOM, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -5, 6 + level, 6, blockHelper.getStairsForTowerLevel(rand, level, facing.getClockWise(), Half.BOTTOM, false), 1, 1, 3, facing);
            rotatedCubeVolume(world, rand, pos, -6, 6 + level, 7, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite().getClockWise(), Half.BOTTOM, false), 1, 1, 2, facing);
            rotatedCubeVolume(world, rand, pos, -7, 6 + level, 7, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite(), Half.BOTTOM, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -7, 6 + level, 6, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite().getClockWise(), Half.BOTTOM, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -8, 6 + level, 6, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite(), Half.BOTTOM, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -8, 6 + level, 5, blockHelper.getStairsForTowerLevel(rand, level, facing, Half.BOTTOM, false), 3, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -2, 1 + level, 9, blockHelper.PITSTONE_BRICKS, 1, 3, 1, facing);
            rotatedCubeVolume(world, rand, pos, -2, 4 + level, 9, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite().getClockWise(), Half.BOTTOM, true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -1, 4 + level, 9, blockHelper.PITSTONE_BRICKS, 2, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -1, 5 + level, 9, blockHelper.SMOOTH_PITSTONE_SLAB_LOWER, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -1, 5 + level, 7, blockHelper.SMOOTH_PITSTONE_SLAB_LOWER, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 0, 5 + level, 9, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite(), Half.BOTTOM, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 0, 5 + level, 7, blockHelper.getStairsForTowerLevel(rand, level, facing, Half.BOTTOM, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -1, 5 + level, 8, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite().getClockWise(), Half.BOTTOM, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 0, 5 + level, 8, blockHelper.SMOOTH_PITSTONE, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -1, 3 + level, 9, blockHelper.getStairsForTowerLevel(rand, level, facing.getClockWise(), Half.TOP, true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -3, 1 + level, 8, blockHelper.PITSTONE_BRICKS, 1, 2, 2, facing);
            rotatedCubeVolume(world, rand, pos, -3, 3 + level, 8, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite().getClockWise(), Half.BOTTOM, true), 1, 1, 2, facing);
            rotatedCubeVolume(world, rand, pos, -5, 1 + level, 8, blockHelper.PITSTONE_BRICKS, 2, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -6, 1 + level, 6, blockHelper.PITSTONE_BRICKS, 1, 1, 2, facing);
            rotatedCubeVolume(world, rand, pos, -7, 1 + level, 6, blockHelper.PITSTONE_BRICKS, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -8, 1 + level, 4, blockHelper.PITSTONE_BRICKS, 1, 1, 2, facing);
            rotatedCubeVolume(world, rand, pos, -9, 1 + level, 3, blockHelper.PITSTONE_BRICKS, 2, 2, 1, facing);
            rotatedCubeVolume(world, rand, pos, -9, 1 + level, 2, blockHelper.PITSTONE_BRICKS, 1, 3, 1, facing);
            rotatedCubeVolume(world, rand, pos, -8, 1 + level, 2, blockHelper.PITSTONE_PILLAR, 1, 3, 1, facing);
            rotatedCubeVolume(world, rand, pos, -8, 4 + level, 2, blockHelper.PITSTONE_BRICKS, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -5, 2 + level, 8, blockHelper.PITSTONE_TILES, 2, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -6, 2 + level, 6, blockHelper.PITSTONE_TILES, 1, 1, 2, facing);
            rotatedCubeVolume(world, rand, pos, -7, 2 + level, 6, blockHelper.PITSTONE_TILES, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -8, 2 + level, 4, blockHelper.PITSTONE_TILES, 1, 1, 2, facing);
            rotatedCubeVolume(world, rand, pos, -5, 3 + level, 8, blockHelper.PITSTONE_PILLAR, 1, 2, 1, facing);
            rotatedCubeVolume(world, rand, pos, -5, 5 + level, 8, blockHelper.SMOOTH_PITSTONE, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -6, 5 + level, 7, blockHelper.getStairsForTowerLevel(rand, level, facing, Half.TOP, false), 2, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -6, 5 + level, 8, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite().getClockWise(), Half.TOP, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -6, 3 + level, 6, blockHelper.PITSTONE_PILLAR, 1, 3, 1, facing);
            rotatedCubeVolume(world, rand, pos, -6, 6 + level, 6, blockHelper.SMOOTH_PITSTONE, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -6, 7 + level, 6, blockHelper.SMOOTH_PITSTONE_SLAB_LOWER, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -8, 3 + level, 5, blockHelper.PITSTONE_PILLAR, 1, 2, 1, facing);
            rotatedCubeVolume(world, rand, pos, -8, 5 + level, 5, blockHelper.SMOOTH_PITSTONE, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -8, 5 + level, 4, blockHelper.getStairsForTowerLevel(rand, level, facing, Half.BOTTOM, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -7, 5 + level, 5, blockHelper.getStairsForTowerLevel(rand, level, facing.getClockWise(), Half.TOP, false), 1, 1, 2, facing);
            rotatedCubeVolume(world, rand, pos, -8, 5 + level, 6, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite(), Half.TOP, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -8, 5 + level, 2, blockHelper.SMOOTH_PITSTONE_SLAB_LOWER, 1, 1, 2, facing);
            rotatedCubeVolume(world, rand, pos, -7, 4 + level, 1, blockHelper.getStairsForTowerLevel(rand, level, facing.getClockWise(), Half.TOP, false), 1, 1, 3, facing);
            rotatedCubeVolume(world, rand, pos, -7, 5 + level, 1, blockHelper.SMOOTH_PITSTONE_SLAB_LOWER, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -8, 5 + level, 1, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite(), Half.BOTTOM, false), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -9, 5 + level, 1, blockHelper.SMOOTH_PITSTONE_SLAB_LOWER, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -9, 4 + level, 1, blockHelper.PITSTONE_BRICKS, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -9, 4 + level, 2, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite(), Half.BOTTOM, true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -9, 3 + level, 3, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite(), Half.BOTTOM, true), 2, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -8, 4 + level, 3, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite(), Half.TOP, true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -9, 3 + level, 1, blockHelper.getStairsForTowerLevel(rand, level, facing, Half.TOP, true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -8, 4 + level, 1, blockHelper.getStairsForTowerLevel(rand, level, facing, Half.TOP, false), 1, 1, 1, facing);
        }
    }

    void addTowerDoorways(StructurePlacement world, BlockPos pos, Direction facing, RandomSource rand, int level, int layer) {
        rotatedCubeVolume(world, rand, pos, 0, 1 + level, 9, blockHelper.AIR, 1, 3, 1, facing);
        rotatedCubeVolume(world, rand, pos, -1, 1 + level, 9, blockHelper.AIR, 1, 2, 1, facing);
        rotatedCubeVolume(world, rand, pos, 1, 1 + level, 9, blockHelper.AIR, 1, 2, 1, facing);

        if(level == 0) {
            rotatedCubeVolume(world, rand, pos, 1, 3 + level, 9, blockHelper.getStairsForTowerLevel(rand, level, facing.getOpposite().getClockWise(), Half.TOP, true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -1, 3 + level, 9, blockHelper.getStairsForTowerLevel(rand, level, facing.getClockWise(), Half.TOP, true), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 0, 3 + level, 9, blockHelper.PITSTONE_BRICK_SLAB_UPPER, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 0, 4 + level, 9,  blockHelper.PITSTONE_BRICK_SLAB_UPPER, 1, 1, 1, facing);
        }
        if(level == 8) {
            rotatedCubeVolume(world, rand, pos, 1, 3 + level, 9, blockHelper.getStairsForLevel(rand, 0, facing.getOpposite().getClockWise(), Half.TOP), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -1, 3 + level, 9, blockHelper.getStairsForLevel(rand, 0, facing.getClockWise(), Half.TOP), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -3, 1 + level, 8, blockHelper.getPillarsForLevel(rand, 0, 1), 1, 5, 1, facing);
            rotatedCubeVolume(world, rand, pos, 3, 1 + level, 8, blockHelper.getPillarsForLevel(rand, 0, 1), 1, 5, 1, facing);
            rotatedCubeVolume(world, rand, pos, 0, 3 + level, 9, blockHelper.getMudSlabsForLevel(rand, 0, SlabType.TOP), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 0, 4 + level, 9, blockHelper.getMudSlabsForLevel(rand, 0, SlabType.TOP), 1, 1, 1, facing);
        }
    }

    void addLightBeams(StructurePlacement world, BlockPos pos, Direction facing, RandomSource rand, int level, int i) {
        if(level == 0) {
            rotatedCubeVolume(world, rand, pos, -2, 2 + level, 4, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -2, 1 + level, 4, blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 2, 2 + level, 4, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 2, 1 + level, 4, blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, -7, 1 + level, 4, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 7, 1 + level, 4, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 15, 6 + level, -1, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 14, 6 + level, -1, blockHelper.AIR, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 14, 7 + level, -1, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 15, 7 + level, -1, blockHelper.getRandomSupportBeam(facing.getOpposite().getClockWise(), false, rand), 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, -2, 3 + level, -4, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -2, 1 + level, -4, blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, 1, 2, 1, facing);

            rotatedCubeVolume(world, rand, pos, 2, 3 + level, -4, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 2, 1 + level, -4, blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, 1, 2, 1, facing);

            rotatedCubeVolume(world, rand, pos, -7, 1 + level, -4, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 7, 1 + level, -4, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 7, 7 + level, -1, blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 7, 6 + level, -1, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 8, 6 + level, -1, facing(blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, facing.getClockWise()), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 9, 6 + level, -1, facing(blockHelper.MUD_TOWER_BEAM_TUBE, facing.getClockWise()), 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 5, 1 + level, 4, blockHelper.PITSTONE_BRICKS, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 5, 2 + level, 4, blockHelper.PITSTONE_PILLAR, 1, 5, 1, facing);
            rotatedCubeVolume(world, rand, pos, 5, 7 + level, 4, blockHelper.PITSTONE_BRICKS, 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 5, 1 + level, -4, blockHelper.PITSTONE_BRICKS, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 5, 2 + level, -4, blockHelper.PITSTONE_PILLAR, 1, 5, 1, facing);
            rotatedCubeVolume(world, rand, pos, 5, 7 + level, -4, blockHelper.PITSTONE_BRICKS, 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, -5, 1 + level, 4, blockHelper.PITSTONE_BRICKS, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -5, 2 + level, 4, blockHelper.PITSTONE_PILLAR, 1, 5, 1, facing);
            rotatedCubeVolume(world, rand, pos, -5, 7 + level, 4, blockHelper.PITSTONE_BRICKS, 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, -5, 1 + level, -4, blockHelper.PITSTONE_BRICKS, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -5, 2 + level, -4, blockHelper.PITSTONE_PILLAR, 1, 5, 1, facing);
            rotatedCubeVolume(world, rand, pos, -5, 7 + level, -4, blockHelper.PITSTONE_BRICKS, 1, 1, 1, facing);
        }

        if(level == 8) {
            rotatedCubeVolume(world, rand, pos, 0, 2 + level, 0, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 0, 1 + level, 0, blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, -2, 0 + level, 4, blockHelper.MUD_TOWER_BEAM_TUBE, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -2, 3 + level, 4, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -2, 1 + level, 4, blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, 1, 2, 1, facing);
            rotatedCubeVolume(world, rand, pos, 2, 0 + level, 4, blockHelper.MUD_TOWER_BEAM_TUBE, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 2, 2 + level, 4, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 2, 1 + level, 4, blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, -7, -1 + level, 4, blockHelper.MUD_TOWER_BEAM_TUBE, 1, 2, 1, facing);
            rotatedCubeVolume(world, rand, pos, -7, 1 + level, 4, blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, 1, 2, 1, facing);
            rotatedCubeVolume(world, rand, pos, -7, 3 + level, 4, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -7, 4 + level, 4, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -7, 5 + level, 4, blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -7, 6 + level, 4, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -7, 7 + level, 4, blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 7, -1 + level, 4, blockHelper.MUD_TOWER_BEAM_TUBE, 1, 2, 1, facing);
            rotatedCubeVolume(world, rand, pos, 7, 6 + level, 4, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 7, 7 + level, 4, blockHelper.PITSTONE_BRICKS, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 7, 8 + level, 4, blockHelper.PITSTONE_BRICKS, 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 2, 1 + level, 0, blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 2, 2 + level, 0, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, -2, 0 + level, -4, blockHelper.MUD_TOWER_BEAM_TUBE, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -2, 1 + level, -4, blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, 1, 4, 1, facing);
            rotatedCubeVolume(world, rand, pos, -2, 4 + level, -4, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 2, 0 + level, -4, blockHelper.MUD_TOWER_BEAM_TUBE, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 2, 1 + level, -4, blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 2, 2 + level, -4, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, -7, -1 + level, -4, blockHelper.MUD_TOWER_BEAM_TUBE, 1, 2, 1, facing);
            rotatedCubeVolume(world, rand, pos, -7, 1 + level, -4, blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, 1, 3, 1, facing);

            rotatedCubeVolume(world, rand, pos, -7, 4 + level, -4, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -7, 5 + level, -4, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -7, 6 + level, -4, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -7, 7 + level, -4, blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 7, 6 + level, -1, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 7, 7 + level, -1, blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 8, 6 + level, -1, facing(blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, facing.getClockWise()), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 7, 0 + level, -1, blockHelper.MUD_TOWER_BEAM_TUBE, 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, -7, 0 + level, -2, blockHelper.PITSTONE_BRICKS, 1, 2, 1, facing);
            rotatedCubeVolume(world, rand, pos, -7, 2 + level, -2, blockHelper.PITSTONE_PILLAR, 1, 5, 1, facing);
            rotatedCubeVolume(world, rand, pos, -7, 7 + level, -2, blockHelper.PITSTONE_BRICKS, 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, -7, 0 + level, 2, blockHelper.PITSTONE_BRICKS, 1, 2, 1, facing);
            rotatedCubeVolume(world, rand, pos, -7, 2 + level, 2, blockHelper.PITSTONE_PILLAR, 1, 5, 1, facing);
            rotatedCubeVolume(world, rand, pos, -7, 7 + level, 2, blockHelper.PITSTONE_BRICKS, 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 7, 0 + level, 2, blockHelper.PITSTONE_BRICKS, 1, 2, 1, facing);
            rotatedCubeVolume(world, rand, pos, 7, 2 + level, 2, blockHelper.PITSTONE_PILLAR, 1, 5, 1, facing);
            rotatedCubeVolume(world, rand, pos, 7, 7 + level, 2, blockHelper.PITSTONE_BRICKS, 1, 1, 1, facing);

            rotatedCubeVolume(world, rand, pos, 7, 2 + level, -4, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 7, 1 + level, -4, blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 7, 3 + level, -4, blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 7, 4 + level, -4, blockHelper.getMudBricksForLevel(rand, 0, 0), 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 7, 5 + level, -4, blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 7, 6 + level, -4, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 7, 7 + level, -4, blockHelper.PITSTONE_BRICKS, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, 7, -1 + level, -4, blockHelper.MUD_TOWER_BEAM_TUBE, 1, 2, 1, facing);
        }

        if(level == 16) {
            rotatedCubeVolume(world, rand, pos, 0, 5 + level, 0, blockHelper.MUD_TOWER_BEAM_ORIGIN, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -7, 2 + level, 4, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -7, 1 + level, 4, blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -7, 0 + level, 4, blockHelper.MUD_TOWER_BEAM_TUBE, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -7, 2 + level, -4, blockHelper.MUD_TOWER_BEAM_RELAY, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -7, 1 + level, -4, blockHelper.MUD_TOWER_BEAM_LENS_SUPPORTS, 1, 1, 1, facing);
            rotatedCubeVolume(world, rand, pos, -7, 0 + level, -4, blockHelper.MUD_TOWER_BEAM_TUBE, 1, 1, 1, facing);
        }
    }

    private void rotatedCubeVolume(StructurePlacement world, RandomSource rand, BlockPos origin,
            int offsetX, int offsetY, int offsetZ, BlockState state, int width, int height, int depth, Direction facing) {
        for (int y = offsetY; y < offsetY + height; y++) {
            for (int x = offsetX; x < offsetX + width; x++) {
                for (int z = offsetZ; z < offsetZ + depth; z++) {
                    var pos = switch (facing) {
                        case SOUTH -> origin.offset(x, y, z);
                        case EAST -> origin.offset(z, y, -x);
                        case NORTH -> origin.offset(-x, y, -z);
                        case WEST -> origin.offset(-z, y, x);
                        default -> throw new IllegalArgumentException("Expected a horizontal tower direction");
                    };
                    if (state.getBlock() instanceof BlockLootVessel) {
                        world.setLoot(pos, state, URN_LOOT, lootRandom.nextLong());
                    } else {
                        world.setBlock(pos, state);
                    }
                    if (state == blockHelper.ROTTEN_PLANK_SLAB_LOWER) rand.nextInt(10);
                }
            }
        }
    }

    private static BlockState facing(BlockState state, Direction direction) {
        return state.trySetValue(BlockStateProperties.FACING, direction)
                .trySetValue(BlockStateProperties.HORIZONTAL_FACING, direction);
    }

    static final class SludgeWormMazeBlockHelper {
        final BlockState AIR = Blocks.AIR.defaultBlockState();
        final BlockState BRAZIER_BOTTOM = state("mud_tower_brazier");
        final BlockState BRAZIER_TOP = state("mud_tower_brazier");
        final BlockState DIAGONAL_ENERGY_BARRIER = state("diagonal_energy_barrier");
        final BlockState DUNGEON_DOOR_WEST = facing(state("dungeon_door_runes"), Direction.WEST);
        final BlockState ENERGY_BARRIER_MUD = state("energy_barrier_mud");
        final BlockState LOG_ROTTEN_BARK = state("log_rotten_bark");
        final BlockState MUD_BRICKS = state("mud_bricks");
        final BlockState MUD_BRICKS_CARVED = state("mud_bricks_carved");
        final BlockState MUD_BRICK_SLAB = state("mud_brick_slab");
        final BlockState MUD_BRICK_STAIRS = state("mud_brick_stairs");
        final BlockState MUD_BRICK_WALL = state("mud_brick_wall");
        final BlockState MUD_TILES = state("mud_tiles");
        final BlockState MUD_TOWER_BEAM_LENS_SUPPORTS = state("mud_tower_beam_lens_supports");
        final BlockState MUD_TOWER_BEAM_ORIGIN = state("mud_tower_beam_origin");
        final BlockState MUD_TOWER_BEAM_RELAY = state("mud_tower_beam_relay");
        final BlockState MUD_TOWER_BEAM_TUBE = state("mud_tower_beam_tube");
        final BlockState PITSTONE_BRICKS = state("pitstone_bricks");
        final BlockState PITSTONE_BRICK_SLAB_UPPER = state("pitstone_brick_slab").setValue(BlockStateProperties.SLAB_TYPE, SlabType.TOP);
        final BlockState PITSTONE_BRICK_STAIRS = state("pitstone_brick_stairs");
        final BlockState PITSTONE_PILLAR = state("pitstone_pillar");
        final BlockState PITSTONE_TILES = state("pitstone_tiles");
        final BlockState ROOT = state("root");
        final BlockState ROTTEN_PLANKS = state("rotten_planks");
        final BlockState ROTTEN_PLANK_SLAB_LOWER = state("rotten_plank_slab").setValue(BlockStateProperties.SLAB_TYPE, SlabType.BOTTOM);
        final BlockState ROTTEN_PLANK_SLAB_UPPER = state("rotten_plank_slab").setValue(BlockStateProperties.SLAB_TYPE, SlabType.TOP);
        final BlockState SMOOTH_PITSTONE = state("smooth_pitstone");
        final BlockState SMOOTH_PITSTONE_SLAB_LOWER = state("smooth_pitstone_slab").setValue(BlockStateProperties.SLAB_TYPE, SlabType.BOTTOM);
        final BlockState SMOOTH_PITSTONE_STAIRS = state("smooth_pitstone_stairs");
        final BlockState WORM_DUNGEON_PILLAR = state("worm_dungeon_pillar");

        BlockState getMudBricksForLevel(RandomSource rand, int level, int layer) {
            return layer < 2 ? MUD_BRICKS : MUD_BRICKS_CARVED;
        }

        BlockState getMudSlabsForLevel(RandomSource rand, int level, SlabType half) {
            return MUD_BRICK_SLAB.setValue(BlockStateProperties.SLAB_TYPE, half);
        }

        BlockState getPillarsForLevel(RandomSource rand, int level, int layer) {
            return WORM_DUNGEON_PILLAR;
        }

        BlockState getTilesForLevel(RandomSource rand, int level) {
            rand.nextInt(8);
            return MUD_TILES;
        }

        BlockState getStairsForLevel(RandomSource rand, int level, Direction direction, Half half) {
            rand.nextInt(3);
            return facing(MUD_BRICK_STAIRS, direction).setValue(BlockStateProperties.HALF, half);
        }

        BlockState getRandomBeam(Direction direction, RandomSource rand, int level, int count, boolean randomiseLine) {
            if (randomiseLine) count = rand.nextInt(6);
            int variant = count == 1 || count == 3 ? 11 + rand.nextInt(6) : 1 + rand.nextInt(10);
            return facing(state("log_rotten_bark_carved_" + variant), direction);
        }

        BlockState getRandomSupportBeam(Direction direction, boolean top, RandomSource rand) {
            int variant = rand.nextInt(3) == 0 ? 1 : 2;
            return facing(state("wooden_support_beam_rotten_" + variant), direction)
                    .setValue(BlockWoodenSupportBeam.TOP, top);
        }

        BlockState getRandomLootUrn(RandomSource rand, Direction direction) {
            return facing(state("loot_urn"), direction)
                    .setValue(BlockLootVessel.VARIANT, rand.nextInt(3));
        }

        BlockState getStairsForTowerLevel(RandomSource rand, int level, Direction direction, Half half, boolean bricks) {
            return facing(bricks ? PITSTONE_BRICK_STAIRS : SMOOTH_PITSTONE_STAIRS, direction)
                    .setValue(BlockStateProperties.HALF, half);
        }

        BlockState getEnergyBarrier(boolean flipped) {
            return DIAGONAL_ENERGY_BARRIER;
        }
    }
}

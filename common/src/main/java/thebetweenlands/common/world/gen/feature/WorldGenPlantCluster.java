package thebetweenlands.common.world.gen.feature;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import thebetweenlands.common.block.WaterloggableBlock;
import thebetweenlands.common.block.plant.BetweenlandsPlantBlock;
import thebetweenlands.common.world.gen.biome.decorator.BiomeDecoratorBetweenlands;

public final class WorldGenPlantCluster extends Feature<SimpleBlockConfiguration> {
    private static final class BiomeBlocks {
        static final BlockState SWAMP_WATER = BiomeDecoratorBetweenlands.state("swamp_water");
    }

    private static final int OFFSET = 8;
    private static final int ATTEMPTS = 128;

    public WorldGenPlantCluster() {
        super(SimpleBlockConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<SimpleBlockConfiguration> context) {
        var world = context.level();
        var pos = context.origin();
        if (!world.isEmptyBlock(pos) || !world.getBlockState(pos.below()).is(BetweenlandsPlantBlock.PLANT_SOIL)) return false;
        return generate(world, context.random(), pos, context.config().toPlace().getState(context.random(), pos),
                OFFSET, ATTEMPTS, false);
    }

    public static boolean generate(WorldGenLevel world, RandomSource random, BlockPos pos, BlockState plant,
            int offset, int attempts, boolean underwater) {
        while (pos.getY() > world.getMinBuildHeight()) {
            var state = world.getBlockState(pos);
            if (!state.isAir() && !state.is(BlockTags.LEAVES)) break;
            pos = pos.below();
        }

        boolean generated = false;
        for (int i = 0; i < attempts; i++) {
            var candidate = pos.offset(random.nextInt(offset) - random.nextInt(offset),
                    random.nextInt(offset / 2 + 1) - random.nextInt(offset / 2 + 1),
                    random.nextInt(offset) - random.nextInt(offset));
            if (world.isOutsideBuildHeight(candidate) || world instanceof WorldGenRegion region
                    && region.getCenter().getChessboardDistance(new ChunkPos(candidate)) > 1) continue;
            var previous = world.getBlockState(candidate);
            var below = world.getBlockState(candidate.below());
            boolean valid = underwater ? (previous.is(Blocks.WATER) || previous.is(BiomeBlocks.SWAMP_WATER.getBlock()))
                    && below.isFaceSturdy(world, candidate.below(), net.minecraft.core.Direction.UP)
                    : previous.isAir() && (plant.getBlock() instanceof BetweenlandsPlantBlock
                    ? plant.canSurvive(world, candidate)
                    : below.isFaceSturdy(world, candidate.below(), net.minecraft.core.Direction.UP));
            if (valid) {
                generated |= world.setBlock(candidate, WaterloggableBlock.withWater(plant, previous.getFluidState()), 2);
            }
        }
        return generated;
    }
}

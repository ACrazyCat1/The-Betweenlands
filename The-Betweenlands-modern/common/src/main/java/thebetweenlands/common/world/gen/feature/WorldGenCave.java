package thebetweenlands.common.world.gen.feature;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import thebetweenlands.util.CubicBezier;
import thebetweenlands.common.block.plant.HangingPlantBlock;

public abstract class WorldGenCave extends Feature<NoneFeatureConfiguration> {
    protected static final Direction[] DIRECTIONS = {Direction.SOUTH, Direction.WEST, Direction.NORTH, Direction.EAST};
    private static final int ATTEMPTS = 120;
    private final CubicBezier heightDistribution;
    private final int maxY;

    protected WorldGenCave(CubicBezier heightDistribution, int maxY) {
        super(NoneFeatureConfiguration.CODEC);
        this.heightDistribution = heightDistribution;
        this.maxY = maxY;
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        var origin = new ChunkPos(context.origin());
        var random = context.random();
        boolean generated = false;
        for (int i = 0; i < ATTEMPTS; i++) {
            int x = random.nextInt(16);
            float height = heightDistribution.eval(random.nextFloat());
            int y = Math.round(height * (maxY - MapGenCavesBetweenlands.CAVE_WATER_HEIGHT))
                    + MapGenCavesBetweenlands.CAVE_WATER_HEIGHT;
            int z = random.nextInt(16);
            generated |= generate(context.level(), random, origin.getBlockAt(x, y, z));
        }
        return generated;
    }

    public abstract boolean generate(WorldGenLevel world, RandomSource random, BlockPos pos);

    protected boolean isGoodStart(WorldGenLevel world, BlockPos pos) {
        if (!supports(world, pos)) return false;
        boolean hasLip = false;
        for (Direction direction : DIRECTIONS) {
            var neighbor = pos.relative(direction);
            if (!world.getBlockState(neighbor).is(HangingPlantBlock.CAVE_MOSS_SUPPORT)) return false;
            var lip = neighbor.below();
            var state = world.getBlockState(lip);
            hasLip |= state.is(HangingPlantBlock.CAVE_MOSS_SUPPORT) && state.isFaceSturdy(world, lip, direction);
        }
        return hasLip;
    }

    protected boolean supports(WorldGenLevel world, BlockPos pos) {
        return world.getBlockState(pos).is(HangingPlantBlock.CAVE_MOSS_SUPPORT) && world.isEmptyBlock(pos.below());
    }
}

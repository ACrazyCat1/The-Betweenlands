package thebetweenlands.common.world.gen.feature;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.block.plant.HangingPlantBlock;
import thebetweenlands.util.CubicBezier;

public class WorldGenCaveMoss extends WorldGenCave {
    private final Supplier<? extends HangingPlantBlock> plant;
    private final CubicBezier lengthDistribution;
    private final int minRadius, maxRadius, maxLength;

    public WorldGenCaveMoss(Supplier<? extends HangingPlantBlock> moss) {
        this(moss, new CubicBezier(0.5F, 1, 0.8F, 1), new CubicBezier(0.75F, 0, 0.9F, 1), 3, 6, 5);
    }

    protected WorldGenCaveMoss(Supplier<? extends HangingPlantBlock> plant, CubicBezier heightDistribution,
            CubicBezier lengthDistribution, int minRadius, int maxRadius, int maxLength) {
        super(heightDistribution, 120);
        this.plant = plant;
        this.lengthDistribution = lengthDistribution;
        this.minRadius = minRadius;
        this.maxRadius = maxRadius;
        this.maxLength = maxLength;
    }

    @Override
    public boolean generate(WorldGenLevel world, RandomSource random, BlockPos origin) {
        if (!isGoodStart(world, origin)) return false;
        int radius = minRadius + random.nextInt(maxRadius - minRadius + 1);
        int radiusSq = radius * radius;
        var searching = new ArrayDeque<BlockPos>();
        var checked = new HashSet<BlockPos>();
        var locations = new ArrayList<BlockPos>();
        var start = origin.below();
        searching.push(start);
        checked.add(start);
        while (!searching.isEmpty()) {
            var pos = searching.pop();
            if (random.nextFloat() > pos.distSqr(origin) / radiusSq) locations.add(pos);
            for (Direction direction : DIRECTIONS) {
                var neighbor = pos.relative(direction);
                if (neighbor.distSqr(origin) <= radiusSq && !checked.contains(neighbor)
                        && supports(world, neighbor.above())) {
                    searching.push(neighbor);
                    checked.add(neighbor);
                }
            }
        }
        if (locations.size() < 3) return false;

        // Fisher-Yates, matching the legacy Collections.shuffle.
        for (int i = locations.size(); i > 1; i--) {
            int j = random.nextInt(i);
            locations.set(j, locations.set(i - 1, locations.get(j)));
        }
        BlockState state = plant.get().defaultBlockState().setValue(HangingPlantBlock.CAN_GROW, false);
        boolean generated = false;
        for (int i = 0; i < locations.size(); i++) {
            var pos = locations.get(i);
            int available = 1;
            while (available < maxLength && pos.getY() - available > world.getMinBuildHeight()
                    && world.isEmptyBlock(pos.below(available))) {
                available++;
            }
            int length = (int) (lengthDistribution.eval(i / (float) (locations.size() - 1)) * (available - 1) + 1);
            for (int depth = 0; depth < length; depth++) {
                BlockState segment = state.setValue(HangingPlantBlock.TOP, depth == 0)
                        .setValue(HangingPlantBlock.BOTTOM, depth == length - 1);
                generated |= world.setBlock(pos.below(depth), segment, 2);
            }
        }
        return generated;
    }
}

package thebetweenlands.common.world.gen.feature;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.util.CubicBezier;

public final class WorldGenCaveGrass extends WorldGenCave {
    private static final int MIN_RADIUS = 2;
    private static final int MAX_RADIUS = 7;
    private final Supplier<? extends Block> grass;

    public WorldGenCaveGrass(Supplier<? extends Block> grass) {
        super(new CubicBezier(0.25F, 1, 0.9F, 1), 45);
        this.grass = grass;
    }

    @Override
    public boolean generate(WorldGenLevel world, RandomSource random, BlockPos origin) {
        var state = grass.get().defaultBlockState();
        if (!canPlaceGrass(world, origin, state)) return false;
        int radius = MIN_RADIUS + random.nextInt(MAX_RADIUS - MIN_RADIUS + 1);
        int radiusSq = radius * radius;
        var searching = new ArrayDeque<BlockPos>();
        var checked = new HashSet<BlockPos>();
        var locations = new ArrayList<BlockPos>();
        searching.push(origin);
        checked.add(origin);
        while (!searching.isEmpty()) {
            var pos = searching.pop();
            if (random.nextFloat() / 1.4F > pos.distSqr(origin) / radiusSq) locations.add(pos);
            for (Direction direction : DIRECTIONS) {
                var offset = pos.relative(direction);
                if (offset.distSqr(origin) > radiusSq) continue;
                for (int dy = 1; dy >= -1; dy--) {
                    var candidate = offset.offset(0, dy, 0);
                    if (canPlaceGrass(world, candidate, state)) {
                        if (checked.add(candidate)) searching.push(candidate);
                        break;
                    }
                }
            }
        }
        if (locations.size() < 3) return false;
        boolean generated = false;
        for (var pos : locations) generated |= world.setBlock(pos, state, 2);
        return generated;
    }

    private static boolean canPlaceGrass(WorldGenLevel level, BlockPos pos, BlockState state) {
        return level.isEmptyBlock(pos) && state.canSurvive(level, pos);
    }
}

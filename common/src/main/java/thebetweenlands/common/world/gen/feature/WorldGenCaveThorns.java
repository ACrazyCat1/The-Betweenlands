package thebetweenlands.common.world.gen.feature;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.block.MultifaceBlock;
import thebetweenlands.common.world.gen.biome.decorator.BiomeDecoratorBetweenlands;
import thebetweenlands.util.CubicBezier;
import thebetweenlands.common.block.plant.HangingPlantBlock;

public final class WorldGenCaveThorns extends WorldGenCave {
    private record PlantLocation(BlockPos pos, int height) {}

    public WorldGenCaveThorns() {
        super(new CubicBezier(1, 0.5F, 1, -0.25F), 120);
    }

    @Override
    public boolean generate(WorldGenLevel world, RandomSource random, BlockPos origin) {
        if (!isGoodStart(world, origin)) return false;
        int radius = 2 + random.nextInt(2);
        int radiusSq = radius * radius;
        var searching = new ArrayDeque<BlockPos>();
        var checked = new HashSet<BlockPos>();
        var locations = new ArrayList<PlantLocation>();
        var start = origin.below();
        searching.push(start);
        checked.add(start);
        while (!searching.isEmpty()) {
            var pos = searching.pop();
            if (random.nextFloat() > pos.distSqr(origin) / radiusSq) {
                int height = 0;
                while (height < 8 && world.isEmptyBlock(pos.below(height))) height++;
                locations.add(new PlantLocation(pos, height));
            }
            for (var direction : DIRECTIONS) {
                var offset = pos.relative(direction);
                if (offset.distSqr(origin) > radiusSq) continue;
                if (supports(world, offset.above())) {
                    if (checked.add(offset)) searching.push(offset);
                } else if (supports(world, offset) && checked.add(offset.below())) {
                    searching.push(offset.below());
                }
            }
        }
        if (locations.size() < 5 || locations.stream().noneMatch(location -> location.height() >= 3)) return false;
        var thorns = BiomeDecoratorBetweenlands.state("thorns");
        boolean generated = false;
        var faces = new Direction[4];
        for (var location : locations) {
            var pos = location.pos();
            if (world instanceof WorldGenRegion region && region.getCenter().getChessboardDistance(new ChunkPos(pos)) > 1) continue;
            int faceCount = 0;
            var state = thorns;
            for (var face : DIRECTIONS) {
                var neighbor = pos.relative(face);
                var support = world.getBlockState(neighbor);
                if (support.is(HangingPlantBlock.CAVE_MOSS_SUPPORT) && support.isFaceSturdy(world, neighbor, face)) {
                    faces[faceCount++] = face;
                    state = state.trySetValue(MultifaceBlock.getFaceProperty(face), true);
                }
            }
            generated |= world.setBlock(pos, state, 2 | 16);
            if (faceCount > 0 && location.height() > 1) {
                var face = faces[random.nextInt(faceCount)];
                int length = random.nextInt(Math.min(location.height() - 1, 8)) + 1;
                for (int i = 1; i < length; i++) {
                    world.setBlock(pos.below(i), thorns.trySetValue(MultifaceBlock.getFaceProperty(face), true), 2 | 16);
                }
            }
        }
        return generated;
    }
}

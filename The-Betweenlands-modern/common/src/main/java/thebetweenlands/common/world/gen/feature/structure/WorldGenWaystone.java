package thebetweenlands.common.world.gen.feature.structure;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import thebetweenlands.common.block.structure.BlockWaystone;

public final class WorldGenWaystone extends Feature<NoneFeatureConfiguration> {
    public WorldGenWaystone() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        var world = new StructurePlacement(context.level());
        var pos = context.origin();
        if (context.level() instanceof WorldGenRegion region) {
            if (!region.getLevel().getServer().getWorldData().worldGenOptions().generateStructures()) return false;
            var chunk = region.getCenter();
            int regionX = chunk.x >> 3;
            int regionZ = chunk.z >> 3;
            long seed = (long) (regionX * 3129871) ^ (long) regionZ * 116129781L ^ region.getSeed();
            seed = seed * seed * 42317861L + seed * 11L;
            var random = RandomSource.create(seed);
            int x = (regionX << 7) + 32 + random.nextInt(65);
            int z = (regionZ << 7) + 32 + random.nextInt(65);
            // Assign the legacy candidate to its owning chunk once.
            if (x >> 4 != chunk.x || z >> 4 != chunk.z) return false;
            pos = new BlockPos(x, LegacyStructureSites.surface(region, x, z), z);
        }
        if (!SurfaceType.MIXED_GROUND.matches(world.getBlockState(pos.below()))) return false;
        for (int part = 0; part < 3; part++) {
            var existing = world.getBlockState(pos.above(part));
            if (!existing.canBeReplaced() || !existing.getFluidState().isEmpty()) return false;
        }

        var base = WorldGenHelper.state("waystone")
                .setValue(BlockWaystone.FACING, Direction.Plane.HORIZONTAL.getRandomDirection(context.random()));
        for (int part = 0; part < 3; part++) {
            world.setBlock(pos.above(part), base.setValue(BlockWaystone.PART, part));
        }
        return world.commit();
    }
}

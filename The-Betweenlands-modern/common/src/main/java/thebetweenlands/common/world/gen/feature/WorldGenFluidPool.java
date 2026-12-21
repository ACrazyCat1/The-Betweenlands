package thebetweenlands.common.world.gen.feature;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoublePlantBlock;
import thebetweenlands.common.block.plant.HangingPlantBlock;
import thebetweenlands.common.block.plant.BetweenlandsPlantBlock;
import thebetweenlands.common.fluid.BetweenlandsLiquid;
import thebetweenlands.common.world.gen.biome.decorator.DecoratorPositionProvider;
import static thebetweenlands.common.world.gen.biome.decorator.BiomeDecoratorBetweenlands.state;

public final class WorldGenFluidPool {
    private WorldGenFluidPool() {}

    public static boolean generate(DecoratorPositionProvider decorator, BlockPos position, BetweenlandsLiquid poolLiquid, int minY) {
        var world = decorator.world();
        var liquid = poolLiquid.sourceBlock();
        var rand = decorator.random();
        var blacklisted = Set.of(state("betweenstone_tiles").getBlock(), state("betweenstone_brick_stairs").getBlock(),
                state("betweenstone_bricks").getBlock(), state("betweenstone_brick_slab").getBlock());
        position = position.offset(-8, 0, -8);
        while (position.getY() > 5 && world.isEmptyBlock(position)) position = position.below();

        if (position.getY() <= 4 + minY) {
            return false;
        } else {
            position = position.below(4);
            if (!decorator.canWrite(position) || !decorator.canWrite(position.offset(15, 7, 15))) return false;

            for (int xx = 0; xx < 16; ++xx)
                for (int zz = 0; zz < 16; ++zz)
                    for (int yy = 0; yy < 8; ++yy)
                        if(blacklisted.contains(world.getBlockState(position.offset(xx, yy, zz)).getBlock()))
                            return false;

            boolean[] isInPool = new boolean[2048];
            int blobs = rand.nextInt(4) + 4;

            for (int blob = 0; blob < blobs; ++blob) {
                double sx = (rand.nextDouble() * 6.0D + 3.0D);
                double sy = (rand.nextDouble() * 4.0D + 2.0D);
                double sz = (rand.nextDouble() * 6.0D + 3.0D);
                double bx = rand.nextDouble() * (16.0D - sx - 2.0D) + 1.0D + sx / 2.0D;
                double by = rand.nextDouble() * (8.0D - sy - 4.0D) + 2.0D + sy / 2.0D;
                double bz = rand.nextDouble() * (16.0D - sz - 2.0D) + 1.0D + sz / 2.0D;

                for (int ox = 1; ox < 15; ++ox) {
                    for (int oz = 1; oz < 15; ++oz) {
                        for (int oy = 1; oy < 7; ++oy) {
                            double dx = ((double)ox - bx) / (sx / 2.0D);
                            double dy = ((double)oy - by) / (sy / 2.0D);
                            double dz = ((double)oz - bz) / (sz / 2.0D);
                            double dst = dx * dx + dy * dy + dz * dz;

                            if (dst < 1.0D) {
                                isInPool[(ox * 16 + oz) * 8 + oy] = true;
                            }
                        }
                    }
                }
            }

            for (int ox = 0; ox < 16; ++ox) {
                for (int oz = 0; oz < 16; ++oz) {
                    for (int oy = 0; oy < 8; ++oy) {
                        boolean isOuterBlock = !isInPool[(ox * 16 + oz) * 8 + oy] && (ox < 15 && isInPool[((ox + 1) * 16 + oz) * 8 + oy] || ox > 0 && isInPool[((ox - 1) * 16 + oz) * 8 + oy] || oz < 15 && isInPool[(ox * 16 + oz + 1) * 8 + oy] || oz > 0 && isInPool[(ox * 16 + (oz - 1)) * 8 + oy] || oy < 7 && isInPool[(ox * 16 + oz) * 8 + oy + 1] || oy > 0 && isInPool[(ox * 16 + oz) * 8 + (oy - 1)]);

                        if (isOuterBlock) {
                            var pos = position.offset(ox, oy, oz);
                            var boundary = world.getBlockState(pos);

                            if (oy >= 4 && !boundary.getFluidState().isEmpty()) {
                                return false;
                            }

                            if (oy < 4 && !boundary.isSolid() && !boundary.is(liquid.getBlock())) {
                                return false;
                            }
                        }
                    }
                }
            }

            var source = poolLiquid.source();
            int tickDelay = source.getTickDelay(world);
            for (int ox = 0; ox < 16; ++ox) {
                for (int oz = 0; oz < 16; ++oz) {
                    for (int oy = 0; oy < 8; ++oy) {
                        if (isInPool[(ox * 16 + oz) * 8 + oy]) {
                            var pos = position.offset(ox, oy, oz);
                            if (oy >= 4) {
                                decorator.setBlock(pos, Blocks.AIR.defaultBlockState());
                            } else if (decorator.setBlock(pos, liquid)) {
                                world.scheduleTick(pos, source, tickDelay);
                            }
                        }
                    }
                }
            }

            // Pools follow cave vegetation in the legacy decorator. Shape updates are
            // suppressed during worldgen, so remove vegetation whose support was carved.
            for (int ox = 1; ox < 15; ox++) {
                for (int oz = 1; oz < 15; oz++) {
                    for (int oy = 1; oy < 7; oy++) {
                        if (!isInPool[(ox * 16 + oz) * 8 + oy]) continue;
                        var carved = position.offset(ox, oy, oz);
                        removeUnsupportedPlants(decorator, carved.above(), true);
                        removeUnsupportedPlants(decorator, carved.below(), false);
                    }
                }
            }

            return true;
        }
    }

    private static void removeUnsupportedPlants(DecoratorPositionProvider decorator, BlockPos pos, boolean upward) {
        var world = decorator.world();
        while (decorator.canWrite(pos)) {
            var plant = world.getBlockState(pos);
            boolean dependsOnSupport = upward
                    ? plant.getBlock() instanceof BetweenlandsPlantBlock || plant.getBlock() instanceof DoublePlantBlock
                    : plant.getBlock() instanceof HangingPlantBlock;
            if (!dependsOnSupport || plant.canSurvive(world, pos)) return;
            decorator.setBlock(pos, Blocks.AIR.defaultBlockState());
            pos = upward ? pos.above() : pos.below();
        }
    }
}

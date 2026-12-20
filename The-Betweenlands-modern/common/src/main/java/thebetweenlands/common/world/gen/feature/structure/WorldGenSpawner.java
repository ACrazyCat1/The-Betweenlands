package thebetweenlands.common.world.gen.feature.structure;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

final class WorldGenSpawner extends WorldGenHelper {
    private final Set<Block> blacklisted = Set.of(state("betweenstone_tiles").getBlock(),
            state("betweenstone_brick_stairs").getBlock(), state("betweenstone_bricks").getBlock(),
            state("betweenstone_brick_slab").getBlock());

    @Override
    protected boolean generate(StructurePlacement world, RandomSource rand, BlockPos position) {
        BlockPos center = position;

        position = position.offset(-8, 0, -8);

        if (position.getY() <= 4) {
            return false;
        }
        position = position.below(4);

        for (int xx = 0; xx < 16; ++xx)
            for (int zz = 0; zz < 16; ++zz)
                for (int yy = 0; yy < 8; ++yy) {
                    BlockPos pos = position.offset(xx, yy, zz);
                    if (!world.isBlockLoaded(pos) || blacklisted.contains(world.getBlockState(pos).getBlock()))
                        return false;
                }

        boolean canGenerateNearCave = rand.nextInt(8) == 0;

        boolean[] isInBlob = new boolean[4096];
        int blobs = rand.nextInt(32) + 16;

        for (int blob = 0; blob < blobs; ++blob) {
            double sx = (rand.nextDouble() * 6.0D + 3.0D);
            double sy = (rand.nextDouble() * 6.0D + 3.0D + (rand.nextInt(12) == 0 ? 8 : 0));
            double sz = (rand.nextDouble() * 6.0D + 3.0D);
            double bx = rand.nextDouble() * (16.0D - sx - 2.0D) + 1.0D + sx / 2.0D;
            double by = rand.nextDouble() * (8.0D - sy - 4.0D) + 2.0D + sy / 2.0D;
            double bz = rand.nextDouble() * (16.0D - sz - 2.0D) + 1.0D + sz / 2.0D;

            for (int ox = 1; ox < 15; ++ox) {
                for (int oz = 1; oz < 15; ++oz) {
                    for (int oy = 1; oy < 15; ++oy) {
                        double dx = ((double)ox - bx) / (sx / 2.0D);
                        double dy = ((double)oy - by) / (sy / 2.0D);
                        double dz = ((double)oz - bz) / (sz / 2.0D);
                        double dst = dx * dx + dy * dy + dz * dz;

                        if (dst < 1.0D) {
                            isInBlob[index(ox, oy, oz)] = true;
                        }
                    }
                }
            }
        }

        for (int ox = 0; ox < 16; ++ox) {
            for (int oz = 0; oz < 16; ++oz) {
                for (int oy = 0; oy < 16; ++oy) {
                    boolean isOuterBlock = isOuterBlock(isInBlob, ox, oy, oz);

                    if (isOuterBlock) {
                        var state = world.getBlockState(position.offset(ox, oy, oz));

                        if((oy < 4 || !canGenerateNearCave) && state.isAir()) {
                            return false;
                        } else if(!state.getFluidState().isEmpty()) {
                            return false;
                        }
                    }
                }
            }
        }

        for (int ox = 0; ox < 16; ++ox) {
            for (int oz = 0; oz < 16; ++oz) {
                for (int oy = 15; oy >= 0; --oy) {
                    if(isInBlob[index(ox, oy, oz)]) {
                        world.setBlock(position.offset(ox, oy, oz), Blocks.AIR.defaultBlockState());
                    }
                }
            }
        }

        for (int ox = 0; ox < 16; ++ox) {
            for (int oz = 0; oz < 16; ++oz) {
                for (int oy = 15; oy >= 0; --oy) {
                    boolean isOuterBlock = isOuterBlock(isInBlob, ox, oy, oz);

                    BlockPos pos = position.offset(ox, oy, oz);

                    if(isOuterBlock) {
                        if(oy < 2) {
                            if(world.isFullBlock(pos.above())) {
                                world.setBlock(pos, state("swamp_dirt"));
                            } else {
                                world.setBlock(pos, state("swamp_grass"));
                            }
                        } else {
                            if(world.isFullBlock(pos)) {
                                world.setBlock(pos, state("betweenstone"));
                            }
                        }
                    }
                }
            }
        }

        BlockPos spawnerPos = center.offset(0, -1, 0);
        world.setBlock(spawnerPos, state("mob_spawner"));

        decorateFloor(world, rand, center, "bulb_capped_mushroom", 8, 4, 4);
        decorateFloor(world, rand, center, "weeping_blue", 80, 8, 6);
        decorateFloor(world, rand, center, "swamp_double_tallgrass", 260, 8, 6);
        decorateFloor(world, rand, center, "swamp_tallgrass", 16, 4, 4);
        return true;
    }


    private void decorateFloor(StructurePlacement world, RandomSource random, BlockPos center,
            String name, int attempts, int radius, int depth) {
        var plant = state(name);
        for (int attempt = 0; attempt < attempts; attempt++) {
            var pos = center.offset(random.nextInt(radius * 2) - radius,
                    random.nextInt(depth + 3) - depth, random.nextInt(radius * 2) - radius);
            if (world.isAirBlock(pos) && SurfaceType.MIXED_GROUND.matches(world.getBlockState(pos.below()))) {
                world.setBlock(pos, plant);
            }
        }
    }

    private static boolean isOuterBlock(boolean[] blob, int x, int y, int z) {
        if (blob[index(x, y, z)]) return false;
        for (var direction : Direction.values()) {
            int nx = x + direction.getStepX();
            int ny = y + direction.getStepY();
            int nz = z + direction.getStepZ();
            if ((nx | ny | nz) >= 0 && nx < 16 && ny < 16 && nz < 16 && blob[index(nx, ny, nz)]) return true;
        }
        return false;
    }

    private static int index(int x, int y, int z) {
        return (x * 16 + z) * 16 + y;
    }
}

package thebetweenlands.common.world.gen.feature;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.block.plant.BetweenlandsPlantBlock;
import thebetweenlands.common.world.gen.feature.structure.StructurePlacement;
import thebetweenlands.common.world.gen.feature.structure.SurfaceType;
import static thebetweenlands.common.world.gen.biome.decorator.BiomeDecoratorBetweenlands.state;


public class WorldGenWeedwoodBush {
    public boolean generate(StructurePlacement world, RandomSource rand, BlockPos pos) {
        BlockState blockState;
        MutableBlockPos offsetPos = new MutableBlockPos();
        int y = pos.getY();
        do {
            offsetPos.set(pos.getX(), y, pos.getZ());
            blockState = world.getBlockState(offsetPos);

            if (!(blockState.is(BlockTags.LEAVES) || world.isAirBlock(offsetPos))) {
                break;
            }
            --y;
        } while (y > 0);
        ++y;
        pos = new BlockPos(pos.getX(), y, pos.getZ());
        int x = pos.getX();
        int z = pos.getZ();

        world.setBlock(pos, state("weedwood_bush"));

        int startRadius = rand.nextInt(6) + 3;
        int height = rand.nextInt(2) + 1;

        for (int by = y; by < y + height; ++by) {
            int yo = by - y;
            int radius = (int)((startRadius - yo) / (0.5 * (yo * 2 + 1) + 1.0));

            for (int bx = x - radius; bx <= x + radius; ++bx) {
                int xo = bx - x;

                for (int bz = z - radius; bz <= z + radius; ++bz) {
                    int zo = bz - z;

                    offsetPos.set(bx, by, bz);

                    BlockState checkBlockState = world.getBlockState(offsetPos);

                    if ((checkBlockState.canBeReplaced() || checkBlockState.is(BlockTags.LEAVES)) && rand.nextInt((int)((xo*xo+zo*zo)*1.25+1)) < 2) {
                        BlockState blockStateBelow = world.getBlockState(offsetPos.set(bx, by - 1, bz));
                        if(blockStateBelow.getBlock() == state("weedwood_bush").getBlock() || (SurfaceType.DIRT.matches(blockStateBelow) || blockStateBelow.is(BetweenlandsPlantBlock.PLANT_SOIL))) {
                            world.setBlock(new BlockPos(bx, by, bz), state("weedwood_bush"));
                        }
                    }
                }
            }
        }

        return true;
    }
}

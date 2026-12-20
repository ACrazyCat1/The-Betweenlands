package thebetweenlands.common.world.gen.feature;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.block.terrain.BetweenlandsLogBlock;
import thebetweenlands.common.block.terrain.BetweenlandsLogBlock.LogAxis;
import thebetweenlands.common.world.gen.feature.structure.StructurePlacement;
import static thebetweenlands.common.world.gen.biome.decorator.BiomeDecoratorBetweenlands.state;


public class WorldGenRottenLogs {

    private int length = -1;
    private int baseRadius = -1;
    private byte direction;
    private BlockState log;

    public WorldGenRottenLogs(int length, int baseRadius, byte direction) {
        this.length = length;
        this.baseRadius = baseRadius;
        this.direction = direction;
    }

    public boolean generate(StructurePlacement world, RandomSource rand, BlockPos pos) {
        this.log = state("log_rotten_bark").trySetValue(BetweenlandsLogBlock.AXIS, LogAxis.NONE);

        int x = pos.getX();
        int y = pos.getY();
        int z = pos.getZ();

        // Trunk N/S
        if (direction == 1) {
            for (int xx = x - baseRadius; baseRadius + x >= xx; xx++) {
                for (int zz = z - length; length + z - 1 >= zz; zz++) {
                    for (int yy = y + 1; yy <= y + baseRadius * 2; yy++) {
                        BlockPos offsetPos = new BlockPos(xx, yy, zz);
                        if (!world.isBlockLoaded(offsetPos) || !world.getBlockState(offsetPos).canBeReplaced()) {
                            return false;
                        }
                    }
                }
            }

            for (int zz = z - length; length + z - 1 >= zz; zz++)
                for (int i = baseRadius * -1; i <= baseRadius; ++i)
                    for (int j = baseRadius * -1; j <= baseRadius; ++j) {
                        double dSq = i * i + j * j;
                        BlockPos offsetPos = new BlockPos(x + i, y + j + baseRadius, zz);
                        if (Math.round(Math.sqrt(dSq)) == baseRadius) {
                            world.setBlock(offsetPos, log);
                            if (rand.nextInt(12) == 0)
                                world.setBlock(offsetPos, Blocks.AIR.defaultBlockState());
                            if (zz == z - length && rand.nextInt(2) == 0 || zz == z + length - 1 && rand.nextInt(2) == 0)
                                world.setBlock(offsetPos, Blocks.AIR.defaultBlockState());
                        } else
                            world.setBlock(offsetPos, Blocks.AIR.defaultBlockState());
                    }

        } else {

            // Trunk E/W
            for (int xx = x - length; length + x - 1 >= xx; xx++) {
                for (int zz = z - baseRadius; baseRadius + z >= zz; zz++) {
                    for (int yy = y + 1; yy <= y + baseRadius * 2; yy++) {
                        BlockPos offsetPos = new BlockPos(xx, yy, zz);
                        if (!world.isBlockLoaded(offsetPos) || !world.getBlockState(offsetPos).canBeReplaced()) {
                            return false;
                        }
                    }
                }
            }

            for (int xx = x - length; length + x - 1 >= xx; xx++)
                for (int i = baseRadius * -1; i <= baseRadius; ++i)
                    for (int j = baseRadius * -1; j <= baseRadius; ++j) {
                        double dSq = i * i + j * j;
                        BlockPos offsetPos = new BlockPos(xx, y + j + baseRadius, z + i);
                        if (Math.round(Math.sqrt(dSq)) == baseRadius) {
                            world.setBlock(offsetPos, log);
                            if (rand.nextInt(12) == 0)
                                world.setBlock(offsetPos, Blocks.AIR.defaultBlockState());
                            if (xx == x - length && rand.nextInt(2) == 0 || xx == x + length - 1 && rand.nextInt(2) == 0)
                                world.setBlock(offsetPos, Blocks.AIR.defaultBlockState());
                        } else
                            world.setBlock(offsetPos, Blocks.AIR.defaultBlockState());
                    }
        }
        return true;
    }
}

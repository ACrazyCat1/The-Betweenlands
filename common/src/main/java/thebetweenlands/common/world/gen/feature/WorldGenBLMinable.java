package thebetweenlands.common.world.gen.feature;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.world.gen.biome.decorator.DecoratorPositionProvider;

final class WorldGenBLMinable {
    private WorldGenBLMinable() {}

    static boolean generate(DecoratorPositionProvider decorator, BlockPos position, BlockState oreBlock,
            Block replace, int numberOfBlocks) {
        var random = decorator.random();
        var world = decorator.world();
        var pos = new BlockPos.MutableBlockPos();
        boolean generated = false;
        float f = random.nextFloat() * (float)Math.PI;
        double d0 = (double)((float)(position.getX() + 8) + Mth.sin(f) * (float)numberOfBlocks / 8.0F);
        double d1 = (double)((float)(position.getX() + 8) - Mth.sin(f) * (float)numberOfBlocks / 8.0F);
        double d2 = (double)((float)(position.getZ() + 8) + Mth.cos(f) * (float)numberOfBlocks / 8.0F);
        double d3 = (double)((float)(position.getZ() + 8) - Mth.cos(f) * (float)numberOfBlocks / 8.0F);
        double d4 = (double)(position.getY() + random.nextInt(3) - 2);
        double d5 = (double)(position.getY() + random.nextInt(3) - 2);

        for (int i = 0; i < numberOfBlocks; ++i) {
            float f1 = (float)i / (float)numberOfBlocks;
            double d6 = d0 + (d1 - d0) * (double)f1;
            double d7 = d4 + (d5 - d4) * (double)f1;
            double d8 = d2 + (d3 - d2) * (double)f1;
            double d9 = random.nextDouble() * (double)numberOfBlocks / 16.0D;
            double d10 = (double)(Mth.sin((float)Math.PI * f1) + 1.0F) * d9 + 1.0D;
            double d11 = (double)(Mth.sin((float)Math.PI * f1) + 1.0F) * d9 + 1.0D;
            int j = Mth.floor(d6 - d10 / 2.0D);
            int k = Mth.floor(d7 - d11 / 2.0D);
            int l = Mth.floor(d8 - d10 / 2.0D);
            int i1 = Mth.floor(d6 + d10 / 2.0D);
            int j1 = Mth.floor(d7 + d11 / 2.0D);
            int k1 = Mth.floor(d8 + d10 / 2.0D);

            for (int l1 = j; l1 <= i1; ++l1) {
                double d12 = ((double)l1 + 0.5D - d6) / (d10 / 2.0D);

                if (d12 * d12 < 1.0D) {
                    for (int i2 = k; i2 <= j1; ++i2) {
                        double d13 = ((double)i2 + 0.5D - d7) / (d11 / 2.0D);

                        if (d12 * d12 + d13 * d13 < 1.0D) {
                            for (int j2 = l; j2 <= k1; ++j2) {
                                double d14 = ((double)j2 + 0.5D - d8) / (d10 / 2.0D);

                                if (d12 * d12 + d13 * d13 + d14 * d14 < 1.0D) {
                                    pos.set(l1, i2, j2);
                                    if (decorator.canWrite(pos) && world.getBlockState(pos).is(replace)) {
                                        generated |= decorator.setBlock(pos, oreBlock);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        return generated;
    }
}

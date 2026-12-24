package thebetweenlands.common.world.gen.feature;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction;
import thebetweenlands.common.block.plant.BetweenlandsPlantBlock;
import thebetweenlands.common.world.gen.feature.structure.SurfaceType;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import thebetweenlands.common.world.gen.feature.structure.StructurePlacement;
import static thebetweenlands.common.world.gen.biome.decorator.BiomeDecoratorBetweenlands.state;


public class WorldGenBigBulbCappedMushroom {
    private BlockState head;
    private BlockState stalk;

    public void generateHead(StructurePlacement world, BlockPos pos){
        world.setBlock(pos, head);
        world.setBlock(pos.offset(0, -1, 0), head);
        int startY = pos.getY();
        for(int yy = startY; yy >= startY - 4; yy--){
            pos = new BlockPos(pos.getX(), yy, pos.getZ());
            world.setBlock(pos.offset(1, 0, 0), head);
            world.setBlock(pos.offset(-1, 0, 0), head);
            world.setBlock(pos.offset(0, 0, 1), head);
            world.setBlock(pos.offset(0, 0, -1), head);
            world.setBlock(pos.offset(1, 0, -1), head);
            world.setBlock(pos.offset(-1, 0, -1), head);
            world.setBlock(pos.offset(1, 0, 1), head);
            world.setBlock(pos.offset(-1, 0, 1), head);
            if(yy >= startY - 3 && yy <= startY - 1){
                world.setBlock(pos.offset(-2, 0, 0), head);
                world.setBlock(pos.offset(2, 0, 0), head);
                world.setBlock(pos.offset(0, 0, -2), head);
                world.setBlock(pos.offset(0, 0, 2), head);
                world.setBlock(pos.offset(-2, 0, -1), head);
                world.setBlock(pos.offset(-2, 0, 1), head);
                world.setBlock(pos.offset(2, 0, -1), head);
                world.setBlock(pos.offset(2, 0, 1), head);
                world.setBlock(pos.offset(-1, 0, 2), head);
                world.setBlock(pos.offset(1, 0, 2), head);
                world.setBlock(pos.offset(-1, 0, -2), head);
                world.setBlock(pos.offset(1, 0, -2), head);
            }
        }
    }

    public boolean generate(StructurePlacement world, RandomSource rand, BlockPos position) {
        this.head = state("bulb_capped_mushroom_cap");
        this.stalk = state("bulb_capped_mushroom_stalk").trySetValue(BlockStateProperties.AXIS, Direction.Axis.Y);

        int height = rand.nextInt(2) + 8;
        int maxRadius = 2;

        MutableBlockPos checkPos = new MutableBlockPos();

        int x = position.getX();
        int y = position.getY();
        int z = position.getZ();

        for (int xx = x - maxRadius; xx <= x + maxRadius; xx++)
            for (int zz = z - maxRadius; zz <= z + maxRadius; zz++)
                for (int yy = y + 2; yy < y + height; yy++)
                    if (!world.isAirBlock(checkPos.set(xx, yy, zz)))
                        return false;


        for (int yy = y; yy < y + height; ++yy) {
            if (yy == y) {
                world.setBlock(new BlockPos(x, yy, z), stalk);
            }
            else
                world.setBlock(new BlockPos(x, yy, z), stalk);

            if(yy == y + height -1)
                generateHead(world, new BlockPos(x, yy, z));

        }
        var origin = position;
        while (origin.getY() > 0 && world.isAirBlock(origin)) origin = origin.below();
        var mushroom = state("bulb_capped_mushroom");
        for (int i = 0; i < 40; i++) {
            var target = origin.offset(rand.nextInt(5) - rand.nextInt(5), rand.nextInt(3) - rand.nextInt(3),
                    rand.nextInt(5) - rand.nextInt(5));
            var below = world.getBlockState(target.below());
            if (world.isBlockLoaded(target) && world.isAirBlock(target)
                    && (below.is(BetweenlandsPlantBlock.PLANT_SOIL) || SurfaceType.DIRT.matches(below))) {
                world.setBlock(target, mushroom);
            }
        }
        return true;
    }

}

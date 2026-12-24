package thebetweenlands.common.world.gen.feature;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import thebetweenlands.common.world.gen.feature.structure.StructurePlacement;
import static thebetweenlands.common.world.gen.biome.decorator.BiomeDecoratorBetweenlands.state;


public class WorldGenSmallHollowLog {
    public boolean generate(StructurePlacement world, RandomSource rand, BlockPos pos) {
        int len = rand.nextInt(3) + 3;
        int offsetX = rand.nextInt(2), offsetZ = 1 - offsetX;

        for (int a = 0; a < len; a++)
            if (!world.isAirBlock(pos.offset(offsetX * a, 0, offsetZ * a)) || world.isAirBlock(pos.offset(offsetX * a, -1, offsetZ * a)))
                return false;

        boolean wasLastBranch = false;
        for (int a = 0; a < len; a++) {
            BlockState state = state("hollow_log");
            if(offsetX != 0)
                state = state.trySetValue(BlockStateProperties.HORIZONTAL_FACING, Direction.EAST);
            else if(offsetZ != 0)
                state = state.trySetValue(BlockStateProperties.HORIZONTAL_FACING, Direction.SOUTH);
            world.setBlock(pos.offset(offsetX * a, 0, offsetZ * a), state);
            if(wasLastBranch) {
                wasLastBranch = false;
            } else if(rand.nextInt(6) == 0) {
                wasLastBranch = true;
                BlockState state2 = state("hollow_log");
                if(offsetX != 0)
                    state2 = state.trySetValue(BlockStateProperties.HORIZONTAL_FACING, Direction.SOUTH);
                else if(offsetZ != 0)
                    state2 = state.trySetValue(BlockStateProperties.HORIZONTAL_FACING, Direction.EAST);
                BlockPos newPos = pos.offset(offsetX * a, 0, offsetZ * a);
                if(rand.nextInt(2) == 0)
                    newPos = newPos.offset(offsetZ != 0 ? 1 : 0, 0, offsetX != 0 ? 1 : 0);
                else
                    newPos = newPos.offset(offsetZ != 0 ? -1 : 0, 0, offsetX != 0 ? -1 : 0);
                if(world.isAirBlock(newPos)) {
                    world.setBlock(newPos, state2);
                }
            }
        }
        return true;
    }
}

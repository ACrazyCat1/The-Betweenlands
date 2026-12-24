package thebetweenlands.common.world.gen.feature.structure;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.block.structure.BlockDruidStone;

final class WorldGenDruidCircle extends WorldGenHelper {
    private static final int RADIUS = 6;
    private static final int HEIGHT = 4;

    @Override
    protected boolean generate(StructurePlacement world, RandomSource random, BlockPos altar) {
        if (!canGenerateAt(world, altar)) return false;
        var ground = world.getBlockState(altar.below());
        if (!SurfaceType.MIXED_GROUND.matches(ground)) return false;
        var dirt = Blocks.DIRT.defaultBlockState();

        for (int x = -RADIUS; x <= RADIUS; x++) {
            for (int z = -RADIUS; z <= RADIUS; z++) {
                int distance = (int) Math.round(Math.hypot(x, z));
                if (distance > RADIUS) continue;
                var pos = altar.offset(x, 0, z);
                if (distance == RADIUS && x % 2 == 0 && z % 2 == 0) placePillar(world, random, pos);
                for (int y = 0; y < 16; y++) {
                    var above = pos.above(y);
                    if (canClear(world.getBlockState(above), ground)) world.setBlock(above, Blocks.AIR.defaultBlockState());
                }

                world.setBlock(pos.below(), ground);
                int offset = random.nextInt(2);
                var foundation = world.getBlockState(pos.below(3));
                if (foundation.isAir() || !foundation.getFluidState().isEmpty()) offset--;
                for (int y = 0; y < 10; y++) {
                    if (distance <= RADIUS / 10F * (10 - y) + offset) world.setBlock(pos.below(2 + y), dirt);
                }
            }
        }

        world.setBlock(altar, state("druid_altar"));
        world.setBlock(altar.below(), state("mob_spawner"));
        return true;
    }

    static boolean canGenerateAt(StructurePlacement world, BlockPos altar) {
        for (var pos : BlockPos.betweenClosed(altar.offset(-RADIUS, 1, -RADIUS),
                altar.offset(RADIUS, HEIGHT, RADIUS))) {
            var state = world.getBlockState(pos);
            if (!state.isAir() && !state.canBeReplaced()) return false;
        }
        return true;
    }

    private boolean canClear(BlockState state, BlockState ground) {
        return state == ground || state.is(BlockTags.DIRT) || state.is(BlockTags.BASE_STONE_OVERWORLD);
    }

    private void placePillar(StructurePlacement world, RandomSource random, BlockPos base) {
        int height = random.nextInt(3) + 3;
        for (int y = 0; y <= height; y++) {
            var pos = base.above(y);
            var facing = Direction.from2DDataValue(random.nextInt(4));
            if (random.nextBoolean()) {
                world.setBlock(pos, state("druid_stone_" + (1 + random.nextInt(5))).setValue(BlockDruidStone.FACING, facing));
            } else {
                world.setBlock(pos, state("druid_stone_6").setValue(BlockDruidStone.FACING, facing));
                for (int count = 0; count < 4; count++) {
                    var side = Direction.from2DDataValue(random.nextInt(4));
                    var vine = pos.relative(side);
                    if (world.isAirBlock(vine)) {
                        world.setBlock(vine, Blocks.VINE.defaultBlockState().setValue(VineBlock.getPropertyForFace(side.getOpposite()), true));
                    }
                }
            }
        }
    }
}

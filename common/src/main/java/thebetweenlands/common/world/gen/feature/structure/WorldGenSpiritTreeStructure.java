package thebetweenlands.common.world.gen.feature.structure;
import thebetweenlands.common.block.terrain.BlockWisp;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.block.plant.BetweenlandsPlantBlock;

final class WorldGenSpiritTreeStructure extends WorldGenHelper {
    static final int CLEARING_RANGE = 36;

    @Override
    protected boolean generate(StructurePlacement world, RandomSource rand, BlockPos position) {
        var tree = new WorldGenSpiritTree();
        rand.nextLong(); // Legacy location seed draw.
        if (!tree.generate(world, rand, position)) return false;
        generateWispCircle(world, rand, position, 6, 1, 2);
        generateWispCircle(world, rand, position, 14, 1, 1);
        int roots = 0;
        for (int i = 0; i < 80; i++) {
            var root = findGroundPosition(world, rootCandidate(rand, position));
            if (root != null && world.isAirBlock(root) && world.isAirBlock(root.above())) {
                generateRoot(world, rand, root, tree);
                if (roots++ > 12) break;
            }
        }
        for (int i = 0; i < 120; i++) {
            var root = findGroundPosition(world, rootCandidate(rand, position));
            if (root != null && world.isAirBlock(root) && world.isAirBlock(root.above())) {
                int height = 2 + rand.nextInt(4);
                if (!world.isBlockLoaded(root.above(height - 1))) continue;
                for (int y = 0; y < height; y++) world.setBlock(root.above(y), state("root"));
            }
        }
        return true;
    }

    private static BlockPos rootCandidate(RandomSource random, BlockPos origin) {
        double angle = random.nextDouble() * Math.PI * 2;
        double x = Math.cos(angle);
        double z = Math.sin(angle);
        return BlockPos.containing(origin.getX() + x * (16 + random.nextDouble() * 16), origin.getY(),
                origin.getZ() + z * (16 + random.nextDouble() * 16));
    }

    private BlockPos findGroundPosition(StructurePlacement world, BlockPos pos) {
        boolean hadAir = false;
        for(int yo = 6; yo >= -6; yo--) {
            BlockPos offsetPos = pos.above(yo);
            BlockState state = world.getBlockState(offsetPos);
            if(hadAir && SurfaceType.MIXED_GROUND.matches(state)) {
                return offsetPos.above();
            }
            if(state.isAir()) {
                hadAir = true;
            }
        }
        return null;
    }

    private void generateWispCircle(StructurePlacement world, RandomSource rand, BlockPos center, int radius, int minHeight, int heightVar) {
        List<BlockPos> circle = circle(center, radius, new ArrayList<>());
        for(int i = 0; i < circle.size(); i += 2 + rand.nextInt(2)) {
            if(i == circle.size() - 1) {
                break;
            }
            BlockPos pos = circle.get(i);
            pos = this.findGroundPosition(world, pos);
            if(pos != null && world.isBlockLoaded(pos.above(4)) && (world.isAirBlock(pos) || world.getBlockState(pos).getBlock() instanceof BetweenlandsPlantBlock)) {
                BlockPos wall = pos.below();
                world.setBlock(wall, state("mossy_betweenstone_bricks"));
                int height = minHeight + rand.nextInt(heightVar + 1);
                for(int yo = 0; yo < height; yo++) {
                    wall = pos.above(yo);
                    world.setBlock(wall, state("mossy_betweenstone_brick_wall"));
                }
                BlockPos wisp = pos.above(height);
                if(rand.nextInt(4) == 0) {
                    world.setBlock(wisp, state("wisp").setValue(BlockWisp.VISIBLE, true));
                }
            }
        }
    }

    private void generateRoot(StructurePlacement world, RandomSource rand, BlockPos pos, WorldGenSpiritTree tree) {
        List<BlockPos> potentialBlocks = tree.generateBranchPositions(rand, pos, rand.nextInt(7), 32, 0.4D, 0.3D, (i, remainingBlocks) -> i < 2 ? 1 : (i > 4 ? -1 : 0), (i, length) -> true);
        int length = 0;
        for(int i = 0; i < potentialBlocks.size(); i++) {
            BlockPos block = potentialBlocks.get(i);
            if(i > 2 && !world.isAirBlock(block)) {
                length = i + 1;
                break;
            }
        }
        for (int i = 0; i < length; i++) {
            var block = potentialBlocks.get(i);
            if (!world.isAreaLoaded(block.offset(-1, -1, -1), block.offset(1, 1, 1))) return;
        }
        BlockPos prevPos = null;
        for(int i = 0; i < length; i++) {
            BlockPos block = potentialBlocks.get(i);
            if(prevPos != null) {
                int xo = block.getX() - prevPos.getX();
                int yo = block.getY() - prevPos.getY();
                int zo = block.getZ() - prevPos.getZ();
                int moves = Math.abs(xo) + Math.abs(yo) + Math.abs(zo);
                if(moves > 1) {
                    List<BlockPos> choices = new ArrayList<>();
                    if(xo != 0) {
                        choices.add(new BlockPos(xo, 0, 0));
                    }
                    if(yo != 0) {
                        choices.add(new BlockPos(0, yo, 0));
                    }
                    if(zo != 0) {
                        choices.add(new BlockPos(0, 0, zo));
                    }
                    BlockPos filler = prevPos;
                    for(int j = 0; j < moves; j++) {
                        filler = filler.offset(choices.remove(rand.nextInt(choices.size())));
                        world.setBlock(filler, state("log_spirit_tree"));
                    }
                }
            }
            world.setBlock(block, state("log_spirit_tree"));
            prevPos = block;
        }
    }

    private static List<BlockPos> circle(BlockPos pos, int radius, List<BlockPos> list) {
        int xo = radius;
        int zo = 0;
        int err = 1 - radius;

        List<BlockPos> s1 = new ArrayList<>();
        List<BlockPos> s2 = new ArrayList<>();
        List<BlockPos> s3 = new ArrayList<>();
        List<BlockPos> s4 = new ArrayList<>();
        List<BlockPos> s5 = new ArrayList<>();
        List<BlockPos> s6 = new ArrayList<>();
        List<BlockPos> s7 = new ArrayList<>();
        List<BlockPos> s8 = new ArrayList<>();

        while (xo >= zo) {
            s1.add(pos.offset(xo, 0, zo));
            if(xo != zo) s2.add(pos.offset(zo, 0, xo));
            if(zo != 0) s3.add(pos.offset(-zo, 0, xo));
            if(xo != zo) s4.add(pos.offset(-xo, 0, zo));
            if(zo != 0) s5.add(pos.offset(-xo, 0, -zo));
            if(xo != zo) s6.add(pos.offset(-zo, 0, -xo));
            if(zo != 0) s7.add(pos.offset(zo, 0, -xo));
            if(xo != zo && zo != 0) s8.add(pos.offset(xo, 0, -zo));

            if(err < 0) {
                zo++;
                err = err + 2 * zo + 1;
            } else {
                zo++;
                xo--;
                err = err + 2 * (zo - xo) + 1;
            }
        }

        list.addAll(s1);
        for(ListIterator<BlockPos> it = s2.listIterator(s2.size()); it.hasPrevious();) {
            list.add(it.previous());
        }
        list.addAll(s3);
        for(ListIterator<BlockPos> it = s4.listIterator(s4.size()); it.hasPrevious();) {
            list.add(it.previous());
        }
        list.addAll(s5);
        for(ListIterator<BlockPos> it = s6.listIterator(s6.size()); it.hasPrevious();) {
            list.add(it.previous());
        }
        list.addAll(s7);
        for(ListIterator<BlockPos> it = s8.listIterator(s8.size()); it.hasPrevious();) {
            list.add(it.previous());
        }

        return list;
    }

}

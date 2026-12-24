package thebetweenlands.common.world.gen.feature.structure;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.BiFunction;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

final class WorldGenSpiritTree extends WorldGenHelper {
    private static final List<Direction> LEAVES_OFFSETS = List.of(Direction.SOUTH, Direction.WEST, Direction.NORTH, Direction.EAST, Direction.UP);
    private BlockState log;
    private BlockState leavesTop;
    private BlockState leavesMiddle;
    private BlockState leavesBottom;
    private BlockState roots;

    @Override
    public boolean generate(StructurePlacement world, RandomSource rand, BlockPos position) {
        int checkRadius = 9;

        for (int xx = -checkRadius; xx <= checkRadius; xx++) {
            for (int zz = -checkRadius; zz <= checkRadius; zz++) {
                for (int yy = 3; yy < 16; yy++) {
                    if (!world.isAirBlock(position.offset(xx, yy, zz)) && world.isFullBlock(position.offset(xx, yy, zz))) {
                        return false;
                    }
                }
            }
        }

        this.log = state("log_spirit_tree");
        this.leavesTop = state("leaves_spirit_tree_top");
        this.leavesMiddle = state("leaves_spirit_tree_middle");
        this.leavesBottom = state("leaves_spirit_tree_bottom");
        this.roots = state("root");

        int trunkX = position.getX();
        int trunkY = position.getY();
        int trunkZ = position.getZ();

        int height = 8 + rand.nextInt(4);

        for(int yo = 0; yo < height; yo++) {
            this.generateTrunkCrossSection(world, rand, trunkX, trunkY + yo, trunkZ, this.log);
        }

        Map<List<BlockPos>, BlockPos> branches = new HashMap<>();

        BlockPos sideBranch;

        //Generate 4 main branches in the cardinal directions

        sideBranch = new BlockPos(trunkX + rand.nextInt(2), trunkY + height - 3, trunkZ);
        branches.put(this.generateSideBranch(world, rand, sideBranch, 0), sideBranch);

        sideBranch = new BlockPos(trunkX, trunkY + height - 3, trunkZ + rand.nextInt(2));
        branches.put(this.generateSideBranch(world, rand, sideBranch, 2), sideBranch);

        sideBranch = new BlockPos(trunkX + rand.nextInt(2), trunkY + height - 3, trunkZ + 1);
        branches.put(this.generateSideBranch(world, rand, sideBranch, 4), sideBranch);

        sideBranch = new BlockPos(trunkX + 1, trunkY + height - 3, trunkZ + rand.nextInt(2));
        branches.put(this.generateSideBranch(world, rand, sideBranch, 6), sideBranch);

        //Generate 1-3 diagonal branches
        List<Integer> diagonals = new ArrayList<>(Arrays.asList(1, 3, 5, 7));
        int numDiagonals = 1 + rand.nextInt(3);
        for(int i = 0; i < numDiagonals; i++) {
            int dir = diagonals.remove(rand.nextInt(diagonals.size()));
            int[] offset = this.getDirOffset(dir);
            int bx = trunkX + (offset[0] > 0 ? offset[0] * 2 : offset[0]);
            int bz = trunkZ + (offset[1] > 0 ? offset[1] * 2 : offset[1]);
            sideBranch = new BlockPos(bx, trunkY + height, bz);
            branches.put(this.generateSideBranch(world, rand, sideBranch, dir), sideBranch);
        }

        //Generate two tall branches at top of trunk
        if(rand.nextBoolean()) {
            sideBranch = new BlockPos(trunkX, trunkY + height, trunkZ);
            branches.put(this.generateTopBranch(world, rand, sideBranch, 1), sideBranch);

            sideBranch = new BlockPos(trunkX + 1, trunkY + height, trunkZ + 1);
            branches.put(this.generateTopBranch(world, rand, sideBranch, 5), sideBranch);
        } else {
            sideBranch = new BlockPos(trunkX, trunkY + height, trunkZ + 1);
            branches.put(this.generateTopBranch(world, rand, sideBranch, 3), sideBranch);

            sideBranch = new BlockPos(trunkX + 1, trunkY + height, trunkZ);
            branches.put(this.generateTopBranch(world, rand, sideBranch, 7), sideBranch);
        }

        for(Entry<List<BlockPos>, BlockPos> branch : branches.entrySet()) {
            this.generateBranchLeaves(world, rand, branch.getValue(), branch.getKey());
        }

        //Generate roots

        List<BlockPos> rootBlocks = new ArrayList<>();

        sideBranch = new BlockPos(trunkX + rand.nextInt(2), trunkY, trunkZ);
        rootBlocks.addAll(this.generateRoot(world, rand, sideBranch, 0));

        sideBranch = new BlockPos(trunkX, trunkY, trunkZ + rand.nextInt(2));
        rootBlocks.addAll(this.generateRoot(world, rand, sideBranch, 2));

        sideBranch = new BlockPos(trunkX + rand.nextInt(2), trunkY, trunkZ + 1);
        rootBlocks.addAll(this.generateRoot(world, rand, sideBranch, 4));

        sideBranch = new BlockPos(trunkX + 1, trunkY, trunkZ + rand.nextInt(2));
        rootBlocks.addAll(this.generateRoot(world, rand, sideBranch, 6));

        for(BlockPos rootBlock : rootBlocks) {
            if(rand.nextInt(4) == 0 && new Vec3(rootBlock.getX() + 0.5D, 0, rootBlock.getZ() + 0.5D).distanceToSqr(trunkX + 1.0D, 0, trunkZ + 1.0D) >= 9 && world.isAirBlock(rootBlock.above())) {
                int rootHeight = 1 + rand.nextInt(3);
                for(int yo = 0; yo < rootHeight; yo++) {
                    BlockPos pos = rootBlock.above(1 + yo);
                    if(world.isAirBlock(pos)) {
                        world.setBlock(pos, this.roots);
                    } else {
                        break;
                    }
                }
            }
        }

        return true;
    }

    private void generateTrunkCrossSection(StructurePlacement world, RandomSource rand, int x, int y, int z, BlockState log) {
        for(int xo = 0; xo < 2; xo++) {
            for(int zo = 0; zo < 2; zo++) {
                world.setBlock(new BlockPos(x + xo, y, z + zo), log);
            }
        }
    }

    private int[] getDirOffset(int dir) {
        int[] offset = new int[2];
        switch(dir) {
        case 0: //N
            offset[1] = -1;
            break;
        case 1: //NW
            offset[0] = -1;
            offset[1] = -1;
            break;
        case 2: //W
            offset[0] = -1;
            break;
        case 3: //SW
            offset[0] = -1;
            offset[1] = 1;
            break;
        case 4: //S
            offset[1] = 1;
            break;
        case 5: //SE
            offset[0] = 1;
            offset[1] = 1;
            break;
        case 6: //E
            offset[0] = 1;
            break;
        case 7: //NE
            offset[0] = 1;
            offset[1] = -1;
            break;
        }
        return offset;
    }

    private List<BlockPos> generateRoot(StructurePlacement world, RandomSource rand, BlockPos start, int dir) {
        List<BlockPos> root = this.generateBranchPositions(rand, start, dir, 2 + rand.nextInt(2), 0.9D, 0.8D, (i, remainingBlocks) -> i < 2 ? 0 : rand.nextInt((i - 2) * 2 + 2) == 0 ? 0 : -1, (i, length) -> true);
        for(BlockPos pos : root) {
            BlockPos rel = pos.subtract(start);
            if(Math.abs(rel.getX()) + Math.abs(rel.getY()) + Math.abs(rel.getZ()) >= 1) {
                root.add(root.indexOf(pos), pos.above());
                break;
            }
        }
        BlockPos end = root.get(root.size() - 1);
        switch(dir) {
        case 0:
            root.addAll(this.generateSubRootPositions(world, rand, end, 1));
            root.addAll(this.generateSubRootPositions(world, rand, end, 7));
            break;
        case 1:
            root.addAll(this.generateSubRootPositions(world, rand, end, 0));
            root.addAll(this.generateSubRootPositions(world, rand, end, 2));
            break;
        case 2:
            root.addAll(this.generateSubRootPositions(world, rand, end, 1));
            root.addAll(this.generateSubRootPositions(world, rand, end, 3));
            break;
        case 3:
            root.addAll(this.generateSubRootPositions(world, rand, end, 2));
            root.addAll(this.generateSubRootPositions(world, rand, end, 4));
            break;
        case 4:
            root.addAll(this.generateSubRootPositions(world, rand, end, 3));
            root.addAll(this.generateSubRootPositions(world, rand, end, 5));
            break;
        case 5:
            root.addAll(this.generateSubRootPositions(world, rand, end, 4));
            root.addAll(this.generateSubRootPositions(world, rand, end, 6));
            break;
        case 6:
            root.addAll(this.generateSubRootPositions(world, rand, end, 5));
            root.addAll(this.generateSubRootPositions(world, rand, end, 7));
            break;
        case 7:
            root.addAll(this.generateSubRootPositions(world, rand, end, 6));
            root.addAll(this.generateSubRootPositions(world, rand, end, 1));
            break;
        }
        for(BlockPos pos : root) {
            world.setBlock(pos, this.log);
        }
        return root;
    }

    private List<BlockPos> generateSubRootPositions(StructurePlacement world, RandomSource rand, BlockPos start, int dir) {
        return this.generateBranchPositions(rand, start, dir, 1 + rand.nextInt(4), 0.5D, 1, (i, remainingBlocks) -> rand.nextInt(i * 2 + 1) == 0 ? 0 : -1, (i, length) -> true);
    }

    private List<BlockPos> generateSideBranch(StructurePlacement world, RandomSource rand, BlockPos start, int dir) {
        List<BlockPos> branch = this.generateSideBranchPositions(rand, start, dir);
        if(branch.size() > 3) {
            BlockPos end = branch.get(3);
            switch(dir) {
            case 0:
                branch.addAll(this.generateSideBranchPositions(rand, end, 1));
                branch.addAll(this.generateSideBranchPositions(rand, end, 7));
                break;
            case 1:
                branch.addAll(this.generateSideBranchPositions(rand, end, 0));
                branch.addAll(this.generateSideBranchPositions(rand, end, 2));
                break;
            case 2:
                branch.addAll(this.generateSideBranchPositions(rand, end, 1));
                branch.addAll(this.generateSideBranchPositions(rand, end, 3));
                break;
            case 3:
                branch.addAll(this.generateSideBranchPositions(rand, end, 2));
                branch.addAll(this.generateSideBranchPositions(rand, end, 4));
                break;
            case 4:
                branch.addAll(this.generateSideBranchPositions(rand, end, 3));
                branch.addAll(this.generateSideBranchPositions(rand, end, 5));
                break;
            case 5:
                branch.addAll(this.generateSideBranchPositions(rand, end, 4));
                branch.addAll(this.generateSideBranchPositions(rand, end, 6));
                break;
            case 6:
                branch.addAll(this.generateSideBranchPositions(rand, end, 5));
                branch.addAll(this.generateSideBranchPositions(rand, end, 7));
                break;
            case 7:
                branch.addAll(this.generateSideBranchPositions(rand, end, 6));
                branch.addAll(this.generateSideBranchPositions(rand, end, 1));
                break;
            }
        }
        for(BlockPos pos : branch) {
            world.setBlock(pos, this.log);
        }
        return branch;
    }

    private List<BlockPos> generateSideBranchPositions(RandomSource rand, BlockPos start, int dir) {
        return this.generateBranchPositions(rand, start, dir, 6 + rand.nextInt(5), 0.3D, 0.6D, (i, remainingBlocks) -> i < remainingBlocks / 2 ? 1 : (i >= remainingBlocks - 1 && rand.nextInt(2) == 0 ? -1  : 0), (i, length) -> true);
    }

    private List<BlockPos> generateTopBranch(StructurePlacement world, RandomSource rand, BlockPos start, int dir) {
        List<BlockPos> branch = this.generateBranchPositions(rand, start, dir, 5 + rand.nextInt(5), 0.1D, 0.2D, (i, remainingBlocks) -> i < remainingBlocks - 1 ? 1 : 0, (i, length) -> i >= length - 1);
        for(BlockPos pos : branch) {
            world.setBlock(pos, this.log);
        }
        return branch;
    }

    public List<BlockPos> generateBranchPositions(RandomSource rand, BlockPos start, int dir, int length, double defaultCurveWeight, double directedCurveWeight,
            BiFunction<Integer, Double, Integer> heightFunction, BiFunction<Integer, Double, Boolean> forceMoveFunction) {
        double remainingBlocks = length;

        List<BlockPos> branchBlocks = new ArrayList<>(length);

        BlockPos branch = start;

        double rx = rand.nextDouble() * defaultCurveWeight * 2 - defaultCurveWeight;
        double rz = rand.nextDouble() * defaultCurveWeight * 2 - defaultCurveWeight;

        int[] offset = this.getDirOffset(dir);

        if(offset[0] != 0) {
            rx = offset[0] * directedCurveWeight;
        }

        if(offset[1] != 0) {
            rz = offset[1] * directedCurveWeight;
        }

        branchBlocks.add(branch);

        for(int i = 0; i < remainingBlocks; i++) {
            int xo = rand.nextDouble() < Math.abs(rx) ? (int)Math.signum(rx) : 0;
            int zo = rand.nextDouble() < Math.abs(rz) ? (int)Math.signum(rz) : 0;
            if(zo == 0 && xo == 0 && forceMoveFunction.apply(i, remainingBlocks)) {
                if(rand.nextDouble() * Math.abs(rx) > rand.nextDouble() * Math.abs(rz)) {
                    xo = (int)Math.signum(rx);
                } else {
                    zo = (int)Math.signum(rz);
                }
            }
            if(Math.abs(xo) == Math.abs(zo) && xo != 0) {
                remainingBlocks -= 0.414D; //sqrt(2)-1
            }
            branch = branch.offset(xo, heightFunction.apply(i, remainingBlocks), zo);

            branchBlocks.add(branch);
        }

        return branchBlocks;
    }

    private void generateBranchLeaves(StructurePlacement world, RandomSource rand, BlockPos start, List<BlockPos> branchBlocks) {
        for(BlockPos branchBlock : branchBlocks) {
            int dist = (int) Math.sqrt(branchBlock.distSqr(start));
            if(dist >= 2) {
                for(Direction side : LEAVES_OFFSETS) {
                    int leavesLength = 3 + (rand.nextInt(5) == 0 ? rand.nextInt(dist + 1) : rand.nextInt(dist / 2 + 1));
                    for(int yo = 0; yo > -leavesLength; yo--) {
                        BlockPos leafPos = branchBlock.relative(side).offset(0, yo, 0);
                        BlockState state;
                        if(yo == 0) {
                            state = this.leavesTop;
                        } else {
                            state = this.leavesMiddle;
                        }
                        if(world.isAirBlock(leafPos)) {
                            if(yo == -leavesLength + 1 || (yo < -1 && !world.isAirBlock(leafPos.below()))) {
                                state = this.leavesBottom;
                                world.setBlock(leafPos, state);
                                break;
                            } else {
                                world.setBlock(leafPos, state);
                            }
                        } else {
                            break;
                        }
                    }
                }
            }
        }
    }

}

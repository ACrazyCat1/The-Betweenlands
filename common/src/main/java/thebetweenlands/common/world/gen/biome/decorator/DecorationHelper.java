package thebetweenlands.common.world.gen.biome.decorator;
import thebetweenlands.common.block.terrain.BlockWisp;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import thebetweenlands.common.block.WaterloggableBlock;
import thebetweenlands.common.block.plant.BetweenlandsPlantBlock;
import thebetweenlands.common.block.plant.StackableAquaticPlantBlock;
import thebetweenlands.common.block.terrain.BetweenstonePebblePileBlock;
import thebetweenlands.common.block.plant.SwampReedBlock;
import thebetweenlands.common.block.terrain.BlockCragrock;
import thebetweenlands.common.fluid.BetweenlandsLiquid;
import thebetweenlands.common.world.gen.feature.WorldGenFluidPool;
import thebetweenlands.common.world.gen.feature.WorldGenPlantCluster;
import static thebetweenlands.common.world.gen.biome.decorator.BiomeDecoratorBetweenlands.state;
import static thebetweenlands.common.world.gen.biome.decorator.DecoratorPositionProvider.*;
import static thebetweenlands.common.world.gen.feature.structure.SurfaceType.*;

final class DecorationHelper {
    private DecorationHelper() {}

    static boolean plantSoil(BlockState ground) {
        return ground.is(BetweenlandsPlantBlock.PLANT_SOIL) || DIRT.matches(ground)
                || ground.is(state("giant_root").getBlock()) || ground.getBlock() instanceof BlockCragrock
                && ground.getValue(BlockCragrock.VARIANT) != 0;
    }

    static boolean plantCluster(DecoratorPositionProvider decorator, String block, int radius, int attempts, boolean underwater) {
        var pos = decorator.randomPos(8, underwater);
        var world = decorator.world();
        var ground = world.getBlockState(pos.below());
        boolean mushroom = block.equals("flat_head_mushroom") || block.equals("black_hat_mushroom");
        boolean valid = underwater ? isWater(world.getBlockState(pos)) && DIRT.matches(ground)
                : world.isEmptyBlock(pos) && (mushroom ? !ground.isAir() : plantSoil(ground));
        return valid && WorldGenPlantCluster.generate(world, decorator.random(), pos, state(block), radius, attempts, underwater);
    }

    static boolean doublePlant(DecoratorPositionProvider decorator, String name) {
        var pos = decorator.randomPos(8, false);
        var world = decorator.world();
        if (!world.isEmptyBlock(pos) || !world.isEmptyBlock(pos.above()) || !plantSoil(world.getBlockState(pos.below()))) return false;
        DoublePlantBlock.placeAt(world, state(name), pos, 2 | 16);
        return true;
    }

    static boolean generateStagnantWaterPool(DecoratorPositionProvider decorator) {
        var pos = decorator.randomPos(8, 6, 6 + CAVE_START / 2);
        return UNDERGROUND.matches(decorator.world().getBlockState(pos))
                && WorldGenFluidPool.generate(decorator, pos, BetweenlandsLiquid.STAGNANT_WATER, 0);
    }

    static boolean generateTarPoolSurface(DecoratorPositionProvider decorator) {
        var pos = decorator.randomPos(8, 6, 6 + LAYER_HEIGHT + 20);
        var substrate = decorator.world().getBlockState(pos);
        return (UNDERGROUND.matches(substrate) || MIXED_GROUND.matches(substrate))
                && WorldGenFluidPool.generate(decorator, pos, BetweenlandsLiquid.TAR, CAVE_START + 5);
    }

    static boolean isWater(BlockState state) {
        return state.is(Blocks.WATER) || state.is(BiomeDecoratorBetweenlands.state("swamp_water").getBlock());
    }

    static boolean floatingFlower(DecoratorPositionProvider decorator, String name) {
        var pos = decorator.randomPos(8, true);
        var world = decorator.world();
        if (!world.isEmptyBlock(pos) || !isWater(world.getBlockState(pos.below()))
                || !DIRT.matches(world.getBlockState(pos.below(2)))) return false;
        decorator.setBlock(pos.below(), WaterloggableBlock.withWater(state(name + "_stalk"), world.getFluidState(pos.below())));
        return decorator.setBlock(pos, state(name + "_flower"));
    }

    enum Stack { SWAMP_REED, BLADDERWORT, WATER_ROOTS, KELP, ROOTS }

    static boolean generateStackCluster(DecoratorPositionProvider decorator, Stack type) {
        var world = decorator.world();
        var origin = decorator.randomPos(10, type != Stack.ROOTS);
        var ground = world.getBlockState(origin.below());
        boolean valid = switch (type) {
            case ROOTS -> world.isEmptyBlock(origin) && plantSoil(ground);
            case SWAMP_REED -> reedCanGrow(decorator, origin);
            default -> isWater(world.getBlockState(origin)) && DIRT.matches(ground);
        };
        if (!valid) return false;
        origin = decorator.findClusterGround(origin);
        var random = decorator.random();
        boolean generated = false;
        for (int i = 0; i < 128; i++) {
            var pos = origin.offset(random.nextInt(10) - random.nextInt(10), random.nextInt(8) - random.nextInt(8),
                    random.nextInt(10) - random.nextInt(10));
            if (!decorator.canWrite(pos)) continue;
            var soil = world.getBlockState(pos);
            if (type == Stack.ROOTS && MIXED_GROUND.matches(soil) || type == Stack.SWAMP_REED && reedCanGrow(decorator, pos)
                    || type != Stack.ROOTS && type != Stack.SWAMP_REED && isWater(world.getBlockState(pos.above()))
                    && (type == Stack.WATER_ROOTS ? MIXED_GROUND.matches(soil) : DIRT.matches(soil))) {
                generated |= generateStack(decorator, pos.above(), type);
            }
        }
        return generated;
    }

    private static boolean reedCanGrow(DecoratorPositionProvider decorator, BlockPos pos) {
        var world = decorator.world();
        var soil = world.getBlockState(pos);
        var above = pos.above();
        if (soil.is(state("mud").getBlock()) && isWater(world.getBlockState(above)) && world.isEmptyBlock(above.above())) {
            return true;
        }
        return MIXED_GROUND.matches(soil) && world.isEmptyBlock(above)
                && state("swamp_reed").canSurvive(world, above);
    }

    private static boolean generateStack(DecoratorPositionProvider decorator, BlockPos pos, Stack type) {
        var world = decorator.world();
        var random = decorator.random();
        int height;
        if (type == Stack.SWAMP_REED) {
            height = random.nextInt(4) + 2;
        } else if (type == Stack.ROOTS) {
            int clearance = 0;
            while (clearance < 6 && world.isEmptyBlock(pos.above(clearance))) clearance++;
            if (clearance < 2) return false;
            height = random.nextInt(clearance) + 1 + random.nextInt(4);
        } else {
            int depth = 0;
            while (depth < 128 && isWater(world.getBlockState(pos.above(depth)))) depth++;
            if (depth == 128) return false;
            if (type == Stack.KELP) {
                if (depth < 2) return false;
                height = random.nextInt(Math.min(depth, 7)) + 1;
            } else {
                if (!world.isEmptyBlock(pos.above(depth)) || !world.isEmptyBlock(pos.above(depth + 1))) return false;
                if (type == Stack.BLADDERWORT && depth < 4 || depth == 0) return false;
                height = type == Stack.BLADDERWORT ? depth + 1 : random.nextInt(depth) + 1 + random.nextInt(4);
            }
        }
        boolean generated = false;
        for (int i = 0; i < height; i++) {
            var target = pos.above(i);
            var previous = world.getBlockState(target);
            boolean wet = isWater(previous);
            if (!wet && !previous.isAir() && type != Stack.ROOTS) break;
            var placement = switch (type) {
                case ROOTS, WATER_ROOTS -> WaterloggableBlock.withWater(state("root"), previous.getFluidState());
                case SWAMP_REED -> SwampReedBlock.placementState(previous, world.getBlockState(target.above()));
                case BLADDERWORT -> wet ? WaterloggableBlock.withWater(state("bladderwort_stalk"), previous.getFluidState())
                        : state("bladderwort_flower");
                case KELP -> WaterloggableBlock.withWater(state("swamp_kelp"), previous.getFluidState());
            };
            boolean placed = decorator.setBlock(target, placement);
            if (placed && i > 0 && (type == Stack.SWAMP_REED || placement.getBlock() instanceof StackableAquaticPlantBlock)) {
                var below = world.getBlockState(target.below());
                if (below.getBlock() instanceof SwampReedBlock) {
                    decorator.setBlock(target.below(), below.setValue(SwampReedBlock.TOP, false));
                } else if (below.getBlock() instanceof StackableAquaticPlantBlock) {
                    decorator.setBlock(target.below(), below.setValue(StackableAquaticPlantBlock.TOP, false));
                }
            }
            generated |= placed;
        }
        return generated;
    }

    enum GroundCover { MOSS, LICHEN, BARNACLE, PEBBLE, WATER_PEBBLE }

    static boolean generateGroundCover(DecoratorPositionProvider decorator, GroundCover cover) {
        var pos = decorator.randomPos(8, false);
        var world = decorator.world();
        var ground = world.getBlockState(pos.below());
        if (!world.isEmptyBlock(pos)) return false;
        boolean valid = switch (cover) {
            case PEBBLE -> MIXED_GROUND.matches(ground) || UNDERGROUND.matches(ground);
            case WATER_PEBBLE -> MIXED_GROUND.matches(ground);
            default -> ground.isCollisionShapeFullBlock(world, pos.below());
        };
        return valid && generateGroundCover(decorator, cover, pos, 8,
                cover == GroundCover.PEBBLE || cover == GroundCover.WATER_PEBBLE ? 128 : 256);
    }

    static boolean generateGroundCover(DecoratorPositionProvider decorator, GroundCover cover, BlockPos origin, int radius, int attempts) {
        var world = decorator.world();
        var random = decorator.random();
        origin = decorator.findClusterGround(origin);
        var state = state(switch (cover) {
            case MOSS -> "moss";
            case LICHEN -> "lichen";
            case BARNACLE -> "barnacle_1_2";
            case PEBBLE, WATER_PEBBLE -> "betweenstone_pebble_pile";
        });
        boolean generated = false;
        int vertical = radius / 2 + 1;
        for (int i = 0; i < attempts; i++) {
            var pos = origin.offset(random.nextInt(radius) - random.nextInt(radius), random.nextInt(vertical) - random.nextInt(vertical),
                    random.nextInt(radius) - random.nextInt(radius));
            if (!decorator.canWrite(pos)) continue;
            boolean wet = cover == GroundCover.BARNACLE || cover == GroundCover.WATER_PEBBLE;
            var previous = world.getBlockState(pos);
            if (wet ? !isWater(previous) : !previous.isAir()) continue;
            var placement = WaterloggableBlock.withWater(state, previous.getFluidState());
            if (cover == GroundCover.PEBBLE || cover == GroundCover.WATER_PEBBLE) {
                var below = pos.below();
                if (world.getBlockState(below).isFaceSturdy(world, below, Direction.UP)) {
                    generated |= decorator.setBlock(pos, BetweenstonePebblePileBlock.generatedState(placement, random));
                }
            } else {
                var facing = Direction.from3DDataValue(random.nextInt(6));
                var support = pos.relative(facing.getOpposite());
                var face = facing.getAxis().isVertical() ? Direction.UP : facing;
                if (decorator.canWrite(support) && world.getBlockState(support).isFaceSturdy(world, support, face)) {
                    generated |= decorator.setBlock(pos, placement.trySetValue(BlockStateProperties.FACING, facing));
                }
            }
        }
        return generated;
    }

    static boolean generateWisp(DecoratorPositionProvider decorator) {
        var pos = decorator.randomPos(8, false);
        var world = decorator.world();
        if (!world.isEmptyBlock(pos) || !isWater(world.getBlockState(pos.below()))) return false;
        var wisp = state("wisp").setValue(BlockWisp.COLOR, decorator.random().nextInt(4));
        if (!decorator.setBlock(pos, wisp)) return false;
        world.scheduleTick(pos, wisp.getBlock(), 40);
        return true;
    }

    static boolean generateFallenLeaves(DecoratorPositionProvider decorator) {
        var world = decorator.world();
        var random = decorator.random();
        boolean generated = false;
        for (int x = 0; x < 32; x++) {
            for (int z = 0; z < 32; z++) {
                var base = decorator.chunk().getWorldPosition().offset(x, 0, z);
                var top = base.atY(decorator.height(base.getX(), base.getZ()) - 1);
                if (!world.getBlockState(top).is(BlockTags.LEAVES)) continue;
                boolean hasLeaves = true;
                for (int down = 1; down <= 128 && top.getY() - down > CAVE_START; down++) {
                    var pos = top.below(down);
                    var ground = world.getBlockState(pos);
                    if (ground.is(BlockTags.LEAVES)) {
                        hasLeaves = true;
                    } else {
                        if (hasLeaves && (plantSoil(ground) || ground.is(state("log_weedwood").getBlock()))
                                && world.isEmptyBlock(pos.above()) && random.nextInt(3) == 0) {
                            generated |= decorator.setBlock(pos.above(), state("fallen_leaves"));
                        }
                        if (ground.canOcclude()) hasLeaves = false;
                    }
                }
            }
        }
        return generated;
    }
}

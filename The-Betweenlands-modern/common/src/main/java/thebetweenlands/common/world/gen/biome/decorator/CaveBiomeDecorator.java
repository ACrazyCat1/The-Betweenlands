package thebetweenlands.common.world.gen.biome.decorator;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;
import net.minecraft.world.RandomizableContainer;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.synth.SimplexNoise;
import net.minecraft.world.level.storage.loot.LootTable;
import thebetweenlands.common.block.terrain.BlockStalactite;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.block.container.BlockLootVessel;
import thebetweenlands.common.block.plant.HangingPlantBlock;
import thebetweenlands.common.block.terrain.BlockHanger;
import thebetweenlands.common.world.gen.feature.WorldGenCaveGrass;
import thebetweenlands.common.world.gen.feature.WorldGenCaveHangers;
import thebetweenlands.common.world.gen.feature.WorldGenCaveMoss;
import thebetweenlands.common.world.gen.feature.WorldGenCaveThorns;
import thebetweenlands.common.world.gen.feature.WorldGenSimulacrum;
import thebetweenlands.util.CubicBezier;
import static thebetweenlands.common.world.gen.biome.decorator.BiomeDecoratorBetweenlands.state;
import static thebetweenlands.common.world.gen.biome.decorator.DecoratorPositionProvider.*;

final class CaveBiomeDecorator {
    private static final CubicBezier SPELEOTHEM = new CubicBezier(0, 0.5F, 1, 0.2F);
    private static final CubicBezier POTS = new CubicBezier(0, 1, 0, 1);
    private static final CubicBezier THORNS = new CubicBezier(1, 0.5F, 1, -0.25F);
    private static final CubicBezier MOSS = new CubicBezier(0.5F, 1, 0.8F, 1);
    private static final CubicBezier HANGERS = new CubicBezier(0.8F, 1, 0.5F, 0);
    private static final CubicBezier GRASS = new CubicBezier(0.25F, 1, 0.9F, 1);
    private static final ResourceKey<LootTable> CAVE_POT = ResourceKey.create(Registries.LOOT_TABLE,
            BlockRegistry.id("loot/cave_pot"));
    private static final WorldGenCaveGrass CAVE_GRASS = new WorldGenCaveGrass(() -> state("cave_grass").getBlock());
    private static final WorldGenCaveMoss CAVE_MOSS = new WorldGenCaveMoss(() -> (HangingPlantBlock) state("cave_moss").getBlock());
    private static final WorldGenCaveHangers CAVE_HANGERS = new WorldGenCaveHangers(() -> (BlockHanger) state("hanger").getBlock());
    private static final WorldGenCaveThorns CAVE_THORNS = new WorldGenCaveThorns();

    private CaveBiomeDecorator() {}

    static boolean populateCaves(DecoratorPositionProvider decorator) {
        var world = decorator.world();
        var random = decorator.random();
        var noise = new SimplexNoise(new LegacyRandomSource(world.getSeed() ^ 0x6A1931L));
        var chunk = decorator.chunk();
        int extra = (int) ((noise.getValue(chunk.getMinBlockX() * 0.03, chunk.getMinBlockZ() * 0.03) * 0.5 + 0.5) * 25);
        boolean generated = decorator.generate(2 + extra, () -> generateSpeleothemCluster(decorator));
        generated |= decorator.generate(random.nextInt(3) == 0 ? 2 : 1, () -> generateCavePots(decorator));
        generated |= decorator.generate(100, () -> generateLyestone(decorator));
        generated |= decorator.generate(140, () -> CAVE_THORNS.generate(world, random, position(decorator, 8, THORNS, LAYER_HEIGHT)));
        generated |= decorator.generate(120, () -> CAVE_MOSS.generate(world, random, position(decorator, 8, MOSS, LAYER_HEIGHT)));
        generated |= decorator.generate(120, () -> CAVE_HANGERS.generate(world, random, position(decorator, 9, HANGERS, LAYER_HEIGHT)));
        generated |= decorator.generate(25, () -> DecorationHelper.generateGroundCover(decorator,
                DecorationHelper.GroundCover.MOSS, position(decorator, 8, MOSS, CAVE_START), 4, 80));
        generated |= decorator.generate(5, () -> DecorationHelper.generateGroundCover(decorator,
                DecorationHelper.GroundCover.LICHEN, position(decorator, 8, MOSS, CAVE_START), 3, 40));
        generated |= decorator.generate(120, () -> CAVE_GRASS.generate(world, random, position(decorator, 8, GRASS, PITSTONE_HEIGHT)));
        generated |= decorator.generate(5, () -> WorldGenSimulacrum.generate(decorator, WorldGenSimulacrum.Kind.DEEPMAN));
        generated |= decorator.generate(0.6F, () -> WorldGenSimulacrum.generate(decorator, WorldGenSimulacrum.Kind.LAKE_CAVERN));
        generated |= decorator.generate(8, () -> DecorationHelper.generateGroundCover(decorator,
                DecorationHelper.GroundCover.PEBBLE, position(decorator, 8, POTS, CAVE_START), 8, 128));
        generated |= decorator.generate(8, () -> DecorationHelper.generateGroundCover(decorator,
                DecorationHelper.GroundCover.WATER_PEBBLE, position(decorator, 8, POTS, CAVE_START), 8, 128));
        return generated;
    }

    private static BlockPos position(DecoratorPositionProvider decorator, int padding, CubicBezier distribution, int maxY) {
        int x = decorator.randomX(padding);
        float bias = distribution.eval(decorator.random().nextFloat());
        int y = (int) (bias * (maxY - CAVE_WATER_HEIGHT) + CAVE_WATER_HEIGHT + 0.5F);
        return new BlockPos(x, y, decorator.randomZ(padding));
    }

    private static boolean generateSpeleothemCluster(DecoratorPositionProvider decorator) {
        var random = decorator.random();
        var center = position(decorator, 8, SPELEOTHEM, LAYER_HEIGHT);
        boolean generated = false;
        for (int i = 0; i < 35; i++) {
            var pos = center.offset(random.nextInt(7) - 3, random.nextInt(7) - 3, random.nextInt(7) - 3);
            generated |= generateSpeleothem(decorator, pos);
        }
        return generated;
    }

    private static boolean generateSpeleothem(DecoratorPositionProvider decorator, BlockPos pos) {
        var world = decorator.world();
        var stone = state("betweenstone").getBlock();
        if (!world.isEmptyBlock(pos) || !world.getBlockState(pos.above()).is(stone)) return false;
        int height = 1;
        while (pos.getY() - height >= world.getMinBuildHeight() && world.isEmptyBlock(pos.below(height))) height++;
        if (height < 3) return false;
        boolean stalagmite = world.getBlockState(pos.below(height)).is(stone);
        int length = decorator.random().nextInt(height < 11 ? height / 2 : 5) + 1;
        var rock = state("stalactite");
        int lowerLength = stalagmite ? (length == height / 2 ? length : length - 1) : 0;
        boolean merged = length + lowerLength == height;
        for (int i = 0; i < length; i++) {
            decorator.setBlock(pos.below(i), BlockStalactite.segment(rock, Direction.DOWN, i, length, merged));
            if (i < lowerLength) {
                decorator.setBlock(pos.below(height - i - 1),
                        BlockStalactite.segment(rock, Direction.UP, i, lowerLength, merged));
            }
        }
        return true;
    }

    private static boolean generateCavePots(DecoratorPositionProvider decorator) {
        var pos = position(decorator, 8, POTS, CAVE_START - 5);
        if (pos.getY() > 70) return false;
        var world = decorator.world();
        var random = decorator.random();
        var stone = state("betweenstone").getBlock();
        var pitstone = state("pitstone").getBlock();
        var pot = state("loot_pot");
        boolean generated = false;
        for (int x = -2; x <= 2; x++) {
            for (int z = -2; z <= 2; z++) {
                for (int y = -1; y <= 1; y++) {
                    if (random.nextInt(Mth.ceil(Math.sqrt(x * x + y * y + z * z) / 1.4) + 1) != 0) continue;
                    var target = pos.offset(x, y, z);
                    var ground = world.getBlockState(target.below());
                    if (!world.isEmptyBlock(target) || !(ground.is(stone) || ground.is(pitstone))) continue;
                    var vessel = pot.setValue(BlockLootVessel.VARIANT, random.nextInt(3))
                            .setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.NORTH);
                    if (decorator.setBlock(target, vessel) && world.getBlockEntity(target) instanceof RandomizableContainer loot) {
                        loot.setLootTable(CAVE_POT, random.nextLong());
                        loot.setChanged();
                        generated = true;
                    }
                }
            }
        }
        return generated;
    }

    private static boolean generateLyestone(DecoratorPositionProvider decorator) {
        var random = decorator.random();
        int x = decorator.randomX(8);
        int y = CAVE_START - random.nextInt(CAVE_START - PITSTONE_HEIGHT);
        var pos = new BlockPos(x, y, decorator.randomZ(8));
        var limestone = state("limestone").getBlock();
        var world = decorator.world();
        if (!world.getBlockState(pos).is(limestone) || !world.isEmptyBlock(pos.above()) || random.nextInt(6) != 0) return false;
        boolean generated = false;
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                for (int dy = -1; dy <= 1; dy++) {
                    if (random.nextInt(Mth.ceil(Math.sqrt(dx * dx + dy * dy + dz * dz) / 1.4) + 1) != 0) continue;
                    var target = pos.offset(dx, dy, dz);
                    if (world.isEmptyBlock(target.above()) && world.getBlockState(target).is(limestone)) {
                        generated |= decorator.setBlock(target, state("lyestone"));
                    }
                }
            }
        }
        return generated;
    }
}

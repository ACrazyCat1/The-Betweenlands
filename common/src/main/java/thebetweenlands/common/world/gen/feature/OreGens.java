package thebetweenlands.common.world.gen.feature;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import thebetweenlands.common.block.WaterloggableBlock;
import thebetweenlands.common.block.terrain.BlockLifeCrystalStalactite;
import thebetweenlands.common.block.terrain.BlockStalactite;
import thebetweenlands.common.world.gen.biome.decorator.DecoratorPositionProvider;
import thebetweenlands.common.world.gen.feature.structure.LegacyStructureSites;
import static thebetweenlands.common.world.gen.biome.decorator.BiomeDecoratorBetweenlands.state;
import static thebetweenlands.common.world.gen.biome.decorator.DecoratorPositionProvider.*;

public final class OreGens {
    private OreGens() {}

    public static boolean generateOres(DecoratorPositionProvider decorator) {
        var betweenstone = state("betweenstone").getBlock();
        var pitstone = state("pitstone").getBlock();
        boolean generated = generateOre(decorator, 22, "sulfur_ore", betweenstone, 14, PITSTONE_HEIGHT, 128);
        generated |= generateOre(decorator, 6, "syrmorite_ore", betweenstone, 7, PITSTONE_HEIGHT + 40, CAVE_START - 5);
        generated |= generateOre(decorator, 5, "slimy_bone_ore", betweenstone, 11, PITSTONE_HEIGHT, 128);
        generated |= generateOre(decorator, 4.5F, "octine_ore", betweenstone, 6, PITSTONE_HEIGHT, CAVE_START - 40);
        generated |= generateOre(decorator, 4, "swamp_dirt", betweenstone, 25, PITSTONE_HEIGHT, CAVE_START - 15);
        generated |= generateOre(decorator, 0.2F, "limestone", betweenstone, 100, PITSTONE_HEIGHT, CAVE_START - 15);
        generated |= generateOre(decorator, 1, "valonite_ore", pitstone, 5, 0, PITSTONE_HEIGHT);
        generated |= generateOre(decorator, 3, "scabyst_ore", pitstone, 6, 0, PITSTONE_HEIGHT);

        int crystals = LegacyStructureSites.attempts(70, decorator.random());
        for (int i = 0; i < crystals; i++) {
            generated |= generateLifeCrystal(decorator, decorator.randomPos(2, 0, CAVE_WATER_HEIGHT), pitstone);
        }
        return generateMiddleGems(decorator) || generated;
    }

    private static boolean generateOre(DecoratorPositionProvider decorator, float frequency, String ore, Block replace,
            int size, int minY, int maxY) {
        var oreState = state(ore);
        int count = LegacyStructureSites.attempts(frequency, decorator.random());
        boolean generated = false;
        for (int i = 0; i < count; i++) {
            var pos = decorator.randomPos(12, minY, maxY);
            generated |= WorldGenBLMinable.generate(decorator, pos, oreState, replace, size);
        }
        return generated;
    }

    private static boolean generateLifeCrystal(DecoratorPositionProvider decorator, BlockPos pos, Block pitstone) {
        var world = decorator.world();
        var random = decorator.random();
        var water = state("swamp_water").getBlock();
        if (!world.getBlockState(pos).is(water) || !world.getBlockState(pos.below()).is(pitstone)) return false;

        boolean hasOre = random.nextInt(36) == 0;
        int height = 1;
        while (world.getBlockState(pos.above(height)).is(water) && height < 8) height++;
        height--;
        if (height < 2) return false;
        height = random.nextInt(Math.min(height - 1, 6)) + 2;
        int oreBlock = random.nextInt(height);
        var stalactite = state("life_crystal_stalactite");
        for (int i = 0; i <= height; i++) {
            boolean ore = hasOre && (i == oreBlock || random.nextInt(18) == 0);
            var target = pos.above(i);
            var segment = BlockStalactite.segment(stalactite, Direction.UP, i, height + 1, false);
            var placement = WaterloggableBlock.withWater(segment, world.getFluidState(target));
            decorator.setBlock(target, placement.setValue(BlockLifeCrystalStalactite.ORE, ore));
        }
        return true;
    }

    private static boolean generateMiddleGems(DecoratorPositionProvider decorator) {
        var world = decorator.world();
        var random = decorator.random();
        var water = state("swamp_water").getBlock();
        var mud = state("mud").getBlock();
        int cycles = random.nextInt(4) == 0 ? 1 + random.nextInt(3) : 0;
        for (int i = 0; i < cycles; i++) {
            if (random.nextInt(9 / cycles + 1) != 0) continue;
            int x = decorator.randomX(8);
            int z = decorator.randomZ(8);
            var surface = new BlockPos(x, decorator.height(x, z) - 1, z);
            BlockPos deposit = null;
            for (int offset = 0; offset < 16; offset++) {
                var pos = surface.above(offset);
                if (world.getBlockState(pos).is(water) && world.getBlockState(pos.below()).is(mud)) {
                    deposit = pos.below();
                    surface = deposit;
                }
            }
            if (deposit != null) {
                String gem = switch (random.nextInt(3)) {
                    case 0 -> "aqua_middle_gem_ore";
                    case 1 -> "crimson_middle_gem_ore";
                    default -> "green_middle_gem_ore";
                };
                return decorator.setBlock(deposit, state(gem));
            }
        }
        return false;
    }
}

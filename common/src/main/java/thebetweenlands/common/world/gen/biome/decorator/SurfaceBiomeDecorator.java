package thebetweenlands.common.world.gen.biome.decorator;
import thebetweenlands.common.world.gen.feature.WorldGenSimulacrum;
import static thebetweenlands.common.world.gen.biome.decorator.DecorationHelper.*;

final class SurfaceBiomeDecorator {
    private SurfaceBiomeDecorator() {}

    static boolean decorate(DecoratorPositionProvider decorator, String biome) {
        return switch (biome) {
            case "swamplands" -> swamplands(decorator);
            case "swamplands_clearing" -> swamplandsClearing(decorator);
            case "sludge_plains" -> sludgePlains(decorator);
            case "sludge_plains_clearing" -> sludgePlainsClearing(decorator);
            case "patchy_islands" -> patchyIslands(decorator);
            case "coarse_islands" -> coarseIslands(decorator);
            case "raised_isles" -> coarseIslands(decorator)
                    | decorator.generate(3, () -> WorldGenSimulacrum.generate(decorator, WorldGenSimulacrum.Kind.ROOTMAN));
            case "deep_waters" -> deepWaters(decorator);
            case "marsh_0", "marsh_1" -> marsh(decorator);
            default -> false;
        };
    }

    private static boolean swamplands(DecoratorPositionProvider decorator) {
        boolean generated = false;
        var trees = new TreeDecorator(decorator);
        generated |= decorator.generate(2.25F, () -> trees.generate(TreeDecorator.Tree.DEAD_TRUNK));
        generated |= decorator.generate(2, () -> trees.generate(TreeDecorator.Tree.ROTTEN_LOG));
        generated |= decorator.generate(8, () -> generateTarPoolSurface(decorator));
        generated |= decorator.generate(4, () -> trees.generate(TreeDecorator.Tree.HOLLOW_LOG));
        generated |= decorator.generate(80, () -> trees.generate(TreeDecorator.Tree.WEEDWOOD));
        generated |= decorator.generate(100, () -> trees.generate(TreeDecorator.Tree.NIBBLETWIG));
        generated |= decorator.generate(35, () -> trees.generate(TreeDecorator.Tree.BUSH));
        generated |= decorator.generate(4, () -> trees.generate(TreeDecorator.Tree.RUBBER));
        generated |= decorator.generate(8, () -> trees.generate(TreeDecorator.Tree.SAP));
        generated |= decorator.generate(3, () -> plantCluster(decorator, "venus_fly_trap", 5, 64, false));
        generated |= decorator.generate(4, () -> doublePlant(decorator, "pitcher_plant"));
        generated |= decorator.generate(90, () -> generateStackCluster(decorator, Stack.SWAMP_REED));
        generated |= decorator.generate(26, () -> plantCluster(decorator, "swamp_plant", 8, 256, false));
        generated |= decorator.generate(150, () -> plantCluster(decorator, "swamp_tallgrass", 8, 128, false));
        generated |= decorator.generate(120, () -> doublePlant(decorator, "swamp_double_tallgrass"));
        generated |= decorator.generate(12, () -> plantCluster(decorator, "flat_head_mushroom", 5, 40, false));
        generated |= decorator.generate(12, () -> plantCluster(decorator, "black_hat_mushroom", 5, 40, false));
        generated |= decorator.generate(18, () -> doublePlant(decorator, "volarpad"));
        generated |= decorator.generate(5, () -> plantCluster(decorator, "cattail", 8, 128, false));
        generated |= decorator.generate(20, () -> doublePlant(decorator, "tall_cattail"));
        generated |= decorator.generate(6, () -> plantCluster(decorator, "nettle", 3, 128, false));
        generated |= decorator.generate(40, () -> generateGroundCover(decorator, GroundCover.MOSS));
        generated |= decorator.generate(1, () -> generateFallenLeaves(decorator));
        generated |= decorator.generate(4, () -> generateGroundCover(decorator, GroundCover.PEBBLE));
        generated |= decorator.generate(10, () -> generateGroundCover(decorator, GroundCover.WATER_PEBBLE));
        return generated;
    }

    private static boolean swamplandsClearing(DecoratorPositionProvider decorator) {
        boolean generated = false;
        generated |= decorator.generate(3, () -> plantCluster(decorator, "venus_fly_trap", 5, 64, false));
        generated |= decorator.generate(4, () -> doublePlant(decorator, "pitcher_plant"));
        generated |= decorator.generate(10, () -> plantCluster(decorator, "swamp_plant", 8, 256, false));
        generated |= decorator.generate(15, () -> plantCluster(decorator, "swamp_tallgrass", 8, 128, false));
        generated |= decorator.generate(5, () -> plantCluster(decorator, "flat_head_mushroom", 5, 40, false));
        generated |= decorator.generate(5, () -> plantCluster(decorator, "black_hat_mushroom", 5, 40, false));
        generated |= decorator.generate(5, () -> plantCluster(decorator, "cattail", 8, 128, false));
        generated |= decorator.generate(5, () -> generateGroundCover(decorator, GroundCover.MOSS));
        generated |= decorator.generate(6, () -> generateGroundCover(decorator, GroundCover.PEBBLE));
        generated |= decorator.generate(8, () -> generateGroundCover(decorator, GroundCover.WATER_PEBBLE));
        return generated;
    }

    private static boolean sludgePlains(DecoratorPositionProvider decorator) {
        boolean generated = false;
        var trees = new TreeDecorator(decorator);
        generated |= decorator.generate(4, () -> trees.generate(TreeDecorator.Tree.ROTTEN_WEEDWOOD));
        generated |= decorator.generate(60, () -> generateTarPoolSurface(decorator));
        generated |= decorator.generate(15, () -> trees.generate(TreeDecorator.Tree.HOLLOW_LOG));
        generated |= decorator.generate(50, () -> plantCluster(decorator, "sludgecreep", 8, 128, false));
        generated |= decorator.generate(10, () -> plantCluster(decorator, "dead_weedwood_bush", 8, 128, false));
        generated |= decorator.generate(0.8F, () -> generateStackCluster(decorator, Stack.ROOTS));
        return generated;
    }

    private static boolean sludgePlainsClearing(DecoratorPositionProvider decorator) {
        boolean generated = false;
        var trees = new TreeDecorator(decorator);
        generated |= decorator.generate(15, () -> trees.generate(TreeDecorator.Tree.HOLLOW_LOG));
        generated |= decorator.generate(50, () -> plantCluster(decorator, "sludgecreep", 8, 128, false));
        generated |= decorator.generate(10, () -> plantCluster(decorator, "dead_weedwood_bush", 8, 128, false));
        generated |= decorator.generate(0.8F, () -> generateStackCluster(decorator, Stack.ROOTS));
        return generated;
    }

    private static boolean patchyIslands(DecoratorPositionProvider decorator) {
        boolean generated = false;
        var trees = new TreeDecorator(decorator);
        generated |= decorator.generate(5, () -> trees.generate(TreeDecorator.Tree.HEARTHGROVE));
        generated |= decorator.generate(50, () -> trees.generate(TreeDecorator.Tree.WEEDWOOD));
        generated |= decorator.generate(10, () -> trees.generate(TreeDecorator.Tree.SAP));
        generated |= decorator.generate(5, () -> plantCluster(decorator, "cattail", 8, 128, false));
        generated |= decorator.generate(50, () -> doublePlant(decorator, "tall_cattail"));
        generated |= decorator.generate(8, () -> trees.generate(TreeDecorator.Tree.MUSHROOM));
        generated |= decorator.generate(90, () -> plantCluster(decorator, "swamp_tallgrass", 8, 128, false));
        generated |= decorator.generate(20, () -> generateStackCluster(decorator, Stack.SWAMP_REED));
        generated |= decorator.generate(0.4F, () -> plantCluster(decorator, "mire_coral", 4, 10, true));
        generated |= decorator.generate(25, () -> generateGroundCover(decorator, GroundCover.MOSS));
        generated |= decorator.generate(1.5F, () -> plantCluster(decorator, "milkweed", 8, 128, false));
        generated |= decorator.generate(1.5F, () -> plantCluster(decorator, "shoots", 8, 128, false));
        generated |= decorator.generate(1.5F, () -> doublePlant(decorator, "cardinal_flower"));
        generated |= decorator.generate(1.5F, () -> plantCluster(decorator, "blue_eyed_grass", 8, 128, false));
        generated |= decorator.generate(1.5F, () -> plantCluster(decorator, "boneset", 8, 128, false));
        generated |= decorator.generate(6, () -> floatingFlower(decorator, "marsh_marigold"));
        generated |= decorator.generate(6, () -> floatingFlower(decorator, "golden_club"));
        generated |= decorator.generate(6, () -> floatingFlower(decorator, "bog_bean"));
        generated |= decorator.generate(4, () -> generateGroundCover(decorator, GroundCover.PEBBLE));
        generated |= decorator.generate(10, () -> generateGroundCover(decorator, GroundCover.WATER_PEBBLE));
        return generated;
    }

    private static boolean coarseIslands(DecoratorPositionProvider decorator) {
        boolean generated = false;
        var trees = new TreeDecorator(decorator);
        generated |= decorator.generate(25, () -> trees.generate(TreeDecorator.Tree.WEEDWOOD));
        generated |= decorator.generate(15, () -> trees.generate(TreeDecorator.Tree.SAP));
        generated |= decorator.generate(40, () -> trees.generate(TreeDecorator.Tree.BUSH));
        generated |= decorator.generate(10, () -> plantCluster(decorator, "cattail", 8, 128, false));
        generated |= decorator.generate(40, () -> plantCluster(decorator, "swamp_tallgrass", 8, 128, false));
        generated |= decorator.generate(1, () -> plantCluster(decorator, "nettle", 3, 128, false));
        generated |= decorator.generate(18, () -> doublePlant(decorator, "volarpad"));
        generated |= decorator.generate(15, () -> generateStackCluster(decorator, Stack.SWAMP_REED));
        generated |= decorator.generate(1, () -> plantCluster(decorator, "mire_coral", 4, 10, true));
        generated |= decorator.generate(1, () -> generateStackCluster(decorator, Stack.BLADDERWORT));
        generated |= decorator.generate(1, () -> generateStackCluster(decorator, Stack.WATER_ROOTS));
        generated |= decorator.generate(5, () -> plantCluster(decorator, "copper_iris", 8, 128, false));
        generated |= decorator.generate(5, () -> plantCluster(decorator, "blue_iris", 8, 128, false));
        generated |= decorator.generate(4, () -> generateStackCluster(decorator, Stack.KELP));
        generated |= decorator.generate(4, () -> generateGroundCover(decorator, GroundCover.PEBBLE));
        generated |= decorator.generate(10, () -> generateGroundCover(decorator, GroundCover.WATER_PEBBLE));
        return generated;
    }

    private static boolean deepWaters(DecoratorPositionProvider decorator) {
        boolean generated = false;
        generated |= decorator.generate(1, () -> generateWisp(decorator));
        generated |= decorator.generate(2, () -> generateStackCluster(decorator, Stack.BLADDERWORT));
        generated |= decorator.generate(5, () -> plantCluster(decorator, "mire_coral", 4, 10, true));
        generated |= decorator.generate(5, () -> plantCluster(decorator, "deep_water_coral", 4, 10, true));
        generated |= decorator.generate(240, () -> generateGroundCover(decorator, GroundCover.LICHEN));
        generated |= decorator.generate(5, () -> generateStackCluster(decorator, Stack.KELP));
        generated |= decorator.generate(25, () -> plantCluster(decorator, "water_weeds", 8, 128, true));
        generated |= decorator.generate(500, () -> generateGroundCover(decorator, GroundCover.BARNACLE));
        generated |= decorator.generate(50, () -> generateGroundCover(decorator, GroundCover.WATER_PEBBLE));
        return generated;
    }

    private static boolean marsh(DecoratorPositionProvider decorator) {
        boolean generated = false;
        var trees = new TreeDecorator(decorator);
        generated |= decorator.generate(1, () -> trees.generate(TreeDecorator.Tree.WEEDWOOD));
        generated |= decorator.generate(300, () -> doublePlant(decorator, "phragmites"));
        generated |= decorator.generate(5, () -> trees.generate(TreeDecorator.Tree.HOLLOW_LOG));
        generated |= decorator.generate(30, () -> plantCluster(decorator, "swamp_tallgrass", 8, 128, false));
        generated |= decorator.generate(5, () -> doublePlant(decorator, "sundew"));
        generated |= decorator.generate(2, () -> plantCluster(decorator, "nettle", 3, 128, false));
        generated |= decorator.generate(3, () -> doublePlant(decorator, "weeping_blue"));
        generated |= decorator.generate(4, () -> generateWisp(decorator));
        generated |= decorator.generate(2, () -> plantCluster(decorator, "arrow_arum", 8, 128, false));
        generated |= decorator.generate(2, () -> plantCluster(decorator, "pickerel_weed", 8, 128, false));
        generated |= decorator.generate(2, () -> plantCluster(decorator, "marsh_hibiscus", 8, 128, false));
        generated |= decorator.generate(2, () -> plantCluster(decorator, "marsh_mallow", 8, 128, false));
        generated |= decorator.generate(2, () -> plantCluster(decorator, "button_bush", 8, 128, false));
        generated |= decorator.generate(90, () -> plantCluster(decorator, "soft_rush", 8, 128, false));
        generated |= decorator.generate(40, () -> doublePlant(decorator, "broomsedge"));
        generated |= decorator.generate(5, () -> plantCluster(decorator, "bottle_brush_grass", 8, 128, false));
        generated |= decorator.generate(2, () -> generateGroundCover(decorator, GroundCover.PEBBLE));
        generated |= decorator.generate(4, () -> generateGroundCover(decorator, GroundCover.WATER_PEBBLE));
        return generated;
    }
}

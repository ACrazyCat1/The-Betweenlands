package thebetweenlands.common.world.gen.biome.decorator;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.synth.SimplexNoise;
import thebetweenlands.common.world.gen.feature.WorldGenBigBulbCappedMushroom;
import thebetweenlands.common.world.gen.feature.WorldGenRottenLogs;
import thebetweenlands.common.world.gen.feature.WorldGenRottenWeedwoodTree;
import thebetweenlands.common.world.gen.feature.WorldGenSmallHollowLog;
import thebetweenlands.common.world.gen.feature.WorldGenWeedwoodBush;
import thebetweenlands.common.world.gen.feature.structure.StructurePlacement;
import thebetweenlands.common.world.gen.feature.tree.WorldGenGiantTreeDead;
import thebetweenlands.common.world.gen.feature.tree.WorldGenHearthgroveTree;
import thebetweenlands.common.world.gen.feature.tree.WorldGenNibbletwigTree;
import thebetweenlands.common.world.gen.feature.tree.WorldGenRubberTree;
import thebetweenlands.common.world.gen.feature.tree.WorldGenSapTree;
import thebetweenlands.common.world.gen.feature.tree.WorldGenWeedwoodTree;
import static thebetweenlands.common.world.gen.biome.decorator.BiomeDecoratorBetweenlands.state;
import static thebetweenlands.common.world.gen.feature.structure.SurfaceType.*;

final class TreeDecorator {
    enum Tree {
        WEEDWOOD(14), HEARTHGROVE(12), NIBBLETWIG(10), ROTTEN_WEEDWOOD(14), BUSH(8), SAP(8), RUBBER(8),
        MUSHROOM(8), HOLLOW_LOG(8), ROTTEN_LOG(8), DEAD_TRUNK(8);

        final int padding;

        Tree(int padding) {
            this.padding = padding;
        }
    }

    private final DecoratorPositionProvider decorator;
    private final boolean shortTrees;

    TreeDecorator(DecoratorPositionProvider decorator) {
        this.decorator = decorator;
        var noise = new SimplexNoise(new LegacyRandomSource(decorator.world().getSeed() ^ 0x32B5E4L));
        var chunk = decorator.chunk();
        shortTrees = noise.getValue(chunk.getMinBlockX() * 0.01, chunk.getMinBlockZ() * 0.01) > -0.25;
    }

    boolean generate(Tree type) {
        if (!shortTrees && type.padding != 8) return false;
        var world = decorator.world();
        var random = decorator.random();
        var pos = decorator.randomPos(type.padding, false);
        var ground = world.getBlockState(pos.below());
        boolean air = world.isEmptyBlock(pos);
        boolean grass = ground.is(state("swamp_grass").getBlock()) || ground.is(Blocks.GRASS_BLOCK)
                || ground.is(Blocks.MYCELIUM) || ground.is(state("dead_grass").getBlock())
                || ground.is(state("dug_purified_swamp_grass").getBlock());
        boolean valid = switch (type) {
            case WEEDWOOD, HEARTHGROVE -> air && grass || DecorationHelper.isWater(world.getBlockState(pos)) && DIRT.matches(ground);
            case NIBBLETWIG -> air && grass;
            case ROTTEN_WEEDWOOD -> air && ground.is(state("mud").getBlock());
            case BUSH -> air && DecorationHelper.plantSoil(ground);
            case SAP, RUBBER, MUSHROOM -> air && (grass || DIRT.matches(ground));
            case HOLLOW_LOG, DEAD_TRUNK -> air && MIXED_GROUND.matches(ground);
            case ROTTEN_LOG -> MIXED_GROUND.matches(ground);
        };
        if (!valid) return false;
        var placement = new StructurePlacement(world);
        boolean generated = switch (type) {
            case WEEDWOOD -> new WorldGenWeedwoodTree().generate(placement, random, pos.below());
            case HEARTHGROVE -> new WorldGenHearthgroveTree().generate(placement, random, pos.below());
            case NIBBLETWIG -> new WorldGenNibbletwigTree().generate(placement, random, pos.below());
            case ROTTEN_WEEDWOOD -> new WorldGenRottenWeedwoodTree().generate(placement, random, pos.below());
            case BUSH -> new WorldGenWeedwoodBush().generate(placement, random, pos);
            case SAP -> new WorldGenSapTree().generate(placement, random, pos);
            case RUBBER -> new WorldGenRubberTree().generate(placement, random, pos);
            case MUSHROOM -> new WorldGenBigBulbCappedMushroom().generate(placement, random, pos);
            case HOLLOW_LOG -> new WorldGenSmallHollowLog().generate(placement, random, pos);
            case ROTTEN_LOG -> new WorldGenRottenLogs(random.nextInt(5) + 4, random.nextInt(3) + 2,
                    (byte) random.nextInt(2)).generate(placement, random, pos);
            case DEAD_TRUNK -> new WorldGenGiantTreeDead().generate(placement, random, pos.below(8 + random.nextInt(5)));
        };
        return generated && placement.commit();
    }
}

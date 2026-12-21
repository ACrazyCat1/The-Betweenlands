package thebetweenlands.common.registries;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import thebetweenlands.common.block.plant.BetweenlandsSaplingBlock;
import thebetweenlands.common.block.plant.HollowLogBlock;
import thebetweenlands.common.block.terrain.BetweenlandsLeavesBlock;
import thebetweenlands.common.block.terrain.BetweenlandsLogBlock;
import thebetweenlands.common.block.terrain.RubberLogBlock;
import thebetweenlands.common.block.terrain.SapLogBlock;
import thebetweenlands.common.world.gen.feature.tree.NibbletwigTree;
import thebetweenlands.common.world.gen.feature.tree.RubberTree;
import thebetweenlands.common.world.gen.feature.tree.SapTree;
import thebetweenlands.common.world.gen.feature.tree.WeedwoodTree;
import thebetweenlands.common.world.gen.feature.tree.WorldGenHearthgroveTree;
import thebetweenlands.common.world.gen.feature.structure.StructurePlacement;
import thebetweenlands.common.registries.BlockRegistry.Material;
import thebetweenlands.common.registries.BlockRegistry.Registrar;

final class TreeBlocks {
    private TreeBlocks() {
    }

    static void register(Registrar registrar) {
        registrar.register("log_sap", () -> new SapLogBlock(Material.WOOD.properties(2.0F, 2.0F)
                .ignitedByLava()), "log_sap");
        registrar.register("log_rubber", () -> new RubberLogBlock(Material.WOOD.properties(2.0F, 2.0F)
                .noOcclusion().ignitedByLava()), "log_rubber");
        registrar.register("sapling_sap", () -> new BetweenlandsSaplingBlock(saplingProperties(), SapTree::grow), "sapling_sap");
        registrar.register("sapling_rubber", () -> new BetweenlandsSaplingBlock(saplingProperties(), RubberTree::grow), "sapling_rubber");
        registrar.register("sapling_nibbletwig",
                () -> new BetweenlandsSaplingBlock(saplingProperties(), NibbletwigTree::grow), "sapling_nibbletwig");
        registrar.register("sapling_weedwood",
                () -> new BetweenlandsSaplingBlock(saplingProperties(), WeedwoodTree::grow), "sapling_weedwood");
        registrar.register("sapling_hearthgrove", () -> new BetweenlandsSaplingBlock(saplingProperties(), (level, random, pos) -> {
            StructurePlacement placement = new StructurePlacement(level);
            return new WorldGenHearthgroveTree().generate(placement, random, pos) && placement.commit();
        }), "sapling_hearthgrove");
        BlockRegistry.register(registrar, BetweenlandsLeavesBlock::new, TreeBlocks::leafProperties,
                "leaves_sap_tree", "leaves_rubber_tree", "leaves_nibbletwig_tree", "leaves_weedwood_tree");

        BlockRegistry.register(registrar, BetweenlandsLogBlock::new,
                () -> Material.WOOD.properties(2.0F, 2.0F).ignitedByLava(),
                "log_weedwood", "log_nibbletwig", "log_spirit_tree");
        registrar.register("log_portal", () -> new BetweenlandsLogBlock(Material.WOOD.properties(2.0F, 2.0F)), "log_portal");
        registrar.register("log_hearthgrove",
                () -> new BetweenlandsLogBlock.Hearthgrove(Material.WOOD.properties(2.0F, 2.0F).ignitedByLava()), "log_hearthgrove");
        registrar.register("hollow_log", () -> new HollowLogBlock(Material.WOOD.properties(0.8F, 0.8F)
                .dynamicShape().noOcclusion().ignitedByLava()), "hollow_log");
        registrar.register("giant_root", () -> new Block(Material.WOOD.properties(2.0F, 2.0F).ignitedByLava()), "giant_root");
    }

    private static Properties saplingProperties() {
        return Material.PLANTS.properties(0.0F, 0.0F).noCollission().noOcclusion().randomTicks().pushReaction(PushReaction.DESTROY);
    }

    private static Properties leafProperties() {
        return Properties.of().mapColor(MapColor.PLANT).strength(0.2F, 0.2F).sound(SoundType.GRASS)
                .noOcclusion().randomTicks().ignitedByLava().isSuffocating((state, level, pos) -> false)
                .isViewBlocking((state, level, pos) -> false);
    }
}

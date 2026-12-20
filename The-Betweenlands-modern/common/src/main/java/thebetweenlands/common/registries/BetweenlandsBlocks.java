package thebetweenlands.common.registries;

import java.util.function.Supplier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.PushReaction;
import thebetweenlands.common.block.misc.PlayerPressurePlateBlock;
import thebetweenlands.common.registries.BlockRegistry.Material;
import thebetweenlands.common.registries.BlockRegistry.Registrar;

final class BetweenlandsBlocks {
    private BetweenlandsBlocks() {
    }

    static void register(Registrar registrar) {
        registerBuildingBlocks(registrar);
        registerDecoration(registrar);
    }

    private static void registerBuildingBlocks(Registrar registrar) {
        Supplier<Block> pitstone = registrar.register("pitstone",
                () -> new Block(Material.ROCK.properties(1.5F, 6.0F)), "pitstone");
        BlockRegistry.stairs(registrar, pitstone,
                "pitstone_stairs");

        Supplier<Block> betweenstone = registrar.register("betweenstone",
                () -> new Block(Material.ROCK.properties(1.5F, 6.0F)), "betweenstone");
        BlockRegistry.stairs(registrar, betweenstone,
                "betweenstone_stairs");

        Supplier<Block> betweenstoneBricks = registrar.register("betweenstone_bricks",
                () -> new Block(Material.ROCK.properties(1.5F, 6.0F)), "betweenstone_bricks");
        BlockRegistry.stairs(registrar, betweenstoneBricks,
                "betweenstone_brick_stairs");

        Supplier<Block> mudBricks = registrar.register("mud_bricks",
                () -> new Block(Material.ROCK.properties(1.5F, 6.0F)), "mud_bricks");
        BlockRegistry.stairs(registrar, mudBricks,
                "mud_brick_stairs");

        Supplier<Block> cragrockBricks = registrar.register("cragrock_bricks",
                () -> new Block(Material.ROCK.properties(1.5F, 6.0F)), "cragrock_bricks");
        BlockRegistry.stairs(registrar, cragrockBricks,
                "cragrock_brick_stairs");

        Supplier<Block> limestoneBricks = registrar.register("limestone_bricks",
                () -> new Block(Material.ROCK.properties(1.5F, 6.0F)), "limestone_bricks");
        BlockRegistry.stairs(registrar, limestoneBricks,
                "limestone_brick_stairs");

        Supplier<Block> pitstoneBricks = registrar.register("pitstone_bricks",
                () -> new Block(Material.ROCK.properties(1.5F, 6.0F)), "pitstone_bricks");
        BlockRegistry.stairs(registrar, pitstoneBricks,
                "pitstone_brick_stairs");

        Supplier<Block> limestone = registrar.register("limestone",
                () -> new Block(Material.ROCK.properties(1.2F, 4.8F)), "limestone");
        BlockRegistry.stairs(registrar, limestone,
                "limestone_stairs");

        Supplier<Block> smoothBetweenstone = registrar.register("smooth_betweenstone",
                () -> new Block(Material.ROCK.properties(1.5F, 6.0F)), "smooth_betweenstone");
        BlockRegistry.stairs(registrar, smoothBetweenstone,
                "smooth_betweenstone_stairs");

        Supplier<Block> smoothCragrock = registrar.register("smooth_cragrock",
                () -> new Block(Material.ROCK.properties(1.5F, 6.0F)), "smooth_cragrock");
        BlockRegistry.stairs(registrar, smoothCragrock,
                "smooth_cragrock_stairs");

        Supplier<Block> polishedLimestone = registrar.register("polished_limestone",
                () -> new Block(Material.ROCK.properties(1.5F, 6.0F)), "polished_limestone");
        BlockRegistry.stairs(registrar, polishedLimestone,
                "polished_limestone_stairs");

        Supplier<Block> mossyBetweenstoneBricks = registrar.register("mossy_betweenstone_bricks",
                () -> new Block(Material.ROCK.properties(1.5F, 6.0F)), "mossy_betweenstone_bricks");
        BlockRegistry.stairs(registrar, mossyBetweenstoneBricks,
                "mossy_betweenstone_brick_stairs");

        Supplier<Block> mossySmoothBetweenstone = registrar.register("mossy_smooth_betweenstone",
                () -> new Block(Material.ROCK.properties(1.5F, 6.0F)), "mossy_smooth_betweenstone");
        BlockRegistry.stairs(registrar, mossySmoothBetweenstone,
                "mossy_smooth_betweenstone_stairs");

        Supplier<Block> crackedBetweenstoneBricks = registrar.register("cracked_betweenstone_bricks",
                () -> new Block(Material.ROCK.properties(1.5F, 6.0F)), "cracked_betweenstone_bricks");
        BlockRegistry.stairs(registrar, crackedBetweenstoneBricks,
                "cracked_betweenstone_brick_stairs");

        Supplier<Block> scabystBricks = registrar.register("scabyst_bricks",
                () -> new Block(Material.ROCK.properties(1.5F, 6.0F)), "scabyst_bricks");
        BlockRegistry.stairs(registrar, scabystBricks,
                "scabyst_brick_stairs");

        Supplier<Block> smoothPitstone = registrar.register("smooth_pitstone",
                () -> new Block(Material.ROCK.properties(1.5F, 6.0F)), "smooth_pitstone");
        BlockRegistry.stairs(registrar, smoothPitstone,
                "smooth_pitstone_stairs");

        Supplier<Block> tarSolid = registrar.register("tar_solid",
                () -> new Block(Material.ROCK.properties(1.5F, 6.0F)), "tar_solid");
        BlockRegistry.stairs(registrar, tarSolid,
                "tar_solid_stairs");

        Supplier<Block> templeBricks = registrar.register("temple_bricks",
                () -> new Block(Material.ROCK.properties(1.5F, 6.0F)), "temple_bricks");
        BlockRegistry.stairs(registrar, templeBricks,
                "temple_brick_stairs");

        Supplier<Block> weedwoodPlanks = registrar.register("weedwood_planks",
                () -> new Block(Material.WOOD.properties(2.0F, 3.0F)), "weedwood_planks");
        BlockRegistry.stairs(registrar, weedwoodPlanks,
                "weedwood_plank_stairs");

        Supplier<Block> rubberTreePlanks = registrar.register("rubber_tree_planks",
                () -> new Block(Material.WOOD.properties(1.75F, 3.0F)), "rubber_tree_planks");
        BlockRegistry.stairs(registrar, rubberTreePlanks,
                "rubber_tree_plank_stairs");

        Supplier<Block> giantRootPlanks = registrar.register("giant_root_planks",
                () -> new Block(Material.WOOD.properties(1.75F, 3.0F)), "giant_root_planks");
        BlockRegistry.stairs(registrar, giantRootPlanks,
                "giant_root_plank_stairs");

        Supplier<Block> hearthgrovePlanks = registrar.register("hearthgrove_planks",
                () -> new Block(Material.WOOD.properties(1.75F, 3.0F)), "hearthgrove_planks");
        BlockRegistry.stairs(registrar, hearthgrovePlanks,
                "hearthgrove_plank_stairs");

        Supplier<Block> nibbletwigPlanks = registrar.register("nibbletwig_planks",
                () -> new Block(Material.WOOD.properties(1.75F, 3.0F)), "nibbletwig_planks");
        BlockRegistry.stairs(registrar, nibbletwigPlanks,
                "nibbletwig_plank_stairs");

        Supplier<Block> mudBrickShingles = registrar.register("mud_brick_shingles",
                () -> new Block(Material.ROCK.properties(1.5F, 6.0F)), "mud_brick_shingles");
        BlockRegistry.stairs(registrar, mudBrickShingles,
                "mud_brick_shingle_stairs",
                "mud_brick_shingle_stairs_stained_dull_lavender",
                "mud_brick_shingle_stairs_stained_maroon",
                "mud_brick_shingle_stairs_stained_shadow_green",
                "mud_brick_shingle_stairs_stained_camelot_magenta",
                "mud_brick_shingle_stairs_stained_saffron",
                "mud_brick_shingle_stairs_stained_caribbean_green",
                "mud_brick_shingle_stairs_stained_vivid_tangerine",
                "mud_brick_shingle_stairs_stained_champagne",
                "mud_brick_shingle_stairs_stained_raisin_black",
                "mud_brick_shingle_stairs_stained_sushi_green",
                "mud_brick_shingle_stairs_stained_elm_cyan",
                "mud_brick_shingle_stairs_stained_cadmium_green",
                "mud_brick_shingle_stairs_stained_lavender_blue",
                "mud_brick_shingle_stairs_stained_brown_rust",
                "mud_brick_shingle_stairs_stained_midnight_purple",
                "mud_brick_shingle_stairs_stained_pewter_grey");

        Supplier<Block> rottenPlanks = registrar.register("rotten_planks",
                () -> new Block(Material.WOOD.properties(1.5F, 2.4F)), "rotten_planks");
        BlockRegistry.stairs(registrar, rottenPlanks,
                "rotten_plank_stairs");

        Supplier<Block> weedwoodPlanksTreated = registrar.register("weedwood_planks_treated",
                () -> new Block(Material.WOOD.properties(2.0F, 3.0F)), "weedwood_planks_treated");
        BlockRegistry.stairs(registrar, weedwoodPlanksTreated,
                "weedwood_plank_stairs_treated");

        Supplier<Block> rubberTreePlanksTreated = registrar.register("rubber_tree_planks_treated",
                () -> new Block(Material.WOOD.properties(1.75F, 3.0F)), "rubber_tree_planks_treated");
        BlockRegistry.stairs(registrar, rubberTreePlanksTreated,
                "rubber_tree_plank_stairs_treated");

        Supplier<Block> giantRootPlanksTreated = registrar.register("giant_root_planks_treated",
                () -> new Block(Material.WOOD.properties(1.75F, 3.0F)), "giant_root_planks_treated");
        BlockRegistry.stairs(registrar, giantRootPlanksTreated,
                "giant_root_plank_stairs_treated");

        Supplier<Block> hearthgrovePlanksTreated = registrar.register("hearthgrove_planks_treated",
                () -> new Block(Material.WOOD.properties(1.75F, 3.0F)), "hearthgrove_planks_treated");
        BlockRegistry.stairs(registrar, hearthgrovePlanksTreated,
                "hearthgrove_plank_stairs_treated");

        Supplier<Block> nibbletwigPlanksTreated = registrar.register("nibbletwig_planks_treated",
                () -> new Block(Material.WOOD.properties(1.75F, 3.0F)), "nibbletwig_planks_treated");
        BlockRegistry.stairs(registrar, nibbletwigPlanksTreated,
                "nibbletwig_plank_stairs_treated");

        Supplier<Block> rottenPlanksTreated = registrar.register("rotten_planks_treated",
                () -> new Block(Material.WOOD.properties(1.5F, 2.4F)), "rotten_planks_treated");
        BlockRegistry.stairs(registrar, rottenPlanksTreated,
                "rotten_plank_stairs_treated");
    }

    private static void registerDecoration(Registrar registrar) {
        BlockRegistry.register(registrar, Block::new,
                () -> Material.ROCK.properties(-1.0F, 3_600_000.0F),
                "betweenlands_bedrock");

        BlockRegistry.register(registrar, Block::new,
                () -> Material.ROCK.properties(1.5F, 6.0F),
                // Corrupt Betweenstone is the sole legacy Generic Stone variant.
                "generic_stone",
                "syrmorite_ore",
                "betweenstone_tiles",
                "betweenstone_chiseled",
                "cragrock_chiseled",
                "cragrock_chiseled_cracked",
                "cragrock_chiseled_mossy",
                "limestone_chiseled",
                "pitstone_chiseled",
                "scabyst_chiseled_1",
                "scabyst_chiseled_2",
                "scabyst_chiseled_3",
                "scabyst_pitstone_dotted",
                "scabyst_pitstone_horizontal",
                "cracked_betweenstone_tiles",
                "cracked_limestone_bricks",
                "cragrock_bricks_cracked",
                "cragrock_bricks_mossy",
                "cragrock_tiles",
                "cragrock_tiles_cracked",
                "cragrock_tiles_mossy",
                "inactive_glowing_smooth_cragrock",
                "limestone_tiles",
                "mossy_betweenstone_tiles",
                "mossy_limestone_bricks",
                "pitstone_tiles",
                "scabyst_block",
                "sulfur_block",
                "slimy_bone_block");

        BlockRegistry.register(registrar, Block::new,
                () -> Material.GROUND.properties(0.5F, 0.5F),
                "slimy_dirt",
                "swamp_dirt",
                "coarse_swamp_dirt",
                "purified_swamp_dirt");

        BlockRegistry.register(registrar, Block::new,
                () -> Material.ROCK.properties(1.2F, 4.8F),
                "pearl_block",
                "ancient_remnant_block");

        BlockRegistry.register(registrar, Block::new,
                () -> Material.ROCK.properties(1.5F, 6.0F).lightLevel(state -> 13),
                "octine_ore",
                "glowing_betweenstone_tile",
                "glowing_smooth_cragrock",
                "aqua_middle_gem_block",
                "crimson_middle_gem_block",
                "green_middle_gem_block");

        BlockRegistry.register(registrar, Block::new,
                () -> Material.WOOD.properties(2.0F, 2.0F),
                "weedwood");

        BlockRegistry.register(registrar, Block::new,
                () -> Material.ROCK.properties(1.5F, 6.0F).lightLevel(state -> 12),
                "angry_betweenstone");

        BlockRegistry.register(registrar, Block::new,
                () -> Material.CIRCUITS.properties(1.5F, 6.0F).noCollission().pushReaction(PushReaction.DESTROY),
                "betweenstone_bricks_mirage");

        BlockRegistry.register(registrar, Block::new,
                () -> Material.IRON.properties(1.5F, 6.0F),
                "syrmorite_block",
                "valonite_block");

        BlockRegistry.register(registrar, Block::new,
                () -> Material.ROCK.properties(1.5F, 6.0F).lightLevel(state -> 15),
                "mire_coral_block",
                "deep_water_coral_block");

        BlockRegistry.register(registrar, Block::new,
                () -> Material.PLANTS.properties(0.5F, 6.0F),
                "compost_block");

        BlockRegistry.register(registrar, Block::new,
                () -> Material.GRASS.properties(0.5F, 0.5F),
                "thatch");

        BlockRegistry.slabs(registrar, Material.ROCK, 2.0F,
                "cragrock_slab",
                "pitstone_slab",
                "betweenstone_slab",
                "smooth_pitstone_slab",
                "tar_solid_slab",
                "temple_brick_slab",
                "betweenstone_brick_slab",
                "mud_brick_slab",
                "cragrock_brick_slab",
                "limestone_brick_slab",
                "limestone_slab",
                "smooth_betweenstone_slab",
                "smooth_cragrock_slab",
                "polished_limestone_slab",
                "pitstone_brick_slab",
                "mossy_betweenstone_brick_slab",
                "mossy_smooth_betweenstone_slab",
                "cracked_betweenstone_brick_slab",
                "mud_brick_shingle_slab",
                "mud_brick_shingle_slab_stained_dull_lavender",
                "mud_brick_shingle_slab_stained_maroon",
                "mud_brick_shingle_slab_stained_shadow_green",
                "mud_brick_shingle_slab_stained_camelot_magenta",
                "mud_brick_shingle_slab_stained_saffron",
                "mud_brick_shingle_slab_stained_caribbean_green",
                "mud_brick_shingle_slab_stained_vivid_tangerine",
                "mud_brick_shingle_slab_stained_champagne",
                "mud_brick_shingle_slab_stained_raisin_black",
                "mud_brick_shingle_slab_stained_sushi_green",
                "mud_brick_shingle_slab_stained_elm_cyan",
                "mud_brick_shingle_slab_stained_cadmium_green",
                "mud_brick_shingle_slab_stained_lavender_blue",
                "mud_brick_shingle_slab_stained_brown_rust",
                "mud_brick_shingle_slab_stained_midnight_purple",
                "mud_brick_shingle_slab_stained_pewter_grey",
                "scabyst_brick_slab",
                "mud_brick_slab_decay_1",
                "mud_brick_slab_decay_2",
                "mud_brick_slab_decay_3",
                "mud_brick_slab_decay_4");

        BlockRegistry.slabs(registrar, Material.WOOD, 2.0F,
                "weedwood_plank_slab",
                "rubber_tree_plank_slab",
                "giant_root_plank_slab",
                "hearthgrove_plank_slab",
                "nibbletwig_plank_slab",
                "rotten_plank_slab",
                "weedwood_plank_slab_treated",
                "rubber_tree_plank_slab_treated",
                "giant_root_plank_slab_treated",
                "hearthgrove_plank_slab_treated",
                "nibbletwig_plank_slab_treated",
                "rotten_plank_slab_treated");

        BlockRegistry.walls(registrar,
                "mud_brick_shingle_wall",
                "pitstone_wall",
                "betweenstone_wall",
                "tar_solid_wall",
                "temple_brick_wall",
                "smooth_pitstone_wall",
                "betweenstone_brick_wall",
                "mud_brick_wall",
                "cragrock_wall",
                "cragrock_brick_wall",
                "limestone_brick_wall",
                "limestone_wall",
                "polished_limestone_wall",
                "pitstone_brick_wall",
                "smooth_betweenstone_wall",
                "smooth_cragrock_wall",
                "mossy_betweenstone_brick_wall",
                "mossy_smooth_betweenstone_wall",
                "cracked_betweenstone_brick_wall",
                "scabyst_brick_wall");

        BlockRegistry.slabs(registrar, Material.GRASS, 0.5F,
                "thatch_slab");

        BlockRegistry.fences(registrar,
                "weedwood_plank_fence",
                "weedwood_log_fence",
                "rubber_tree_plank_fence",
                "giant_root_plank_fence",
                "hearthgrove_plank_fence",
                "nibbletwig_plank_fence",
                "rotten_plank_fence",
                "weedwood_plank_fence_treated",
                "rubber_tree_plank_fence_treated",
                "giant_root_plank_fence_treated",
                "hearthgrove_plank_fence_treated",
                "nibbletwig_plank_fence_treated",
                "rotten_plank_fence_treated");

        BlockRegistry.fenceGates(registrar,
                "weedwood_plank_fence_gate",
                "weedwood_log_fence_gate",
                "rubber_tree_plank_fence_gate",
                "giant_root_plank_fence_gate",
                "hearthgrove_plank_fence_gate",
                "nibbletwig_plank_fence_gate",
                "rotten_plank_fence_gate",
                "weedwood_plank_fence_gate_treated",
                "rubber_tree_plank_fence_gate_treated",
                "giant_root_plank_fence_gate_treated",
                "hearthgrove_plank_fence_gate_treated",
                "nibbletwig_plank_fence_gate_treated",
                "rotten_plank_fence_gate_treated");

        BlockRegistry.register(registrar, p -> new PressurePlateBlock(BlockSetType.OAK, p),
                () -> Material.WOOD.properties(2.0F, 3.0F).noCollission().pushReaction(PushReaction.DESTROY),
                "weedwood_plank_pressure_plate");

        BlockRegistry.register(registrar, p -> new PressurePlateBlock(BlockSetType.STONE, p),
                () -> Material.ROCK.properties(1.5F, 6.0F).noCollission().pushReaction(PushReaction.DESTROY),
                "betweenstone_pressure_plate");

        BlockRegistry.register(registrar, PlayerPressurePlateBlock::new,
                () -> Material.IRON.properties(1.5F, 6.0F).noCollission().pushReaction(PushReaction.DESTROY),
                "syrmorite_pressure_plate");

        BlockRegistry.register(registrar, p -> new ButtonBlock(BlockSetType.OAK, 30, p),
                () -> Material.WOOD.properties(0.5F, 0.5F).noCollission().pushReaction(PushReaction.DESTROY),
                "weedwood_plank_button");

        BlockRegistry.register(registrar, p -> new ButtonBlock(BlockSetType.STONE, 20, p),
                () -> Material.CIRCUITS.properties(0.5F, 0.5F).noCollission().pushReaction(PushReaction.DESTROY),
                "betweenstone_button");

        BlockRegistry.register(registrar, LadderBlock::new,
                () -> Material.CIRCUITS.properties(0.4F, 0.4F).sound(SoundType.LADDER).noOcclusion().pushReaction(PushReaction.DESTROY),
                "weedwood_ladder");

        BlockRegistry.register(registrar, LeverBlock::new,
                () -> Material.CIRCUITS.properties(0.5F, 0.5F).sound(SoundType.WOOD).noCollission().pushReaction(PushReaction.DESTROY),
                "weedwood_lever");

        BlockRegistry.slabs(registrar, Material.GROUND, 2.0F,
                "compacted_mud_slab");

        BlockRegistry.register(registrar, Block::new,
                () -> Material.CIRCUITS.properties(1.5F, 6.0F).noCollission().pushReaction(PushReaction.DESTROY).sound(SoundType.GRAVEL),
                "compacted_mud_mirage");

        registrar.register("weedwood_door",
                () -> new DoorBlock(BlockSetType.OAK, Material.WOOD.properties(2.0F, 3.0F).noOcclusion()),
                "weedwood_door_item");
        registrar.register("weedwood_door_treated",
                () -> new DoorBlock(BlockSetType.OAK, Material.WOOD.properties(2.0F, 3.0F).noOcclusion()),
                "weedwood_door_treated_item");

        registrar.register("rubber_tree_plank_door",
                () -> new DoorBlock(BlockSetType.OAK, Material.WOOD.properties(1.75F, 3.0F).noOcclusion()),
                "rubber_tree_plank_door_item");
        registrar.register("giant_root_plank_door",
                () -> new DoorBlock(BlockSetType.OAK, Material.WOOD.properties(1.75F, 3.0F).noOcclusion()),
                "giant_root_plank_door_item");
        registrar.register("hearthgrove_plank_door",
                () -> new DoorBlock(BlockSetType.OAK, Material.WOOD.properties(1.75F, 3.0F).noOcclusion()),
                "hearthgrove_plank_door_item");
        registrar.register("nibbletwig_plank_door",
                () -> new DoorBlock(BlockSetType.OAK, Material.WOOD.properties(1.75F, 3.0F).noOcclusion()),
                "nibbletwig_plank_door_item");
        registrar.register("rubber_tree_plank_door_treated",
                () -> new DoorBlock(BlockSetType.OAK, Material.WOOD.properties(1.75F, 3.0F).noOcclusion()),
                "rubber_tree_plank_door_treated_item");
        registrar.register("giant_root_plank_door_treated",
                () -> new DoorBlock(BlockSetType.OAK, Material.WOOD.properties(1.75F, 3.0F).noOcclusion()),
                "giant_root_plank_door_treated_item");
        registrar.register("hearthgrove_plank_door_treated",
                () -> new DoorBlock(BlockSetType.OAK, Material.WOOD.properties(1.75F, 3.0F).noOcclusion()),
                "hearthgrove_plank_door_treated_item");

        registrar.register("syrmorite_door",
                () -> new DoorBlock(BlockSetType.IRON, Material.IRON.properties(1.5F, 6.0F).noOcclusion()),
                "syrmorite_door_item");
        registrar.register("scabyst_door",
                () -> new DoorBlock(BlockSetType.IRON, Material.IRON.properties(1.5F, 6.0F).noOcclusion()),
                "scabyst_door_item");

        registrar.register("rotten_plank_door",
                () -> new DoorBlock(BlockSetType.OAK, Material.WOOD.properties(1.0F, 3.0F).noOcclusion()),
                "rotten_plank_door_item");
        registrar.register("nibbletwig_plank_door_treated",
                () -> new DoorBlock(BlockSetType.OAK, Material.WOOD.properties(1.0F, 3.0F).noOcclusion()),
                "nibbletwig_plank_door_treated_item");
        registrar.register("rotten_plank_door_treated",
                () -> new DoorBlock(BlockSetType.OAK, Material.WOOD.properties(1.0F, 3.0F).noOcclusion()),
                "rotten_plank_door_treated_item");

        BlockRegistry.register(registrar, p -> new TrapDoorBlock(BlockSetType.OAK, p),
                () -> Material.WOOD.properties(2.0F, 3.0F).noOcclusion(),
                "weedwood_trapdoor",
                "weedwood_trapdoor_treated");

        BlockRegistry.register(registrar, p -> new TrapDoorBlock(BlockSetType.OAK, p),
                () -> Material.WOOD.properties(1.75F, 3.0F).noOcclusion(),
                "rubber_tree_plank_trapdoor",
                "giant_root_plank_trapdoor",
                "hearthgrove_plank_trapdoor",
                "nibbletwig_plank_trapdoor",
                "rubber_tree_plank_trapdoor_treated",
                "giant_root_plank_trapdoor_treated",
                "hearthgrove_plank_trapdoor_treated",
                "nibbletwig_plank_trapdoor_treated");

        BlockRegistry.register(registrar, p -> new TrapDoorBlock(BlockSetType.IRON, p),
                () -> Material.IRON.properties(1.5F, 6.0F).noOcclusion(),
                "syrmorite_trapdoor");

        BlockRegistry.register(registrar, p -> new TrapDoorBlock(BlockSetType.OAK, p),
                () -> Material.WOOD.properties(1.0F, 3.0F).noOcclusion(),
                "rotten_plank_trapdoor",
                "rotten_plank_trapdoor_treated");

        BlockRegistry.register(registrar, p -> new TrapDoorBlock(BlockSetType.IRON, p),
                () -> Material.IRON.properties(1.75F, 3.0F).sound(SoundType.STONE).noOcclusion(),
                "scabyst_trapdoor");
    }
}

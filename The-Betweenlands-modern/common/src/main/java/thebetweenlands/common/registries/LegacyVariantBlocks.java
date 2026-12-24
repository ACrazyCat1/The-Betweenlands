package thebetweenlands.common.registries;

import java.util.function.Supplier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlimeBlock;
import thebetweenlands.common.block.container.BlockMudBrickAlcove;
import thebetweenlands.common.block.terrain.BlockSnowBetweenlands;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.phys.shapes.VoxelShape;
import thebetweenlands.common.block.BlockBauble;
import thebetweenlands.common.block.container.BlockPresent;
import thebetweenlands.common.block.container.BlockStation;
import thebetweenlands.common.block.terrain.BlockBlackIce;
import thebetweenlands.common.block.ConnectedSurfaceBlock;
import thebetweenlands.common.block.VariantBlock;
import thebetweenlands.common.block.structure.BlockMossBed;
import thebetweenlands.common.block.structure.BlockRubberTap;
import thebetweenlands.common.block.structure.BlockSpikeTrap;
import thebetweenlands.common.block.structure.BlockWalkway;
import thebetweenlands.common.block.plant.ConnectedBushBlock;

import static net.minecraft.world.level.block.state.properties.BlockStateProperties.*;
import static thebetweenlands.common.block.VariantBlock.*;

final class LegacyVariantBlocks {
    private static final VoxelShape MAT = Block.box(0, 0, 0, 16, 2, 16);
    private static final VoxelShape JAR = Block.box(4, 0, 4, 12, 12, 12);
    private static final VoxelShape MACHINE = Block.box(1, 0, 1, 15, 15, 15);

    private LegacyVariantBlocks() {}

    private static Properties copy(Block block) {
        return Properties.ofLegacyCopy(block);
    }

    private static BooleanProperty flag(String name) {
        return BooleanProperty.create(name);
    }

    private static void add(BlockRegistry.Registrar registry, Supplier<Block> factory, String... names) {
        for (String name : names) registry.register(name, factory, name);
    }

    static void register(BlockRegistry.Registrar registry) {
        add(registry, () -> new Block(copy(Blocks.LILY_PAD).noCollission()), "algae");
        add(registry, () -> dry(copy(Blocks.MUD_BRICKS), HORIZONTAL_FACING), "mud_tiles_water");
        add(registry, () -> ConnectedSurfaceBlock.puddle(copy(Blocks.LILY_PAD)), "puddle");
        add(registry, () -> new thebetweenlands.common.block.misc.BlockSludge(copy(Blocks.MUD)), "sludge");
        add(registry, () -> new BlockBlackIce(copy(Blocks.ICE)), "black_ice");
        add(registry, () -> new SlimeBlock(copy(Blocks.SLIME_BLOCK)), "rubber_block");
        add(registry, () -> dry(copy(Blocks.DIRT), flag("composted"), flag("decayed"), flag("fogged")),
                "dug_purified_swamp_dirt", "dug_swamp_grass");
        add(registry, () -> ConnectedSurfaceBlock.bridge(copy(Blocks.GLASS)), "mist_bridge");
        add(registry, () -> new Block(copy(Blocks.DIRT)), "peat_smouldering", "filtered_silt", "slimy_grass");
        add(registry, () -> new Block(copy(Blocks.GLASS)), "shadow_walker");
        add(registry, () -> new BlockSnowBetweenlands(copy(Blocks.SNOW)), "snow");
        add(registry, () -> crop(15), "aspectrus_crop");
        add(registry, () -> crop(3), "fungus_crop");
        add(registry, () -> crop(5), "middle_fruit_bush");
        add(registry, () -> dry(copy(Blocks.OAK_SAPLING), STAGE), "root_pod", "sapling_spirit_tree");
        add(registry, () -> dry(copy(Blocks.OAK_PLANKS), flag("inactive")), "log_spreading_rotten_bark");
        for (int i = 0; i <= 4; i++) {
            add(registry, () -> new ConnectedBushBlock(copy(Blocks.OAK_LEAVES).noCollission(), false),
                    "weedwood_bush_infested_" + i);
        }
        building(registry);
        dungeon(registry);
        equipment(registry);
    }

    private static Block crop(int stages) {
        return dry(copy(Blocks.WHEAT), AGE_15, flag("is_top"), flag("is_bottom"), flag("decayed"),
                IntegerProperty.create("stage", 0, stages));
    }

    private static void building(BlockRegistry.Registrar registry) {
        add(registry, () -> new Pane(copy(Blocks.GLASS_PANE)), "filtered_silt_glass_pane", "silt_glass_pane");
        add(registry, () -> new Pane(copy(Blocks.OAK_FENCE)), "lattice", "lattice_fine",
                "amate_paper_pane_1", "amate_paper_pane_2", "amate_paper_pane_3");
        add(registry, () -> new Pane(copy(Blocks.GLASS_PANE)) {
            @Override
            protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
                super.createBlockStateDefinition(builder);
                builder.add(CRYSTAL);
            }
        }, "polished_dentrothyst_pane");
        add(registry, () -> dry(copy(Blocks.WHITE_WOOL), COLOR), "samite");
        add(registry, () -> wet(copy(Blocks.OAK_PLANKS), Block.box(0, 0, 0, 16, 1, 16)), "wood_chip_path");
        add(registry, () -> wet(copy(Blocks.OAK_PLANKS).noCollission(), MAT), "reed_mat");
        add(registry, () -> wet(copy(Blocks.WHITE_CARPET).noCollission(), MAT, COLOR), "reed_mat_colored");
        add(registry, () -> wet(copy(Blocks.OAK_PLANKS), Block.box(6, 0, 0, 10, 16, 16), COLOR), "samite_canvas_panel");
        add(registry, () -> wet(copy(Blocks.OAK_PLANKS), Block.box(0, 0, 6, 16, 16, 10), COLOR), "samite_canvas_panel_rotated");
        add(registry, () -> dry(copy(Blocks.GLASS), CRYSTAL), "dentrothyst", "polished_dentrothyst");
        add(registry, () -> new Block(copy(Blocks.GLASS)), "filtered_silt_glass", "silt_glass");
        add(registry, () -> dry(copy(Blocks.GLASS), COLOR), "filtered_silt_glass_stained");
        add(registry, () -> dry(copy(Blocks.MUD_BRICKS), COLOR), "mud_brick_shingle_stained");
        add(registry, () -> dry(copy(Blocks.MUD_BRICKS), HORIZONTAL_FACING), "mud_bricks_climbable");
        add(registry, () -> new Stairs(WorldgenRegistry.block("cragrock").defaultBlockState(), copy(Blocks.STONE_STAIRS)), "cragrock_stairs");
        add(registry, () -> new Stairs(WorldgenRegistry.block("mud_bricks_carved").defaultBlockState(), copy(Blocks.MUD_BRICK_STAIRS)),
                "mud_brick_stairs_decay_1", "mud_brick_stairs_decay_2", "mud_brick_stairs_decay_3",
                "mud_brick_stairs_decay_4");
        add(registry, () -> new Stairs(WorldgenRegistry.block("compacted_mud").defaultBlockState(), copy(Blocks.MUD_BRICK_STAIRS)), "compacted_mud_slope");
        add(registry, () -> new Stairs(WorldgenRegistry.block("mud_bricks").defaultBlockState(), copy(Blocks.MUD_BRICK_STAIRS)), "mud_brick_roof");
        add(registry, () -> new Stairs(Blocks.HAY_BLOCK.defaultBlockState(), copy(Blocks.HAY_BLOCK).noOcclusion()), "thatch_roof");
        add(registry, () -> dry(copy(Blocks.STONE), PILLAR), "temple_pillar", "limestone_pillar");
        add(registry, () -> new BlockWalkway(copy(Blocks.OAK_PLANKS).strength(1.0F)), "walkway");
    }

    private static void dungeon(BlockRegistry.Registrar registry) {
        add(registry, () -> new Block(copy(Blocks.BEDROCK).lightLevel(s -> 7)), "decay_pit_control");
        add(registry, () -> dry(copy(Blocks.BEDROCK), HORIZONTAL_FACING), "decay_pit_ground_chain",
                "decay_pit_invisible_floor_block", "decay_pit_invisible_floor_block_l_1",
                "decay_pit_invisible_floor_block_l_2", "decay_pit_invisible_floor_block_r_1",
                "decay_pit_invisible_floor_block_r_2", "dungeon_door_combination");
        add(registry, () -> dry(copy(Blocks.BEDROCK).lightLevel(s -> 7), HORIZONTAL_FACING), "decay_pit_hanging_chain");
        add(registry, () -> dry(copy(Blocks.BEDROCK), flag("flipped")), "decay_pit_invisible_floor_block_diagonal");
        add(registry, () -> dry(copy(Blocks.BEDROCK).noOcclusion(), HORIZONTAL_FACING, flag("invisible")),
                "dungeon_door_runes_mimic", "dungeon_door_runes_crawler");
        add(registry, () -> dry(copy(Blocks.TORCH).lightLevel(s -> s.getValue(LIT) ? 13 : 0),
                HORIZONTAL_FACING, LIT), "dungeon_wall_candle");
        add(registry, () -> new Block(copy(Blocks.STONE)), "weak_smooth_cragrock", "puffshroom");
        add(registry, () -> new BlockMudBrickAlcove(copy(Blocks.MUD_BRICKS).noOcclusion()), "mud_brick_alcove");
        add(registry, () -> new BlockSpikeTrap(copy(Blocks.MUD_BRICKS).strength(10, 1200)), "mud_brick_spike_trap", "mud_tiles_spike_trap");
        add(registry, () -> dry(copy(Blocks.OAK_PLANKS), EnumProperty.create("frame_position", Frame.class),
                flag("x_axis")), "portal_frame");
        add(registry, () -> dry(copy(Blocks.NETHER_PORTAL).lightLevel(s -> 15), HORIZONTAL_AXIS), "tree_portal");
    }

    private static VoxelShape mothHouseShape(BlockState state) {
        boolean wall = state.getValue(ON_WALL);
        return switch (state.getValue(HORIZONTAL_FACING)) {
            case NORTH -> wall ? Block.box(2, 0, 0, 14, 16, 6) : Block.box(2, 0, 4, 14, 16, 12);
            case SOUTH -> wall ? Block.box(2, 0, 10, 14, 16, 16) : Block.box(2, 0, 4, 14, 16, 12);
            case WEST -> wall ? Block.box(0, 0, 2, 6, 16, 14) : Block.box(4, 0, 2, 12, 16, 14);
            case EAST -> wall ? Block.box(10, 0, 2, 16, 16, 14) : Block.box(4, 0, 2, 12, 16, 14);
            default -> throw new IllegalStateException("Moth house must face horizontally");
        };
    }

    private static void equipment(BlockRegistry.Registrar registry) {
        add(registry, () -> BlockStation.dry(copy(Blocks.FURNACE).lightLevel(s -> 0), HORIZONTAL_FACING), "sulfur_furnace", "sulfur_furnace_dual");
        add(registry, () -> BlockStation.dry(copy(Blocks.FURNACE).lightLevel(s -> 13), HORIZONTAL_FACING),
                "sulfur_furnace_active", "sulfur_furnace_dual_active");
        add(registry, () -> BlockStation.dry(copy(Blocks.BARREL), HORIZONTAL_FACING), "weedwood_barrel", "syrmorite_barrel");
        add(registry, () -> dry(copy(Blocks.STONE).noOcclusion(), HORIZONTAL_FACING), "alembic", "infuser");
        add(registry, () -> BlockStation.dry(copy(Blocks.STONE).noOcclusion(), HORIZONTAL_FACING), "animator", "purifier");
        add(registry, () -> BlockStation.dry(copy(Blocks.STONE).noOcclusion(), HORIZONTAL_FACING, ENABLED), "censer");
        add(registry, () -> wet(copy(Blocks.OAK_PLANKS), MACHINE, HORIZONTAL_FACING),
                "compost_bin", "item_shelf");
        add(registry, () -> BlockStation.wet(copy(Blocks.OAK_PLANKS), MACHINE, HORIZONTAL_FACING),
                "fish_trimming_table", "fishing_tackle_box");
        add(registry, () -> wet(copy(Blocks.OAK_PLANKS).strength(0.5F, 5), MACHINE), "crab_pot", "water_filter");
        add(registry, () -> BlockStation.wet(copy(Blocks.OAK_PLANKS).strength(0.5F, 5), MACHINE), "crab_pot_filter");
        add(registry, () -> wet(copy(Blocks.GLASS), JAR, CRYSTAL, flag("random_position")), "aspect_vial_block");
        add(registry, () -> wet(copy(Blocks.GLASS), Block.box(3, 0, 3, 13, 16, 13)), "filtered_silt_glass_jar", "silt_glass_jar");
        add(registry, () -> BlockStation.wet(copy(Blocks.STONE), JAR, HORIZONTAL_FACING), "mortar");
        add(registry, () -> wet(copy(Blocks.GLASS), MACHINE), "grub_hub");
        add(registry, () -> wet(copy(Blocks.IRON_BLOCK), MACHINE, FACING_HOPPER, ENABLED), "syrmorite_hopper");
        add(registry, () -> new BlockMossBed(copy(Blocks.GREEN_BED).strength(0.2F)), "moss_bed");
        add(registry, () -> wet(copy(Blocks.OAK_PLANKS), LegacyVariantBlocks::mothHouseShape, HORIZONTAL_FACING, ON_WALL), "moth_house");
        add(registry, () -> new BlockPresent(copy(Blocks.WHITE_WOOL)), "present");
        add(registry, () -> dry(copy(Blocks.STONE).noOcclusion(), HORIZONTAL_FACING, HALF), "repeller");
        add(registry, () -> new BlockRubberTap(copy(Blocks.OAK_PLANKS).strength(2), 540), "weedwood_rubber_tap");
        add(registry, () -> new BlockRubberTap(copy(Blocks.IRON_BLOCK).strength(2), 260), "syrmorite_rubber_tap");
        add(registry, () -> BlockStation.dry(copy(Blocks.OAK_PLANKS).noOcclusion(), HORIZONTAL_FACING, BlockStation.INVISIBLE), "smoking_rack");
        add(registry, () -> wet(copy(Blocks.OAK_SIGN), JAR, ROTATION_16), "standing_weedwood_sign");
        add(registry, () -> wet(copy(Blocks.IRON_BLOCK), MACHINE, HORIZONTAL_FACING, HANGING), "steeping_pot");
        add(registry, () -> dry(copy(Blocks.JUKEBOX), HAS_RECORD), "weedwood_jukebox");
        add(registry, () -> BlockStation.dry(copy(Blocks.CRAFTING_TABLE)), "weedwood_workbench");
        add(registry, () -> wet(copy(Blocks.OAK_PLANKS).noCollission(), JAR), "wind_chime");
        add(registry, () -> new BlockBauble(copy(Blocks.GLASS)), "bauble");
        add(registry, () -> new Block(copy(Blocks.AIR).lightLevel(s -> 6)), "caving_rope_light");
        add(registry, () -> dry(copy(Blocks.TORCH).lightLevel(s -> 0), TORCH), "damp_torch", "sulfur_torch_extinguished");
        add(registry, () -> dry(copy(Blocks.TORCH), TORCH), "sulfur_torch");
        add(registry, () -> wet(copy(Blocks.LANTERN).strength(0.1F),
                state -> Block.box(4, 0, 4, 12, state.getValue(HANGING) ? 16 : 9.6, 12), TURN, HANGING),
                "lantern_paper_1", "lantern_paper_2", "lantern_paper_3", "lantern_silt_glass");
    }
}

package thebetweenlands.common.registries;
import thebetweenlands.common.block.container.BlockGeckoCage;
import thebetweenlands.common.block.terrain.BlockWisp;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Set;
import com.google.gson.Gson;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.MapColor;
import thebetweenlands.common.block.WaterloggableAttachmentBlock;
import thebetweenlands.common.block.container.BlockLootVessel;
import thebetweenlands.common.block.plant.BetweenlandsDoublePlantBlock;
import thebetweenlands.common.block.plant.FloatingFlowerBlock;
import thebetweenlands.common.block.plant.StackableAquaticPlantBlock;
import thebetweenlands.common.block.plant.BetweenlandsPlantBlock;
import thebetweenlands.common.block.terrain.BlockHanger;
import thebetweenlands.common.block.container.BlockBarrel;
import thebetweenlands.common.block.container.BlockWeedwoodChest;
import thebetweenlands.common.block.misc.BlockRope;
import thebetweenlands.common.block.misc.BlockWithBounds;
import thebetweenlands.common.block.structure.BlockBeamLensSupport;
import thebetweenlands.common.block.structure.BlockSpikeTrap;
import thebetweenlands.common.block.structure.BlockBeamRelay;
import thebetweenlands.common.block.structure.BlockBeamTube;
import thebetweenlands.common.block.plant.BlockUnderwaterDecoration;
import thebetweenlands.common.block.structure.BlockDruidStone;
import thebetweenlands.common.block.structure.BlockTemplePillar;
import thebetweenlands.common.block.structure.BlockWaystone;
import thebetweenlands.common.block.structure.BlockSimulacrum;
import thebetweenlands.common.block.structure.BlockOfferingTable;
import thebetweenlands.common.block.structure.BlockRottenBarkCarved;
import thebetweenlands.common.block.structure.BlockWoodenSupportBeam;
import thebetweenlands.common.block.terrain.BarnacleBlock;
import thebetweenlands.common.block.terrain.BetweenstonePebblePileBlock;
import thebetweenlands.common.block.terrain.BlockCragrock;
import thebetweenlands.common.block.terrain.RootBlock;
import thebetweenlands.common.block.terrain.BlockLifeCrystalStalactite;
import thebetweenlands.common.block.terrain.BlockStalactite;

import thebetweenlands.common.block.plant.BetweenlandsMushroomBlock;
import thebetweenlands.common.block.plant.ConnectedBushBlock;
import thebetweenlands.common.block.plant.EdgePlantBlock;
import thebetweenlands.common.block.plant.HarvestDoublePlantBlock;
import thebetweenlands.common.block.plant.VenusFlyTrapBlock;
import thebetweenlands.common.block.terrain.BetweenlandsLeavesBlock;
import thebetweenlands.common.block.terrain.BetweenlandsLogBlock;
import thebetweenlands.common.block.terrain.SpiritTreeLeavesBlock;

final class WorldgenBlocks {
    private enum Shape {
        BLOCK, PILLAR, ROPE, BOUNDED, CARVED_BARK, SUPPORT, BEAM, BAKED
    }

    private enum Material {
        STONE(MapColor.STONE, SoundType.STONE),
        WOOD(MapColor.WOOD, SoundType.WOOD),
        PLANT(MapColor.PLANT, SoundType.GRASS),
        DIRT(MapColor.DIRT, SoundType.GRAVEL),
        SAND(MapColor.SAND, SoundType.SAND),
        METAL(MapColor.METAL, SoundType.METAL),
        GLASS(MapColor.NONE, SoundType.GLASS),
        WATER(MapColor.WATER, SoundType.EMPTY),
        CLOTH(MapColor.WOOL, SoundType.WOOL),
        ICE(MapColor.ICE, SoundType.GLASS),
        CLAY(MapColor.CLAY, SoundType.GRAVEL),
        SNOW(MapColor.SNOW, SoundType.SNOW),
        AIR(MapColor.NONE, SoundType.EMPTY);

        final MapColor color;
        final SoundType sound;

        Material(MapColor color, SoundType sound) {
            this.color = color;
            this.sound = sound;
        }
    }

    private record Definition(String id, Material material, Shape shape, float hardness, float resistance,
            int light, String sound, boolean nonSolid, boolean transparent, boolean replaceable,
            boolean correctTool, String base, double[] outline, double[] collision) {}

    private static final Map<String, SoundType> SOUNDS = Map.ofEntries(
            Map.entry("STONE", SoundType.STONE), Map.entry("WOOD", SoundType.WOOD),
            Map.entry("PLANT", SoundType.GRASS), Map.entry("GROUND", SoundType.GRAVEL),
            Map.entry("METAL", SoundType.METAL), Map.entry("GLASS", SoundType.GLASS),
            Map.entry("SAND", SoundType.SAND), Map.entry("SNOW", SoundType.SNOW),
            Map.entry("CLOTH", SoundType.WOOL), Map.entry("SLIME", SoundType.SLIME_BLOCK),
            Map.entry("LADDER", SoundType.LADDER), Map.entry("ANVIL", SoundType.ANVIL));

    private static final Set<String> DOUBLE_PLANTS = Set.of(
            "phragmites", "sundew", "weeping_blue", "broomsedge", "pitcher_plant", "volarpad",
            "tall_cattail", "swamp_double_tallgrass", "cardinal_flower");
    private static final Set<String> UNDERWATER_PLANTS = Set.of(
            "mire_coral", "deep_water_coral", "water_weeds",
            "marsh_marigold_stalk", "bog_bean_stalk", "golden_club_stalk");

    private static final Map<String, String> FLOATING_FLOWERS = Map.of(
            "bladderwort_flower", "bladderwort_stalk", "marsh_marigold_flower", "marsh_marigold_stalk",
            "bog_bean_flower", "bog_bean_stalk", "golden_club_flower", "golden_club_stalk");

    private WorldgenBlocks() {}

    static void register(BlockRegistry.Registrar registrar) {
        for (var definition : readCatalog()) {
            var item = definition.id().equals("swamp_kelp") ? "swamp_kelp_item" : definition.id();
            registrar.register(definition.id(), () -> create(definition), item);
        }
        registrar.register("glowing_goop", () -> new WaterloggableAttachmentBlock(BlockBehaviour.Properties.of()
                .strength(0, 0.4F).sound(SoundType.SLIME_BLOCK)
                .lightLevel(state -> state.getValue(BlockStateProperties.WATERLOGGED) ? 15 : 12), false), "glowing_goop");
        registrar.register("hanger", () -> new BlockHanger(BlockBehaviour.Properties.of()
                .noCollission().noOcclusion().strength(0.1F).randomTicks().sound(SoundType.GRASS)), "hanger");
    }

    private static Block create(Definition definition) {
        var properties = BlockBehaviour.Properties.of()
                .mapColor(definition.material().color)
                .sound(definition.sound() == null ? definition.material().sound : SOUNDS.get(definition.sound()))
                .strength(definition.hardness(), definition.resistance())
                .lightLevel(state -> definition.light());
        if (definition.nonSolid()) properties.noCollission();
        if (definition.transparent() || definition.shape() != Shape.BLOCK && definition.shape() != Shape.PILLAR) {
            properties.noOcclusion();
        }
        switch (definition.id()) {
            case "pitcher_plant", "volarpad", "sundew", "weeping_blue" -> properties.offsetType(BlockBehaviour.OffsetType.XYZ);
            case "swamp_plant", "bulb_capped_mushroom", "venus_fly_trap" -> properties.offsetType(BlockBehaviour.OffsetType.XZ);
        }
        if (definition.replaceable()) properties.replaceable();
        if (definition.correctTool()) properties.requiresCorrectToolForDrops();
        if (definition.id().equals("loot_pot") || definition.id().equals("loot_urn") || definition.id().equals("mud_loot_pot")
                || definition.id().equals("tar_loot_pot")) {
            return new BlockLootVessel(properties);
        }
        if (definition.id().matches("druid_stone_[1-6]")) return new BlockDruidStone(properties);
        if (definition.id().equals("weedwood_chest")) return new BlockWeedwoodChest(properties.mapColor(MapColor.WOOD));
        switch (definition.id()) {
            case "wisp" -> { return new BlockWisp(properties); }
            case "gecko_cage" -> { return new BlockGeckoCage(properties); }
            case "spike_trap" -> { return new BlockSpikeTrap(properties); }
            case "bulb_capped_mushroom", "flat_head_mushroom" -> { return new BetweenlandsMushroomBlock(properties); }
            case "edge_leaf", "edge_moss", "edge_shroom" -> { return new EdgePlantBlock(properties); }
            case "sundew", "weeping_blue" -> { return new HarvestDoublePlantBlock(properties, definition.id().equals("weeping_blue")); }
            case "venus_fly_trap" -> { return new VenusFlyTrapBlock(properties.randomTicks()); }
            case "weedwood_bush" -> { return new ConnectedBushBlock(properties.dynamicShape(), false); }
            case "nesting_block_bones", "nesting_block_sticks" -> {
                return new ConnectedBushBlock(properties.dynamicShape(), true);
            }
            case "log_rotten_bark" -> { return new BetweenlandsLogBlock(properties.ignitedByLava()); }
            case "leaves_hearthgrove_tree" -> { return new BetweenlandsLeavesBlock(properties.ignitedByLava()); }
            case "leaves_spirit_tree_top" -> { return new SpiritTreeLeavesBlock(properties, SpiritTreeLeavesBlock.Segment.TOP); }
            case "leaves_spirit_tree_middle" -> { return new SpiritTreeLeavesBlock(properties, SpiritTreeLeavesBlock.Segment.MIDDLE); }
            case "leaves_spirit_tree_bottom" -> { return new SpiritTreeLeavesBlock(properties, SpiritTreeLeavesBlock.Segment.BOTTOM); }
            default -> { }
        }
        if (definition.id().startsWith("leaves_")) return new LeavesBlock(properties);
        if (definition.id().startsWith("simulacrum_")) return new BlockSimulacrum(properties);
        if (definition.id().equals("offering_table")) return new BlockOfferingTable(properties);
        if (definition.id().equals("waystone")) return new BlockWaystone(properties);
        if (DOUBLE_PLANTS.contains(definition.id())) {
            return new BetweenlandsDoublePlantBlock(properties.noCollission());
        }
        if (FLOATING_FLOWERS.containsKey(definition.id())) {
            return new FloatingFlowerBlock(properties, FLOATING_FLOWERS.get(definition.id()));
        }
        if (UNDERWATER_PLANTS.contains(definition.id())) {
            return new BlockUnderwaterDecoration(definition.id().equals("water_weeds") ? properties.replaceable() : properties);
        }
        if (definition.id().equals("bladderwort_stalk")) return new StackableAquaticPlantBlock(properties, "bladderwort_flower");
        if (definition.id().equals("swamp_kelp")) return new StackableAquaticPlantBlock(properties, null);
        if (definition.id().equals("root") || definition.id().equals("root_underwater")) {
            return new RootBlock(properties, definition.id().endsWith("_underwater"));
        }
        if (definition.id().equals("betweenstone_pebble_pile") || definition.id().equals("betweenstone_pebble_pile_water")) {
            return new BetweenstonePebblePileBlock(properties, definition.id().endsWith("_water"));
        }
        if (definition.id().equals("barnacle_1_2")) return new BarnacleBlock(properties, 1);
        if (definition.id().equals("barnacle_3_4")) return new BarnacleBlock(properties, 3);
        if (definition.id().equals("stalactite")) return new BlockStalactite(properties.noOcclusion());
        if (definition.id().equals("life_crystal_stalactite")) return new BlockLifeCrystalStalactite(properties);
        if (definition.id().equals("cragrock")) return new BlockCragrock(properties);
        if (definition.id().equals("betweenstone_pillar") || definition.id().equals("pitstone_pillar")
                || definition.id().equals("cragrock_pillar")) {
            return new BlockTemplePillar(properties.noOcclusion());
        }
        if (definition.id().equals("druid_altar")) return thebetweenlands.common.block.container.BlockStation.dry(properties);
        var shape = definition.shape();
        return switch (shape) {
            case BLOCK -> definition.material() == Material.PLANT && definition.nonSolid()
                    ? new BetweenlandsPlantBlock(properties, BetweenlandsPlantBlock.PLANT_SOIL) : new Block(properties);
            case PILLAR -> new RotatedPillarBlock(properties);
            case ROPE -> new BlockRope(properties);
            case BOUNDED -> new BlockWithBounds(properties, definition.outline(), definition.collision(), definition.nonSolid());
            case CARVED_BARK -> new BlockRottenBarkCarved(properties);
            case SUPPORT -> new BlockWoodenSupportBeam(properties);
            case BEAM -> switch (definition.id()) {
                case "mud_tower_beam_relay" -> new BlockBeamRelay(properties);
                case "mud_tower_beam_lens_supports" -> new BlockBeamLensSupport(properties);
                default -> new BlockBeamTube(properties);
            };
            case BAKED -> definition.id().endsWith("_barrel") ? new BlockBarrel(properties)
                    : new BlockWithBounds(properties, definition.outline(), definition.collision(), definition.nonSolid());
        };
    }

    private static Definition[] readCatalog() {
        var name = "/data/thebetweenlands/legacy/worldgen_blocks.json";
        try (var stream = BlockRegistry.class.getResourceAsStream(name)) {
            if (stream == null) throw new IllegalStateException("Missing block catalog " + name);
            try (var reader = new InputStreamReader(stream, StandardCharsets.UTF_8)) {
                return new Gson().fromJson(reader, Definition[].class);
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Could not read " + name, exception);
        }
    }
}

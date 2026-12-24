package thebetweenlands.common.registries;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour.OffsetType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.PushReaction;
import thebetweenlands.common.block.plant.BetweenlandsDoublePlantBlock;
import thebetweenlands.common.block.plant.BetweenlandsPlantBlock;
import thebetweenlands.common.block.plant.FallenLeavesBlock;
import thebetweenlands.common.block.plant.HangingPlantBlock;
import thebetweenlands.common.block.plant.HazardousVineBlock;
import thebetweenlands.common.block.plant.NettleBlock;
import thebetweenlands.common.block.plant.ShelfFungusBlock;
import thebetweenlands.common.block.plant.SurfaceMossBlock;
import thebetweenlands.common.block.plant.SwampReedBlock;
import thebetweenlands.common.registries.BlockRegistry.Material;
import thebetweenlands.common.registries.BlockRegistry.Registrar;

final class PlantBlocks {
    private PlantBlocks() {
    }

    static void register(Registrar registrar) {
        registerGroundPlants(registrar);
        registerMosses(registrar);
        registrar.register("swamp_reed", () -> new SwampReedBlock(plantProperties(OffsetType.NONE).randomTicks()),
                "swamp_reed_item");
        // Existing worlds may still contain this block ID.
        registrar.register("swamp_reed_underwater", () -> new SwampReedBlock(
                plantProperties(OffsetType.NONE).strength(0.1F, 6.0F).randomTicks(), true), "swamp_reed_underwater");
        BlockRegistry.register(registrar, properties -> new HazardousVineBlock(properties, true),
                () -> plantProperties(OffsetType.NONE).strength(0.2F).randomTicks().replaceable(), "poison_ivy");
        BlockRegistry.register(registrar, properties -> new HazardousVineBlock(properties, false),
                () -> plantProperties(OffsetType.NONE).strength(0.2F).randomTicks().replaceable(), "thorns");
    }

    private static void registerGroundPlants(Registrar registrar) {
        BlockRegistry.register(registrar, properties -> new BetweenlandsPlantBlock(properties, BetweenlandsPlantBlock.PLANT_SOIL),
                () -> plantProperties(OffsetType.XZ),
                "arrow_arum", "blue_eyed_grass", "blue_iris", "boneset", "bottle_brush_grass", "button_bush",
                "cattail", "copper_iris", "marsh_hibiscus", "marsh_mallow", "milkweed", "pickerel_weed",
                "dead_weedwood_bush");
        BlockRegistry.register(registrar, properties -> new BetweenlandsPlantBlock(properties, BetweenlandsPlantBlock.PLANT_SOIL),
                () -> plantProperties(OffsetType.XZ).replaceable(),
                "shoots", "sludgecreep", "soft_rush", "swamp_tallgrass",
                "tall_sludgecreep", "pale_grass", "rotbulb");
        BlockRegistry.register(registrar, properties -> new BetweenlandsPlantBlock(properties, BetweenlandsPlantBlock.CAVE_PLANT_SOIL),
                () -> plantProperties(OffsetType.XZ).replaceable(), "cave_grass");

        BlockRegistry.register(registrar, BetweenlandsDoublePlantBlock::new,
                () -> plantProperties(OffsetType.XYZ), "cardinal_flower", "tall_cattail");
        BlockRegistry.register(registrar, BetweenlandsDoublePlantBlock::new,
                () -> plantProperties(OffsetType.XYZ).replaceable(),
                "broomsedge", "swamp_double_tallgrass", "phragmites");

        registrar.register("nettle", () -> new NettleBlock(plantProperties(OffsetType.XZ).randomTicks(),
                false, () -> block("nettle_flowered")), "nettle");
        registrar.register("nettle_flowered", () -> new NettleBlock(plantProperties(OffsetType.XZ).randomTicks(),
                true, () -> block("nettle")), "nettle_flowered");
    }

    private static void registerMosses(Registrar registrar) {
        BlockRegistry.register(registrar, properties -> new SurfaceMossBlock(properties, true),
                () -> plantProperties(OffsetType.NONE).strength(0.2F).replaceable().randomTicks(), "moss");
        BlockRegistry.register(registrar, properties -> new SurfaceMossBlock(properties, true),
                () -> plantProperties(OffsetType.NONE).strength(0.2F).replaceable(), "dead_moss");
        BlockRegistry.register(registrar, properties -> new SurfaceMossBlock(properties, false),
                () -> plantProperties(OffsetType.NONE).strength(0.2F).replaceable().randomTicks(), "lichen");
        BlockRegistry.register(registrar, properties -> new SurfaceMossBlock(properties, false),
                () -> plantProperties(OffsetType.NONE).strength(0.2F).replaceable(), "dead_lichen");
        BlockRegistry.register(registrar, properties -> new HangingPlantBlock(properties, true),
                () -> plantProperties(OffsetType.NONE).randomTicks(), "cave_moss");
        BlockRegistry.register(registrar, properties -> new HangingPlantBlock(properties, false),
                () -> plantProperties(OffsetType.NONE).randomTicks(), "cryptweed", "string_roots");
        BlockRegistry.register(registrar, FallenLeavesBlock::new,
                () -> plantProperties(OffsetType.NONE).strength(0.1F).replaceable(), "fallen_leaves");
        BlockRegistry.register(registrar, ShelfFungusBlock::new,
                () -> Material.WOOD.properties(0.2F, 0.2F).sound(SoundType.WOOL), "shelf_fungus");
    }

    private static Block block(String name) {
        return BuiltInRegistries.BLOCK.get(BlockRegistry.id(name));
    }

    private static Properties plantProperties(OffsetType offset) {
        return Material.PLANTS.properties(0.0F, 0.0F).noCollission().noOcclusion()
                .offsetType(offset).pushReaction(PushReaction.DESTROY);
    }
}

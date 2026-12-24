package thebetweenlands.common.registries;

import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;

public final class BlockRegistry {
    public static final String MOD_ID = "thebetweenlands";
    public static final ResourceLocation BETWEENSTONE = id("betweenstone");

    private BlockRegistry() {
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    public static void register(Registrar registrar) {
        preInit(registrar);
    }

    static void preInit(Registrar registrar) {
        BetweenlandsBlocks.register(registrar);
        PlantBlocks.register(registrar);
        TreeBlocks.register(registrar);
        WorldgenBlocks.register(registrar);
        LegacyVariantBlocks.register(registrar);
    }

    @FunctionalInterface
    public interface Registrar {
        Supplier<Block> register(String name, Supplier<Block> block, String itemName);
    }

    static void register(Registrar registrar, Function<Properties, Block> factory,
                         Supplier<Properties> properties, String... names) {
        for (String name : names) {
            registrar.register(name, () -> factory.apply(properties.get()), name);
        }
    }

    static void stairs(Registrar registrar, Supplier<Block> base, String... names) {
        for (String name : names) {
            registrar.register(name, () -> {
                Block block = base.get();
                return new StairBlock(block.defaultBlockState(),
                        Properties.ofLegacyCopy(block).noOcclusion());
            }, name);
        }
    }

    static void slabs(Registrar registrar, Material material, float hardness, String... names) {
        register(registrar, SlabBlock::new, () -> material.properties(hardness, 6.0F), names);
    }

    static void fences(Registrar registrar, String... names) {
        register(registrar, FenceBlock::new, () -> Material.WOOD.properties(2.0F, 3.0F), names);
    }

    static void fenceGates(Registrar registrar, String... names) {
        register(registrar, properties -> new FenceGateBlock(WoodType.OAK, properties),
                () -> Material.WOOD.properties(2.0F, 2.0F).noOcclusion(), names);
    }

    static void walls(Registrar registrar, String... names) {
        register(registrar, WallBlock::new, () -> Material.ROCK.properties(2.0F, 2.0F), names);
    }

    enum Material {
        ROCK(MapColor.STONE, SoundType.STONE, NoteBlockInstrument.BASEDRUM, true),
        IRON(MapColor.METAL, SoundType.METAL, NoteBlockInstrument.HARP, true),
        WOOD(MapColor.WOOD, SoundType.WOOD, NoteBlockInstrument.BASS, false),
        GROUND(MapColor.DIRT, SoundType.GRAVEL, NoteBlockInstrument.HARP, false),
        GRASS(MapColor.GRASS, SoundType.GRASS, NoteBlockInstrument.HARP, false),
        PLANTS(MapColor.PLANT, SoundType.GRASS, NoteBlockInstrument.HARP, false),
        CIRCUITS(MapColor.NONE, SoundType.STONE, NoteBlockInstrument.HARP, false);

        private final MapColor color;
        private final SoundType sound;
        private final NoteBlockInstrument instrument;
        private final boolean requiresTool;

        Material(MapColor color, SoundType sound, NoteBlockInstrument instrument, boolean requiresTool) {
            this.color = color;
            this.sound = sound;
            this.instrument = instrument;
            this.requiresTool = requiresTool;
        }

        Properties properties(float hardness, float resistance) {
            Properties properties = Properties.of().mapColor(color).sound(sound).instrument(instrument)
                    .strength(hardness, resistance);
            return requiresTool ? properties.requiresCorrectToolForDrops() : properties;
        }
    }
}

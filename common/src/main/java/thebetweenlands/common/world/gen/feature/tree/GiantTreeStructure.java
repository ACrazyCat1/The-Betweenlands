package thebetweenlands.common.world.gen.feature.tree;
import java.util.Optional;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import thebetweenlands.common.world.gen.feature.structure.LegacyStructureSites;

public final class GiantTreeStructure extends Structure {
    public static final MapCodec<GiantTreeStructure> CODEC = simpleCodec(GiantTreeStructure::new);
    public static final StructureType<GiantTreeStructure> TYPE = () -> CODEC;
    public static final StructurePieceType.ContextlessType PIECE = GiantTreePiece::new;

    public GiantTreeStructure(StructureSettings settings) {
        super(settings);
    }

    @Override
    public StructureType<?> type() {
        return TYPE;
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext context) {
        var chunk = context.chunkPos();
        var biomes = new BiomeManager((x, y, z) -> context.biomeSource().getNoiseBiome(x, y, z, context.randomState().sampler()),
                BiomeManager.obfuscateSeed(context.seed()));
        float chance = switch (LegacyStructureSites.populationBiome(biomes, chunk)) {
            case "swamplands" -> 0.75F;
            case "coarse_islands", "raised_isles" -> 0.10F;
            case "marsh_0", "marsh_1" -> 0.25F;
            default -> 0;
        };
        var random = LegacyStructureSites.random(context.seed(), chunk, "giant_tree");
        if (chance == 0 || LegacyStructureSites.attempts(chance, random) == 0) return Optional.empty();

        var generator = context.chunkGenerator();
        var heights = context.heightAccessor();
        var state = context.randomState();
        int surface = generator.getBaseHeight(chunk.getMinBlockX(), chunk.getMinBlockZ(), Heightmap.Types.WORLD_SURFACE_WG, heights, state);
        int x = chunk.getBlockX(8 + random.nextInt(16));
        int y = surface + random.nextInt(16) - 8;
        int z = chunk.getBlockZ(8 + random.nextInt(16));
        int ground = generator.getBaseHeight(x, z, Heightmap.Types.OCEAN_FLOOR_WG, heights, state);
        if (y != ground || y < generator.getSeaLevel() || y - 8 < heights.getMinBuildHeight()) return Optional.empty();

        var anchor = new BlockPos(x, y, z);
        long treeSeed = random.nextLong();
        var base = anchor.below(8);
        return Optional.of(new GenerationStub(anchor, pieces -> pieces.addPiece(new GiantTreePiece(base, treeSeed))));
    }
}

package thebetweenlands.common.world.gen;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.levelgen.DebugLevelSource;
import thebetweenlands.common.registries.BlockRegistry;

public final class BetweenlandsDebugLevelSource extends DebugLevelSource {
    public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(BlockRegistry.MOD_ID, "debug");
    public static final ResourceKey<DimensionType> DIMENSION_TYPE = ResourceKey.create(Registries.DIMENSION_TYPE, ID);
    public static final MapCodec<BetweenlandsDebugLevelSource> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(RegistryOps.retrieveElement(Biomes.PLAINS))
                    .apply(instance, instance.stable(BetweenlandsDebugLevelSource::new)));

    private static final int BLOCK_SPACING = 2;
    private final List<BlockState> states;
    private final int gridWidth;

    public BetweenlandsDebugLevelSource(Holder.Reference<Biome> biome) {
        super(biome);
        states = BuiltInRegistries.BLOCK.entrySet().stream()
                .filter(entry -> entry.getKey().location().getNamespace().equals(BlockRegistry.MOD_ID))
                .sorted((first, second) -> first.getKey().location().compareTo(second.getKey().location()))
                .flatMap(entry -> entry.getValue().getStateDefinition().getPossibleStates().stream())
                .toList();
        gridWidth = (int) Math.ceil(Math.sqrt(states.size()));
    }

    @Override
    protected MapCodec<? extends ChunkGenerator> codec() {
        return CODEC;
    }

    public static boolean usesVanillaDebugGrid(Level level) {
        return level.isDebug() && !level.dimensionTypeRegistration().is(DIMENSION_TYPE);
    }

    @Override
    public void applyBiomeDecoration(WorldGenLevel level, ChunkAccess chunk, StructureManager structures) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int x = chunk.getPos().getMinBlockX(); x <= chunk.getPos().getMaxBlockX(); x++) {
            for (int z = chunk.getPos().getMinBlockZ(); z <= chunk.getPos().getMaxBlockZ(); z++) {
                level.setBlock(pos.set(x, BARRIER_HEIGHT, z), BARRIER, Block.UPDATE_CLIENTS);
                BlockState state = stateAt(x, z);
                if (state != AIR) {
                    level.setBlock(pos.set(x, HEIGHT, z), state, Block.UPDATE_CLIENTS);
                }
            }
        }
    }

    private BlockState stateAt(int x, int z) {
        if (x <= 0 || z <= 0 || x % BLOCK_SPACING != 1 || z % BLOCK_SPACING != 1) {
            return AIR;
        }

        int column = x / BLOCK_SPACING;
        int row = z / BLOCK_SPACING;
        long index = (long) row * gridWidth + column;
        return column < gridWidth && index < states.size() ? states.get((int) index) : AIR;
    }
}

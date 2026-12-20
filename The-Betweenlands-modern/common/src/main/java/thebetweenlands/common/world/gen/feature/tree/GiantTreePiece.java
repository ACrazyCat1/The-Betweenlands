package thebetweenlands.common.world.gen.feature.tree;
import java.util.Random;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;

final class GiantTreePiece extends StructurePiece {
    private record Shape(BlockPos base, long seed) {}

    // Keep the generated shape shared across worker threads. Only retain recently used trees.
    private static final LoadingCache<Shape, TreeBlocks> TREES = CacheBuilder.newBuilder()
            .maximumSize(12).build(new CacheLoader<>() {
                @Override
                public TreeBlocks load(Shape shape) {
                    var tree = new TreeBlocks();
                    new WorldGenGiantTree().generate(tree, new Random(shape.seed()), shape.base());
                    return tree;
                }
            });

    private final Shape shape;

    GiantTreePiece(BlockPos base, long seed) {
        // Longest branches advance at most 32 blocks, with a canopy up to 19 blocks wider.
        super(GiantTreeStructure.PIECE, 0, new BoundingBox(base.getX() - 56, base.getY() - 32, base.getZ() - 56,
                base.getX() + 56, base.getY() + 124, base.getZ() + 56));
        shape = new Shape(base.immutable(), seed);
    }

    GiantTreePiece(CompoundTag tag) {
        super(GiantTreeStructure.PIECE, tag);
        shape = new Shape(BlockPos.of(tag.getLong("TreeBase")), tag.getLong("TreeSeed"));
    }

    @Override
    protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag tag) {
        tag.putLong("TreeBase", shape.base().asLong());
        tag.putLong("TreeSeed", shape.seed());
    }

    @Override
    public void postProcess(WorldGenLevel world, StructureManager structures, ChunkGenerator generator,
            RandomSource random, BoundingBox bounds, ChunkPos chunk, BlockPos reference) {
        TREES.getUnchecked(shape).placeChunk(world, chunk, bounds);
    }
}

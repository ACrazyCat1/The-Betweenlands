package thebetweenlands.common.world.gen.feature.tree;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.world.gen.feature.structure.StructurePlacement;

final class TreeBlocks {
    private final StructurePlacement terrain;
    private final Long2ObjectOpenHashMap<Long2ObjectOpenHashMap<BlockState>> chunks = new Long2ObjectOpenHashMap<>();

    TreeBlocks() {
        this(null);
    }

    TreeBlocks(StructurePlacement terrain) {
        this.terrain = terrain;
    }

    BlockState getBlockState(BlockPos pos) {
        if (terrain != null) return terrain.getBlockState(pos);
        var states = chunks.get(chunkKey(pos));
        return states == null ? Blocks.AIR.defaultBlockState() : states.getOrDefault(pos.asLong(), Blocks.AIR.defaultBlockState());
    }

    boolean isTrunkSpaceOccupied(BlockPos base, int radius, int height) {
        if (terrain == null) return false;
        var min = base.offset(-radius, 0, -radius);
        var max = base.offset(radius, height + 9, radius);
        if (!terrain.isAreaLoaded(min, max)) return true;
        var pos = new BlockPos.MutableBlockPos();
        for (int x = min.getX(); x <= max.getX(); x += 2) {
            for (int z = min.getZ(); z <= max.getZ(); z += 2) {
                for (int y = min.getY(); y <= max.getY(); y += 2) {
                    if (terrain.getBlockState(pos.set(x, y, z)).is(BlockTags.LOGS)) return true;
                }
            }
        }
        return false;
    }

    void setBlockState(BlockPos pos, BlockState state) {
        if (terrain != null) {
            terrain.setBlock(pos, state);
        } else {
            chunks.computeIfAbsent(chunkKey(pos), key -> new Long2ObjectOpenHashMap<>()).put(pos.asLong(), state);
        }
    }

    void placeChunk(WorldGenLevel world, ChunkPos chunk, BoundingBox bounds) {
        var states = chunks.get(chunk.toLong());
        if (states == null) return;
        var iterator = states.long2ObjectEntrySet().fastIterator();
        while (iterator.hasNext()) {
            var entry = iterator.next();
            var pos = BlockPos.of(entry.getLongKey());
            if (!bounds.isInside(pos)) continue;
            var terrain = world.getBlockState(pos);
            if (!terrain.is(Blocks.BEDROCK) && !terrain.hasBlockEntity()) {
                world.setBlock(pos, entry.getValue(), 2);
            }
        }
    }

    private static long chunkKey(BlockPos pos) {
        return ChunkPos.asLong(pos.getX() >> 4, pos.getZ() >> 4);
    }

    static Block block(String path) {
        return BuiltInRegistries.BLOCK.get(BlockRegistry.id(path));
    }
}

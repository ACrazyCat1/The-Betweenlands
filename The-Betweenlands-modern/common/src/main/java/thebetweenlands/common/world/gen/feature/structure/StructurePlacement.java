package thebetweenlands.common.world.gen.feature.structure;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.RandomizableContainer;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.storage.loot.LootTable;
import thebetweenlands.common.block.WaterloggableBlock;
import thebetweenlands.common.block.plant.ConnectedBushBlock;
import thebetweenlands.common.block.terrain.BetweenlandsLiquidBlock;
import thebetweenlands.common.block.terrain.BlockWisp;
import thebetweenlands.common.block.terrain.RootBlock;
import thebetweenlands.common.block.terrain.RubberLogBlock;
import thebetweenlands.common.world.storage.location.AmbienceLocations;

public final class StructurePlacement {
    private record Placement(BlockState state, ResourceKey<LootTable> loot, long seed) {}

    private AmbienceLocations.Location pendingLocation;
    private final WorldGenLevel level;
    private final Map<BlockPos, Placement> placements = new LinkedHashMap<>();

    public StructurePlacement(WorldGenLevel level) {
        this.level = level;
    }

    public boolean isBlockLoaded(BlockPos pos) {
        if (level.isOutsideBuildHeight(pos)) return false;
        if (level instanceof WorldGenRegion region) {
            var chunk = new ChunkPos(pos);
            var center = region.getCenter();
            return Math.abs(chunk.x - center.x) <= 1 && Math.abs(chunk.z - center.z) <= 1;
        }
        return level.hasChunkAt(pos);
    }

    public boolean isAreaLoaded(BlockPos a, BlockPos b) {
        return isBlockLoaded(a) && isBlockLoaded(b);
    }

    public BlockState getBlockState(BlockPos pos) {
        var entry = placements.get(pos);
        if (entry != null) return entry.state();
        return isBlockLoaded(pos) ? level.getBlockState(pos) : Blocks.BEDROCK.defaultBlockState();
    }

    int surfaceHeight(int x, int z) {
        return level.getHeight(level instanceof WorldGenRegion ? Heightmap.Types.OCEAN_FLOOR_WG : Heightmap.Types.OCEAN_FLOOR, x, z);
    }

    public boolean isFullBlock(BlockPos pos) {
        return isBlockLoaded(pos) && getBlockState(pos).isCollisionShapeFullBlock(level, pos);
    }

    public boolean isFaceSturdy(BlockPos pos, Direction face) {
        return isBlockLoaded(pos) && getBlockState(pos).isFaceSturdy(level, pos, face);
    }

    public boolean isAirBlock(BlockPos pos) {
        return getBlockState(pos).isAir();
    }

    public void setBlock(BlockPos pos, BlockState state) {
        if (state.getBlock() instanceof RootBlock) {
            state = WaterloggableBlock.withWater(state, getBlockState(pos).getFluidState());
        }
        placements.put(pos.immutable(), new Placement(state, null, 0));
    }

    void setLoot(BlockPos pos, BlockState state, ResourceKey<LootTable> table, long seed) {
        placements.put(pos.immutable(), new Placement(state, table, seed));
    }

    void addAmbienceLocation(AmbienceLocations.Location location) {
        pendingLocation = location;
    }

    void addAmbienceLocation(AmbienceLocations.Kind kind, BlockPos origin) {
        AmbienceLocations.add(level, kind, origin);
    }

    public boolean commit() {
        if (placements.isEmpty()) return false;
        for (var pos : placements.keySet()) {
            if (!isBlockLoaded(pos) || !level.ensureCanWrite(pos)) return false;
        }
        for (var entry : placements.entrySet()) {
            var pos = entry.getKey();
            var placement = entry.getValue();
            var placed = placement.state();
            if (placed.getBlock() instanceof BlockWisp) {
                placed = placed.setValue(BlockWisp.COLOR, level.getRandom().nextInt(4));
                level.scheduleTick(pos, placed.getBlock(), 40);
            }
            level.setBlock(pos, placed, Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
            if (placement.loot() != null && level.getBlockEntity(pos) instanceof RandomizableContainer container) {
                container.setLootTable(placement.loot(), placement.seed());
                container.setChanged();
            }
        }
        for (var entry : placements.entrySet()) {
            var pos = entry.getKey();
            var state = level.getBlockState(pos);
            var block = state.getBlock();
            if (block instanceof BetweenlandsLiquidBlock) {
                var fluid = state.getFluidState().getType();
                level.scheduleTick(pos, fluid, fluid.getTickDelay(level));
            } else if (block instanceof WallBlock || block instanceof FenceBlock || block instanceof StairBlock
                    || block instanceof RubberLogBlock || block instanceof ConnectedBushBlock) {
                if (level instanceof WorldGenRegion region) {
                    region.getChunk(pos).markPosForPostprocessing(pos);
                } else {
                    var connected = Block.updateFromNeighbourShapes(state, level, pos);
                    if (connected != state) level.setBlock(pos, connected, Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
                }
            }
        }
        if (pendingLocation != null) AmbienceLocations.add(level, pendingLocation);
        return true;
    }
}

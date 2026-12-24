package thebetweenlands.common.world.gen.feature.structure;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.RandomSource;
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
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.mobs.EntityFortressBossTeleporter;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.world.storage.location.LocationGuarded;
import net.minecraft.world.level.storage.loot.LootTable;
import thebetweenlands.common.block.WaterloggableBlock;
import thebetweenlands.common.block.container.BlockLootVessel;
import thebetweenlands.common.block.container.BlockWeedwoodChest;
import thebetweenlands.common.block.plant.ConnectedBushBlock;
import thebetweenlands.common.block.terrain.BetweenlandsLiquidBlock;
import thebetweenlands.common.block.terrain.BlockWisp;
import thebetweenlands.common.block.terrain.RootBlock;
import thebetweenlands.common.block.terrain.RubberLogBlock;
import thebetweenlands.common.loot.shared.SharedLootContainer;
import thebetweenlands.common.world.storage.location.AmbienceLocations;

public final class StructurePlacement {
    private record Placement(BlockState state, ResourceKey<LootTable> loot, long seed) {}

    private record SharedLoot(UUID id, RandomSource random, long seed,
                              ResourceKey<LootTable> chest, ResourceKey<LootTable> pot) {}

    private SharedLoot sharedLoot;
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

    void beginSharedLoot(RandomSource random, String structure) {
        sharedLoot = new SharedLoot(UUID.randomUUID(), RandomSource.create(random.nextLong()), random.nextLong(),
                WorldGenHelper.loot(structure + "_chest"), WorldGenHelper.loot(structure + "_pot"));
    }

    public void setBlock(BlockPos pos, BlockState state) {
        if (sharedLoot != null) {
            var table = state.getBlock() instanceof BlockWeedwoodChest ? sharedLoot.chest
                    : state.getBlock() instanceof BlockLootVessel ? sharedLoot.pot : null;
            if (table != null) {
                setLoot(pos, state, table, sharedLoot.random.nextLong());
                return;
            }
        }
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

    void placeFortressTeleporter(BlockPos origin) {
        var server = level.getLevel();
        var teleporter = (EntityFortressBossTeleporter) BuiltInRegistries.ENTITY_TYPE
                .get(BlockRegistry.id("fortress_boss_teleporter")).create(server);
        if (teleporter == null) return;
        teleporter.setPos(Vec3.atLowerCornerOf(origin.offset(16, 30, 16)));
        teleporter.setTeleportDestination(Vec3.atLowerCornerOf(origin).add(16, 36.2, 16));
        teleporter.setBossSpawnPosition(origin.offset(16, 41, 16));
        if (!level.addFreshEntity(teleporter)) return;
        long[] guarded = placements.entrySet().stream().filter(e -> LocationGuarded.isProtectedBlock(e.getValue().state()))
                .mapToLong(e -> e.getKey().asLong()).toArray();
        BlockPos tower = origin.immutable();
        server.getServer().execute(() -> LocationGuarded.guardTower(server, tower, guarded));
    }

    public boolean commit() {
        if (placements.isEmpty()) return false;
        for (var pos : placements.keySet()) {
            if (!isBlockLoaded(pos) || !level.ensureCanWrite(pos)) return false;
        }
        // Count final placements only. Defer SavedData access until a server-side inventory opens.
        var inventories = new HashMap<ResourceKey<LootTable>, Integer>();
        if (sharedLoot != null) {
            for (var placement : placements.values()) {
                if (placement.loot != null) inventories.merge(placement.loot, 1, Integer::sum);
            }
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
                if (sharedLoot != null && container instanceof SharedLootContainer shared
                        && (placement.loot == sharedLoot.chest || placement.loot == sharedLoot.pot)) {
                    var link = new SharedLootContainer.Link(sharedLoot.id, sharedLoot.seed, inventories.get(placement.loot));
                    shared.setSharedLootTable(link, placement.loot, placement.seed);
                } else {
                    container.setLootTable(placement.loot(), placement.seed());
                    container.setChanged();
                }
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

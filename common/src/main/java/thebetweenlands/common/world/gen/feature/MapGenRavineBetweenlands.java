package thebetweenlands.common.world.gen.feature;
import java.util.Random;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.CarvingMask;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.Aquifer;
import net.minecraft.world.level.levelgen.carver.CarverConfiguration;
import net.minecraft.world.level.levelgen.carver.CarvingContext;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.worldgen.TerrainDensity;
import static thebetweenlands.common.world.gen.feature.MapGenCavesBetweenlands.CAVE_WATER_HEIGHT;

public final class MapGenRavineBetweenlands extends WorldCarver<CarverConfiguration> {
    private static final int RANGE = 8;
    private static final int HEIGHT = 256;
    private static final ResourceKey<Block> BETWEENSTONE = blockKey("betweenstone");
    private static final ResourceKey<Block> PITSTONE = blockKey("pitstone");
    private static final ResourceKey<Biome> SWAMPLANDS = biomeKey("swamplands");
    private static final ResourceKey<Biome> SLUDGE_PLAINS = biomeKey("sludge_plains");
    private static final ResourceKey<Biome> SLUDGE_PLAINS_CLEARING = biomeKey("sludge_plains_clearing");

    private final Supplier<? extends Block> swampWater;

    public MapGenRavineBetweenlands(Supplier<? extends Block> swampWater) {
        super(CarverConfiguration.CODEC.codec());
        this.swampWater = swampWater;
    }

    @Override
    public int getRange() {
        return RANGE;
    }

    @Override
    public boolean isStartChunk(CarverConfiguration config, RandomSource random) {
        // The legacy start chance is evaluated per origin in recursiveGenerate.
        return random.nextFloat() < config.probability;
    }

    @Override
    public boolean carve(CarvingContext context, CarverConfiguration config, ChunkAccess chunk,
            Function<BlockPos, Holder<Biome>> biomes, RandomSource random, Aquifer aquifer,
            ChunkPos origin, CarvingMask mask) {
        // Both configured carvers run on the target origin. Visit the surrounding
        // origins here so every ravine section is carved after the target's caves.
        return origin.equals(chunk.getPos())
                && generate(TerrainDensity.generationSeed(context.randomState()), config, chunk, biomes, mask);
    }

    public boolean generate(long seed, CarverConfiguration config, ChunkAccess chunk,
            Function<BlockPos, Holder<Biome>> biomes, CarvingMask mask) {
        var target = chunk.getPos();
        var random = new Random(seed);
        long xSalt = random.nextLong(), zSalt = random.nextLong();
        var water = swampWater.get().defaultBlockState();
        var widths = new float[HEIGHT];
        boolean carved = false;
        for (int x = target.x - RANGE; x <= target.x + RANGE; x++) {
            for (int z = target.z - RANGE; z <= target.z + RANGE; z++) {
                random.setSeed(x * xSalt ^ z * zSalt ^ seed);
                carved |= recursiveGenerate(random, x, z, config, chunk, biomes, mask, water, widths);
            }
        }
        return carved;
    }

    private boolean recursiveGenerate(Random random, int chunkX, int chunkZ, CarverConfiguration config,
            ChunkAccess chunk, Function<BlockPos, Holder<Biome>> biomes, CarvingMask mask, BlockState water, float[] widths) {
        if (random.nextInt(60) != 0) return false;
        double x = chunkX * 16 + random.nextInt(16);
        double y = random.nextInt(random.nextInt(80) + 8) + 20;
        double z = chunkZ * 16 + random.nextInt(16);

        boolean carved = false;
        // Keep the original loop condition. It draws again before the next branch.
        for (int branch = 0; branch < 1 + (random.nextInt(5) == 0 ? 2 : 0); branch++) {
            float yaw = random.nextFloat() * ((float) Math.PI * 2F);
            float pitch = (random.nextFloat() - 0.5F) * 2F / 8F;
            float width = (random.nextFloat() * 2F + random.nextFloat()) * 2F;
            carved |= addTunnel(random.nextLong(), config, chunk, biomes, mask, water, widths, x, y, z, width, yaw, pitch);
        }
        return carved;
    }

    private boolean addTunnel(long seed, CarverConfiguration config, ChunkAccess chunk,
            Function<BlockPos, Holder<Biome>> biomes, CarvingMask mask, BlockState water, float[] widths,
            double x, double y, double z, float width, float yaw, float pitch) {
        var random = new Random(seed);
        int distanceLimit = (RANGE - 1) * 16;
        int length = distanceLimit - random.nextInt(distanceLimit / 4);
        float band = 1F;
        for (int yIndex = 0; yIndex < widths.length; yIndex++) {
            if (yIndex == 0 || random.nextInt(3) == 0) {
                band = 1F + random.nextFloat() * random.nextFloat();
            }
            widths[yIndex] = band * band;
        }

        float yawChange = 0F, pitchChange = 0F;
        boolean carved = false;
        var target = chunk.getPos();
        for (int step = 0; step < length; step++) {
            double radius = 1.5 + Mth.sin(step * (float) Math.PI / length) * width;
            double horizontalRadius = radius * (0.75 + random.nextFloat() * 0.25);
            double verticalRadius = radius * 3.0 * (0.75 + random.nextFloat() * 0.25);

            float horizontalSpeed = Mth.cos(pitch);
            x += Mth.cos(yaw) * horizontalSpeed;
            y += Mth.sin(pitch);
            z += Mth.sin(yaw) * horizontalSpeed;
            pitch = pitch * 0.7F + pitchChange * 0.05F;
            yaw += yawChange * 0.05F;
            pitchChange = pitchChange * 0.8F + (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 2F;
            yawChange = yawChange * 0.5F + (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 4F;

            if (random.nextInt(4) == 0) continue;
            if (!canReach(target, x, z, step, length, width)) break;
            double reach = 16 + horizontalRadius * 2;
            if (Math.abs(x - target.getMiddleBlockX()) <= reach && Math.abs(z - target.getMiddleBlockZ()) <= reach) {
                carved |= carveSection(config, chunk, biomes, mask, water, widths, x, y, z, horizontalRadius, verticalRadius);
            }
        }
        return carved;
    }

    private boolean carveSection(CarverConfiguration config, ChunkAccess chunk, Function<BlockPos, Holder<Biome>> biomes,
            CarvingMask mask, BlockState water, float[] widths, double x, double y, double z,
            double radius, double verticalRadius) {
        var target = chunk.getPos();
        int minX = Math.max(0, Mth.floor(x - radius) - target.getMinBlockX() - 1);
        int maxX = Math.min(16, Mth.floor(x + radius) - target.getMinBlockX() + 1);
        int minZ = Math.max(0, Mth.floor(z - radius) - target.getMinBlockZ() - 1);
        int maxZ = Math.min(16, Mth.floor(z + radius) - target.getMinBlockZ() + 1);
        int minY = Math.max(Math.max(1, chunk.getMinBuildHeight()), Mth.floor(y - verticalRadius) - 1);
        int maxY = Math.min(Math.min(HEIGHT - 8, chunk.getMaxBuildHeight() - 2), Mth.floor(y + verticalRadius) + 1);
        if (minX >= maxX || minZ >= maxZ || minY >= maxY) return false;

        var pos = new BlockPos.MutableBlockPos();
        for (int localX = minX; localX < maxX; localX++) {
            for (int localZ = minZ; localZ < maxZ; localZ++) {
                boolean edge = localX == minX || localX == maxX - 1 || localZ == minZ || localZ == maxZ - 1;
                for (int scanY = maxY + 1; scanY >= minY - 1 && scanY > CAVE_WATER_HEIGHT; scanY--) {
                    pos.set(target.getBlockX(localX), scanY, target.getBlockZ(localZ));
                    if (isOceanBlock(chunk, pos, water)) return false;
                    // Interior columns only inspect the top and bottom of the box.
                    if (!edge && scanY == maxY + 1) scanY = minY;
                }
            }
        }

        boolean carved = false;
        for (int localX = minX; localX < maxX; localX++) {
            int blockX = target.getBlockX(localX);
            double dx = (blockX + 0.5 - x) / radius;
            for (int localZ = minZ; localZ < maxZ; localZ++) {
                int blockZ = target.getBlockZ(localZ);
                double dz = (blockZ + 0.5 - z) / radius;
                double distance = dx * dx + dz * dz;
                if (distance >= 1) continue;

                var biome = biomes.apply(pos.set(blockX, 0, blockZ));
                var top = topBlock(biome);
                var filler = block(biome.is(SWAMPLANDS) ? "coarse_swamp_dirt" : "swamp_dirt");
                boolean foundTop = false;
                for (int blockY = maxY; blockY > minY; blockY--) {
                    double dy = (blockY - 0.5 - y) / verticalRadius;
                    if (distance * widths[blockY - 1] + dy * dy / 6 >= 1 || mask.get(localX, blockY, localZ)) continue;
                    pos.set(blockX, blockY, blockZ);
                    var state = chunk.getBlockState(pos);
                    foundTop |= state.is(top);
                    if (digBlock(config, chunk, pos, state, top, filler, water, foundTop, mask)) {
                        mask.set(localX, blockY, localZ);
                        carved = true;
                    }
                }
            }
        }
        return carved;
    }

    private static boolean isOceanBlock(ChunkAccess chunk, BlockPos pos, BlockState water) {
        return pos.getY() > CAVE_WATER_HEIGHT && chunk.getBlockState(pos).is(water.getBlock());
    }

    private boolean digBlock(CarverConfiguration config, ChunkAccess chunk, BlockPos pos, BlockState state,
            Block top, Block filler, BlockState water, boolean foundTop, CarvingMask mask) {
        if (!canReplaceBlock(config, state)
                || !(state.is(BETWEENSTONE) || state.is(PITSTONE) || state.is(top) || state.is(filler))) {
            return false;
        }
        if (pos.getY() <= CAVE_WATER_HEIGHT) {
            chunk.setBlockState(pos, water, false);
        } else {
            chunk.setBlockState(pos, AIR, false);
            var below = pos.below();
            if (foundTop && !mask.get(below.getX() & 15, below.getY(), below.getZ() & 15)
                    && chunk.getBlockState(below).is(filler)) {
                chunk.setBlockState(below, top.defaultBlockState(), false);
            }
        }
        return true;
    }

    private static Block topBlock(Holder<Biome> biome) {
        if (biome.is(SWAMPLANDS)) return block("dead_grass");
        if (biome.is(SLUDGE_PLAINS)) return block("mud");
        if (biome.is(SLUDGE_PLAINS_CLEARING)) return block("compacted_mud");
        return block("swamp_grass");
    }

    private static Block block(String name) {
        return BuiltInRegistries.BLOCK.get(blockKey(name).location());
    }

    private static ResourceKey<Block> blockKey(String name) {
        return ResourceKey.create(Registries.BLOCK, BlockRegistry.id(name));
    }

    private static ResourceKey<Biome> biomeKey(String name) {
        return ResourceKey.create(Registries.BIOME, BlockRegistry.id(name));
    }
}

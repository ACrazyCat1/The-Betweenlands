package thebetweenlands.common.world.gen.feature.structure;
import java.util.ArrayList;
import java.util.function.Supplier;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.WorldgenRegistry;
import thebetweenlands.common.world.gen.feature.structure.LegacyStructureSites.Site;
import thebetweenlands.common.world.storage.location.AmbienceLocations;

public final class RuinFeatures {
    private RuinFeatures() {}

    public static void register(WorldgenRegistry.Registrar<Feature<?>> features) {
        features.register("small_ruins", () -> new RuinFeature(WorldGenSmallRuins::new, Site.SMALL_RUINS, "small_ruins"));
        features.register("abandoned_shack", () -> new RuinFeature(WorldGenMudStructures::new, Site.SHACK, "abandoned_shack"));
        features.register("underwater_ruins", () -> new RuinFeature(WorldGenUnderwaterRuins::new, Site.UNDERWATER_RUINS, "underwater_ruins"));
        features.register("underground_ruins", () -> new RuinFeature(WorldGenUndergroundRuins::new, Site.UNDERGROUND_RUINS, "underground_ruins"));
        features.register("tar_pool_dungeon", () -> new RuinFeature(WorldGenTarPoolDungeon::new, Site.TAR_POOL, "tar_pool_dungeon"));
        features.register("druid_circle", () -> new RuinFeature(WorldGenDruidCircle::new, Site.DRUID_CIRCLE, "druid_circle"));
        features.register("cragrock_tower", () -> new RuinFeature(WorldGenCragrockTower::new, Site.TOWER, "cragrock_tower"));
        features.register("waystone", WorldGenWaystone::new);
        features.register("small_dungeon", () -> new RuinFeature(WorldGenSpawnerStructure::new, Site.SMALL_DUNGEON, "small_dungeon"));
        features.register("sunken_idol_head", () -> new RuinFeature(WorldGenIdolHeads::new, Site.IDOL, "sunken_idol_head"));
        features.register("chiromaw_nest", () -> new RuinFeature(WorldGenChiromawNest::new, Site.NEST, "chiromaw_nest"));
        features.register("wight_fortress", () -> new RuinFeature(WorldGenWightFortress::new, Site.FORTRESS, "wight_fortress"));
        features.register("cave_spawner", () -> new RuinFeature(WorldGenSpawner::new, Site.CAVE_SPAWNER, "cave_spawner"));
        features.register("spirit_tree_clearing", () -> new RuinFeature(WorldGenSpiritTreeStructure::new, Site.SPIRIT_TREE, "spirit_tree_clearing"));
        features.register("sludge_worm_light_tower", () -> new RuinFeature(WorldGenSludgeWormLightTower::new, Site.SLUDGE_TOWER, "sludge_worm_light_tower"));
    }

    private static final class RuinFeature extends Feature<NoneFeatureConfiguration> {
        private static final ResourceKey<Biome> MARSH_0 = LegacyStructureSites.biome("marsh_0");
        private static final ResourceKey<Biome> MARSH_1 = LegacyStructureSites.biome("marsh_1");
        private static final ResourceKey<Biome> SWAMPLANDS_CLEARING = LegacyStructureSites.biome("swamplands_clearing");
        private static final ResourceKey<Biome> SLUDGE_PLAINS_CLEARING = LegacyStructureSites.biome("sludge_plains_clearing");
        private static final int SLUDGE_ANCHOR_OFFSET = 16;
        private static final TagKey<Biome> DRUID_SWAMPS = TagKey.create(Registries.BIOME,
                BlockRegistry.id("has_druid_circle"));
        private final Supplier<? extends WorldGenHelper> generator;
        private final Site site;

        private final String name;

        RuinFeature(Supplier<? extends WorldGenHelper> generator, Site site, String name) {
            super(NoneFeatureConfiguration.CODEC);
            this.generator = generator;
            this.site = site;
            this.name = name;
        }

        @Override
        public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
            var level = context.level();
            if (level instanceof WorldGenRegion && !level.getLevel().getServer().getWorldData().worldGenOptions().generateStructures()) {
                return false;
            }
            if (level instanceof WorldGenRegion region) {
                return site == Site.DRUID_CIRCLE ? decorateDruidCircle(region) : decorate(region);
            }
            return generate(new StructurePlacement(level), context.random(), context.origin(), level.getLevel().dimension().equals(Level.OVERWORLD), false);
        }

        private boolean decorate(WorldGenRegion region) {
            var center = region.getCenter();
            var biomes = region.getBiomeManager().withDifferentSource(region::getUncachedNoiseBiome);
            if (site == Site.SPIRIT_TREE || site == Site.SLUDGE_TOWER) return decorateClearing(region, biomes);
            if (site != Site.FORTRESS) return decorateChunk(region, biomes, center);
            // A 33-block fortress must be written by its middle chunk to fit the decoration region.
            boolean generated = false;
            for (int x = -2; x <= -1; x++) {
                for (int z = -2; z <= -1; z++) {
                    generated |= decorateChunk(region, biomes, new ChunkPos(center.x + x, center.z + z));
                }
            }
            return generated;
        }

        private boolean decorateDruidCircle(WorldGenRegion region) {
            if (!region.getLevel().dimension().equals(Level.OVERWORLD)) return false;
            var center = region.getCenter();
            var random = LegacyStructureSites.random(region.getSeed(), center, name);
            var biomes = region.getBiomeManager().withDifferentSource(region::getUncachedNoiseBiome);
            var world = new StructurePlacement(region);
            for (int x = 7; x <= 25; x++) {
                for (int z = 7; z <= 25; z++) {
                    var pos = center.getWorldPosition().offset(x, 0, z);
                    var biome = biomes.getBiome(pos);
                    if (!biome.is(DRUID_SWAMPS)) continue;
                    pos = pos.atY(LegacyStructureSites.surface(region, pos.getX(), pos.getZ()));
                    if (!SurfaceType.MIXED_GROUND.matches(world.getBlockState(pos.below()))
                            || !WorldGenDruidCircle.canGenerateAt(world, pos)) continue;
                    return random.nextInt(80) == 0 && generate(world, random, pos, true, true);
                }
            }
            return false;
        }

        private boolean decorateClearing(WorldGenRegion region, BiomeManager biomes) {
            var center = region.getCenter();
            var world = new StructurePlacement(region);
            boolean sludge = site == Site.SLUDGE_TOWER;
            var clearing = sludge ? SLUDGE_PLAINS_CLEARING : SWAMPLANDS_CLEARING;
            int range = sludge ? WorldGenSludgeWormLightTower.CLEARING_RANGE : WorldGenSpiritTreeStructure.CLEARING_RANGE;
            int ownerOffset = sludge ? WorldGenSludgeWormLightTower.CENTER_OFFSET - SLUDGE_ANCHOR_OFFSET : 0;
            int maxSourceOffset = sludge ? 1 : 0;
            for (int cx = -1; cx <= maxSourceOffset; cx++) {
                for (int cz = -1; cz <= maxSourceOffset; cz++) {
                    var source = new ChunkPos(center.x + cx, center.z + cz);
                    if (LegacyStructureSites.frequency(site, LegacyStructureSites.populationBiome(biomes, source)) == 0) continue;
                    int y = LegacyStructureSites.surface(region, source.getMinBlockX(), source.getMinBlockZ());
                    var candidates = new ArrayList<BlockPos>();
                    for (int x = 0; x < 32; x += 3) {
                        for (int z = 0; z < 32; z += 3) {
                            var pos = new BlockPos(source.getBlockX(x), y, source.getBlockZ(z));
                            if (!new ChunkPos(pos.offset(ownerOffset, 0, ownerOffset)).equals(center)) continue;
                            if (!biomes.getBiome(pos.north(range)).is(clearing)
                                    || !biomes.getBiome(pos.east(range)).is(clearing)
                                    || !biomes.getBiome(pos.south(range)).is(clearing)
                                    || !biomes.getBiome(pos.west(range)).is(clearing)) continue;
                            // Legacy getHeightValue used the current Y as its local Z argument.
                            int heightZ = (pos.getZ() & ~15) | (y & 15);
                            int top = LegacyStructureSites.surface(region, pos.getX(), heightZ);
                            for (int down = 0; down < 8; down++) {
                                var floor = pos.atY(top - down);
                                if (SurfaceType.MIXED_GROUND.matches(world.getBlockState(floor))) {
                                    candidates.add(floor.above());
                                    break;
                                }
                            }
                        }
                    }
                    var random = LegacyStructureSites.random(region.getSeed(), source, name);
                    LegacyStructureSites.attempts(1, random);
                    Util.shuffle(candidates, random);
                    for (var candidate : candidates) {
                        if (sludge) {
                            candidate = candidate.offset(-SLUDGE_ANCHOR_OFFSET, 0, -SLUDGE_ANCHOR_OFFSET);
                            if (biomes.getBiome(candidate).is(clearing)) {
                                candidate = candidate.atY(WorldGenSludgeWormLightTower.CLEARING_Y);
                            }
                        }
                        if (generate(new StructurePlacement(region), random, candidate, false, true)) return true;
                    }
                }
            }
            return false;
        }

        private boolean decorateChunk(WorldGenRegion region, BiomeManager biomes, ChunkPos chunk) {
            float frequency = LegacyStructureSites.frequency(site, LegacyStructureSites.populationBiome(biomes, chunk));
            if (frequency == 0) return false;
            var random = LegacyStructureSites.random(region.getSeed(), chunk, name);
            int count = LegacyStructureSites.attempts(frequency, random);
            if (count == 0) return false;
            int surface = LegacyStructureSites.surface(region, chunk.getMinBlockX(), chunk.getMinBlockZ());
            int seaGround = site == Site.TOWER ? LegacyStructureSites.seaGround(new StructurePlacement(region), chunk, surface) : surface;
            boolean generated = false;
            for (int i = 0; i < count; i++) {
                var pos = LegacyStructureSites.candidate(site, chunk, surface, seaGround, random);
                if (site == Site.FORTRESS) {
                    if (!new ChunkPos(pos.offset(16, 0, 16)).equals(region.getCenter())) continue;
                    if (!isMarsh(biomes, pos) || !isMarsh(biomes, pos.offset(32, 0, 0))
                            || !isMarsh(biomes, pos.offset(0, 0, 32)) || !isMarsh(biomes, pos.offset(32, 0, 32))) continue;
                    var world = new StructurePlacement(region);
                    if (!world.isAirBlock(pos) || !SurfaceType.MIXED_GROUND.matches(world.getBlockState(pos.below()))) continue;
                }
                if (site == Site.NEST) pos = pos.atY(LegacyStructureSites.surface(region, pos.getX(), pos.getZ()));
                generated |= generate(new StructurePlacement(region), random, pos, false, true);
            }
            return generated;
        }

        private boolean generate(StructurePlacement world, RandomSource random, BlockPos origin, boolean overworld, boolean natural) {
            var ground = world.getBlockState(origin.below());
            boolean valid = switch (site) {
                case SMALL_RUINS, TOWER, SMALL_DUNGEON -> world.isAirBlock(origin) && SurfaceType.MIXED_GROUND.matches(ground);
                case SHACK -> world.isAirBlock(origin) && ground.is(WorldGenHelper.state("mud").getBlock());
                case UNDERWATER_RUINS, IDOL -> SurfaceType.MIXED_GROUND.matches(ground)
                        && SurfaceType.WATER.matches(world.getBlockState(origin.above()));
                case UNDERGROUND_RUINS -> world.isAirBlock(origin) && SurfaceType.UNDERGROUND.matches(ground);
                case TAR_POOL, CAVE_SPAWNER, FORTRESS, SLUDGE_TOWER -> true;
                case NEST -> origin.getY() >= 145 && world.isAirBlock(origin) && SurfaceType.MIXED_GROUND.matches(ground);
                case DRUID_CIRCLE -> overworld;
                case SPIRIT_TREE -> SurfaceType.MIXED_GROUND.matches(ground);
            };
            if (!valid) return false;
            var anchor = site == Site.NEST || site == Site.UNDERWATER_RUINS && !natural ? origin.below() : origin;
            if (!generator.get().generate(world, random, anchor) || !world.commit()) return false;
            if (site == Site.SPIRIT_TREE) world.addAmbienceLocation(AmbienceLocations.Kind.SPIRIT_TREE, anchor);
            if (site == Site.FORTRESS) {
                world.addAmbienceLocation(AmbienceLocations.Kind.WIGHT_FORTRESS, anchor);
                world.placeFortressTeleporter(anchor);
            }
            return true;
        }

        private static boolean isMarsh(BiomeManager biomes, BlockPos pos) {
            var biome = biomes.getBiome(pos);
            return biome.is(MARSH_0) || biome.is(MARSH_1);
        }

    }
}

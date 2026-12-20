package thebetweenlands.common.world.gen.feature;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.block.structure.BlockSimulacrum;
import thebetweenlands.common.tile.TileEntityOfferingTable;
import thebetweenlands.common.world.gen.biome.decorator.DecoratorPositionProvider;
import static thebetweenlands.common.world.gen.biome.decorator.BiomeDecoratorBetweenlands.state;
import static thebetweenlands.common.world.gen.biome.decorator.DecoratorPositionProvider.*;
import static thebetweenlands.common.world.gen.feature.structure.SurfaceType.DIRT;

public final class WorldGenSimulacrum {
    private static final Direction[] HORIZONTAL = {Direction.SOUTH, Direction.WEST, Direction.NORTH, Direction.EAST};

    public enum Kind {
        DEEPMAN("deepman"), LAKE_CAVERN("lake_cavern"), ROOTMAN("rootman");

        private final String id;

        Kind(String id) {
            this.id = id;
        }
    }

    private WorldGenSimulacrum() {}

    public static boolean generate(DecoratorPositionProvider decorator, Kind kind) {
        var world = decorator.world();
        var random = decorator.random();
        var pos = switch (kind) {
            case DEEPMAN -> decorator.randomPos(8, CAVE_START - 10, 2 * (CAVE_START - 10) - PITSTONE_HEIGHT);
            case LAKE_CAVERN -> new BlockPos(decorator.randomX(8), CAVE_WATER_HEIGHT + 3, decorator.randomZ(8));
            case ROOTMAN -> decorator.randomPos(8, LAYER_HEIGHT + 16, LAYER_HEIGHT + 48);
        };
        if (!world.isEmptyBlock(pos)) return false;
        for (int i = 0; i < 8 && world.isEmptyBlock(pos); i++) pos = pos.below();
        pos = pos.above();
        if (!world.isEmptyBlock(pos) || !isSupported(decorator, pos) || !canGenerateHere(decorator, kind, pos)) return false;

        random.nextInt(1);
        Direction facing = null;
        if (kind != Kind.ROOTMAN && random.nextInt(3) != 0) {
            var order = new java.util.ArrayList<>(java.util.List.of(HORIZONTAL));
            Util.shuffle(order, random);
            for (var dir : order) {
                var beside = pos.relative(dir);
                if (!world.isEmptyBlock(beside) || !isSupported(decorator, beside)) continue;
                var table = state("offering_table").setValue(BlockStateProperties.HORIZONTAL_FACING, dir.getOpposite());
                if (decorator.setBlock(beside, table)) {
                    facing = dir;
                    if (world.getBlockEntity(beside) instanceof TileEntityOfferingTable entity) {
                        var key = ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.fromNamespaceAndPath(
                                BlockRegistry.MOD_ID, "loot/" + kind.id + "_simulacrum_offerings"));
                        var level = world.getLevel();
                        var loot = level.getServer().reloadableRegistries().getLootTable(key);
                        var items = loot.getRandomItems(new LootParams.Builder(level).create(LootContextParamSets.EMPTY), random.nextLong());
                        if (!items.isEmpty()) entity.setOffering(items.getFirst());
                    }
                }
                break;
            }
        }

        var statue = state("simulacrum_" + kind.id).setValue(BlockSimulacrum.VARIANT, random.nextInt(3) + 1)
                .setValue(BlockStateProperties.HORIZONTAL_FACING, facing == null ? HORIZONTAL[random.nextInt(4)] : facing);
        if (!decorator.setBlock(pos, statue)) return false;
        int torches = random.nextInt(3);
        var candle = state("mud_flower_pot_candle");
        for (int i = 0; i < 32 && torches > 0; i++) {
            int dx = random.nextInt(5) - 2;
            int dz = random.nextInt(5) - 2;
            if ((dx != 0 || dz != 0) && Math.abs(dx) + Math.abs(dz) <= 2) {
                var target = pos.offset(dx, random.nextInt(3) - 2, dz);
                if (world.isEmptyBlock(target) && isSupported(decorator, target) && decorator.setBlock(target, candle)) torches--;
            }
        }
        return true;
    }

    private static boolean isSupported(DecoratorPositionProvider decorator, BlockPos pos) {
        var below = pos.below();
        return decorator.world().getBlockState(below).isFaceSturdy(decorator.world(), below, Direction.UP);
    }

    private static boolean canGenerateHere(DecoratorPositionProvider decorator, Kind kind, BlockPos pos) {
        var world = decorator.world();
        var ground = world.getBlockState(pos.below());
        return switch (kind) {
            case DEEPMAN -> ground.is(state("betweenstone").getBlock());
            case LAKE_CAVERN -> {
                if (!ground.is(state("pitstone").getBlock())) yield false;
                boolean waterNearby = false;
                for (var dir : HORIZONTAL) {
                    var shore = pos.relative(dir, 3);
                    waterNearby |= !world.getFluidState(shore.below()).isEmpty() || !world.getFluidState(shore.below(2)).isEmpty();
                }
                yield waterNearby;
            }
            case ROOTMAN -> {
                if (!ground.is(state("giant_root").getBlock())) yield false;
                int top = decorator.height(pos.getX(), pos.getZ());
                var surface = world.getBlockState(pos.atY(top - 1));
                yield top > LAYER_HEIGHT + 24 && (DIRT.matches(surface) || surface.is(state("swamp_grass").getBlock()));
            }
        };
    }
}

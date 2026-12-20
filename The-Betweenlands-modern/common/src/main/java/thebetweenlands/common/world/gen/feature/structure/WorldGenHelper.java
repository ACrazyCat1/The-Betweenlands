package thebetweenlands.common.world.gen.feature.structure;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.storage.loot.LootTable;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.block.container.BlockLootVessel;
import thebetweenlands.common.block.terrain.BetweenlandsLogBlock;
import thebetweenlands.common.block.terrain.BetweenlandsLogBlock.LogAxis;

public abstract class WorldGenHelper {
    protected int width;
    protected int depth;

    protected enum EnumRotationSequence { STAIR, UPSIDE_DOWN_STAIR, LOG_SIDEWAYS, PILLAR_SIDEWAYS }

    protected abstract boolean generate(StructurePlacement world, RandomSource random, BlockPos origin);

    protected static BlockState state(String name) {
        return BuiltInRegistries.BLOCK.getOptional(BlockRegistry.id(name))
                .orElseThrow(() -> new IllegalStateException("Missing structure block " + name)).defaultBlockState();
    }

    protected static ResourceKey<LootTable> loot(String name) {
        return ResourceKey.create(Registries.LOOT_TABLE,
                BlockRegistry.id("loot/" + name));
    }

    protected BlockPos rotatePos(int x, int y, int z, int offsetX, int offsetY, int offsetZ, int rotation) {
        x -= width / 2;
        z -= depth / 2;
        return switch (rotation) {
            case 0 -> new BlockPos(x + offsetX, y + offsetY, z + offsetZ);
            case 1 -> new BlockPos(x + offsetZ, y + offsetY, z + depth - offsetX - 1);
            case 2 -> new BlockPos(x + width - offsetX - 1, y + offsetY, z + depth - offsetZ - 1);
            case 3 -> new BlockPos(x + width - offsetZ - 1, y + offsetY, z + offsetX);
            default -> throw new IllegalArgumentException("Invalid structure rotation " + rotation);
        };
    }

    protected void rotatedCubeVolume(StructurePlacement world, int x, int y, int z, int offsetX, int offsetY,
            int offsetZ, BlockState state, int sizeWidth, int sizeHeight, int sizeDepth, int rotation) {
        for (int dy = 0; dy < sizeHeight; dy++) {
            for (int dx = 0; dx < sizeWidth; dx++) {
                for (int dz = 0; dz < sizeDepth; dz++) {
                    world.setBlock(rotatePos(x, y, z, offsetX + dx, offsetY + dy, offsetZ + dz, rotation), state);
                }
            }
        }
    }

    protected void rotatedCubeVolume(StructurePlacement world, java.util.function.Predicate<BlockPos> canPlace,
            int x, int y, int z, int offsetX, int offsetY, int offsetZ, BlockState state,
            int sizeWidth, int sizeHeight, int sizeDepth, int rotation) {
        rotatedCubeVolume(world, canPlace, x, y, z, offsetX, offsetY, offsetZ, state, sizeWidth, sizeHeight, sizeDepth, rotation, null);
    }

    protected void rotatedCubeVolume(StructurePlacement world, java.util.function.Predicate<BlockPos> canPlace,
            int x, int y, int z, int offsetX, int offsetY, int offsetZ, BlockState state,
            int sizeWidth, int sizeHeight, int sizeDepth, int rotation, java.util.function.Consumer<BlockPos> afterPlacement) {
        for (int dy = 0; dy < sizeHeight; dy++) {
            for (int dx = 0; dx < sizeWidth; dx++) {
                for (int dz = 0; dz < sizeDepth; dz++) {
                    var pos = rotatePos(x, y, z, offsetX + dx, offsetY + dy, offsetZ + dz, rotation);
                    if (!canPlace.test(pos)) continue;
                    world.setBlock(pos, state);
                    if (afterPlacement != null) afterPlacement.accept(pos);
                }
            }
        }
    }

    protected void rotatedCubeVolumeExtendedDown(StructurePlacement world, int x, int y, int z, int offsetX, int offsetY,
            int offsetZ, BlockState state, int sizeWidth, int sizeHeight, int sizeDepth, int rotation) {
        for (int dx = 0; dx < sizeWidth; dx++) {
            for (int dz = 0; dz < sizeDepth; dz++) {
                var base = rotatePos(x, y, z, offsetX + dx, offsetY, offsetZ + dz, rotation);
                for (var below = base.below(); below.getY() >= 0 && isReplaceable(world.getBlockState(below)); below = below.below()) {
                    world.setBlock(below, state);
                }
                for (int dy = 0; dy < sizeHeight; dy++) world.setBlock(base.above(dy), state);
            }
        }
    }

    protected boolean rotatedCubeCantReplace(StructurePlacement world, int x, int y, int z, int offsetX, int offsetY,
            int offsetZ, int sizeWidth, int sizeHeight, int sizeDepth, int direction) {
        for (int dy = 0; dy < sizeHeight; dy++) {
            for (int dx = 0; dx < sizeWidth; dx++) {
                for (int dz = 0; dz < sizeDepth; dz++) {
                    var pos = rotatePos(x, y, z, offsetX + dx, offsetY + dy, offsetZ + dz, direction);
                    if (!isReplaceable(world.getBlockState(pos))) return true;
                }
            }
        }
        return false;
    }

    protected boolean rotatedCubeMatches(StructurePlacement world, int x, int y, int z, int offsetX, int offsetY,
            int offsetZ, int sizeWidth, int sizeHeight, int sizeDepth, int rotation, SurfaceType type) {
        for (int dy = 0; dy < sizeHeight; dy++) {
            for (int dx = 0; dx < sizeWidth; dx++) {
                for (int dz = 0; dz < sizeDepth; dz++) {
                    // The legacy surface test uses the tested footprint's depth for these rotations.
                    var pos = rotatePos(x, y, z, offsetX + dx, offsetY + dy, offsetZ + dz, rotation);
                    if (rotation == 1 || rotation == 2) {
                        pos = pos.offset(rotation == 2 ? sizeWidth - width : 0, 0, sizeDepth - depth);
                    }
                    if (!type.matches(world.getBlockState(pos))) return false;
                }
            }
        }
        return true;
    }

    protected boolean isReplaceable(StructurePlacement world, int x, int y, int z, int offsetX, int offsetY,
            int offsetZ, int rotation) {
        return isReplaceable(world.getBlockState(rotatePos(x, y, z, offsetX, offsetY, offsetZ, rotation)));
    }

    protected boolean isReplaceable(BlockState state) {
        return state.canBeReplaced() || state.isAir();
    }

    protected BlockState getStateFromRotation(int start, int rotation, BlockState state, EnumRotationSequence sequence) {
        int index = (start + rotation) & 3;
        return switch (sequence) {
            case STAIR, UPSIDE_DOWN_STAIR -> state
                    .setValue(StairBlock.FACING, Direction.from2DDataValue((3 - index) & 3))
                    .setValue(StairBlock.HALF, sequence == EnumRotationSequence.STAIR ? Half.BOTTOM : Half.TOP);
            case LOG_SIDEWAYS -> state.hasProperty(BetweenlandsLogBlock.AXIS)
                    ? state.setValue(BetweenlandsLogBlock.AXIS, (index & 1) == 0 ? LogAxis.X : LogAxis.Z)
                    : state.setValue(BlockStateProperties.AXIS, (index & 1) == 0 ? Direction.Axis.X : Direction.Axis.Z);
            case PILLAR_SIDEWAYS -> state.setValue(BlockStateProperties.AXIS,
                    (index & 1) == 0 ? Direction.Axis.Z : Direction.Axis.X);
        };
    }

    protected static BlockState topSlab(BlockState state) {
        return state.setValue(SlabBlock.TYPE, SlabType.TOP);
    }

    protected void rotatedLootPot(StructurePlacement world, RandomSource random, int x, int y, int z,
            int offsetX, int offsetY, int offsetZ, int rotation, int chance, ResourceKey<LootTable> table) {
        rotatedLoot(world, random, x, y, z, offsetX, offsetY, offsetZ, rotation, chance, table, "loot_pot");
    }

    protected void rotatedLootUrn(StructurePlacement world, RandomSource random, int x, int y, int z,
            int offsetX, int offsetY, int offsetZ, int rotation, int chance, ResourceKey<LootTable> table) {
        rotatedLoot(world, random, x, y, z, offsetX, offsetY, offsetZ, rotation, chance, table, "loot_urn");
    }

    private void rotatedLoot(StructurePlacement world, RandomSource random, int x, int y, int z,
            int offsetX, int offsetY, int offsetZ, int rotation, int chance, ResourceKey<LootTable> table, String vessel) {
        if (random.nextInt(chance) == 0) return;
        var facing = Direction.from3DDataValue(random.nextInt(4) + 2);
        var pot = vessel(vessel, facing, random.nextInt(3));
        var pos = rotatePos(x, y, z, offsetX, offsetY, offsetZ, rotation);
        if (table != null) world.setLoot(pos, pot, table, random.nextLong());
        else world.setBlock(pos, pot);
    }

    protected static BlockState vessel(String name, Direction direction, int variant) {
        return state(name).setValue(BlockStateProperties.HORIZONTAL_FACING, direction).setValue(BlockLootVessel.VARIANT, variant);
    }
}

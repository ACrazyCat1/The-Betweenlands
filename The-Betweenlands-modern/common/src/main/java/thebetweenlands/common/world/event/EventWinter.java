package thebetweenlands.common.world.event;

import java.util.Calendar;
import java.util.GregorianCalendar;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SnowLayerBlock;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.Heightmap;
import thebetweenlands.common.block.BlockBauble;
import thebetweenlands.common.block.container.BlockPresent;
import thebetweenlands.common.registries.BlockRegistry;

import static thebetweenlands.common.registries.WorldgenRegistry.block;

public final class EventWinter extends SeasonalEnvironmentEvent {
    public static final ResourceLocation ID = BlockRegistry.id("winter");
    private static final long START = new GregorianCalendar(Calendar.getInstance().get(Calendar.YEAR),
            Calendar.DECEMBER, 24).getTimeInMillis();
    private boolean decorate;

    EventWinter() {
        super(START, 7);
    }

    void tick(RandomSource random, boolean enabled) {
        updateSeason(System.currentTimeMillis(), enabled);
        decorate = isActive() && random.nextInt(10) == 0;
    }

    void tickChunk(ServerLevel level, LevelChunk chunk) {
        if (!decorate) return;
        var random = level.random;
        var column = chunk.getPos().getBlockAt(random.nextInt(16), 0, random.nextInt(16));
        var above = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING, column);
        var pos = above.below();
        var state = level.getBlockState(pos);
        if (level.isEmptyBlock(above) && state.is(block("swamp_water"))) {
            if (random.nextInt(3) == 0 && canFreeze(level, pos)) {
                level.setBlockAndUpdate(pos, block("black_ice").defaultBlockState());
            }
        } else if (random.nextInt(3000) == 0 && state.is(BlockTags.LEAVES)) {
            hangBauble(level, pos);
        }

        if (random.nextInt(3000) == 0 && level.getNearestPlayer(pos.getX(), pos.getY(), pos.getZ(), 64, false) == null
                && level.getBlockState(pos).isFaceSturdy(level, pos, Direction.UP)) {
            var cover = level.getBlockState(above);
            if (cover.is(Blocks.AIR) || (cover.is(block("snow")) && cover.getValue(SnowLayerBlock.LAYERS) <= 5)) {
                BlockPresent.place(level, above);
            }
        }
    }

    private static boolean canFreeze(ServerLevel level, BlockPos pos) {
        boolean supported = false;
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            var neighbor = pos.relative(direction);
            if (!level.hasChunkAt(neighbor)) return false;
            var state = level.getBlockState(neighbor);
            supported |= state.is(block("black_ice")) || state.isFaceSturdy(level, neighbor, direction.getOpposite());
        }
        return supported;
    }

    private static void hangBauble(ServerLevel level, BlockPos leaves) {
        for (int i = 1; i <= 6; i++) {
            var pos = leaves.below(i);
            var state = level.getBlockState(pos);
            if (state.is(BlockTags.LEAVES)) continue;
            var bauble = block("bauble").defaultBlockState();
            if (state.isAir() && level.getBrightness(LightLayer.BLOCK, pos) == 0 && bauble.canSurvive(level, pos)) {
                level.setBlockAndUpdate(pos, bauble.setValue(BlockBauble.DIAGONAL, level.random.nextBoolean())
                        .setValue(BlockBauble.COLOR, level.random.nextInt(8)));
            }
            break;
        }
    }
}

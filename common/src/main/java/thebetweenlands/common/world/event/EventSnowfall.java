package thebetweenlands.common.world.event;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SnowLayerBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.Heightmap;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.WorldgenRegistry;

public final class EventSnowfall extends TimedEnvironmentEvent {
    public static final ResourceLocation ID = BlockRegistry.id("snowfall");
    private final EventWinter winter;
    private float target;
    private float strength;
    private int accumulationOdds;

    EventSnowfall(EventWinter winter) {
        this.winter = winter;
    }

    @Override
    protected int getOffTime(RandomSource random) {
        return 18000 + random.nextInt(18000);
    }

    @Override
    protected int getOnTime(RandomSource random) {
        return 4800 + random.nextInt(6000);
    }

    public float targetStrength() {
        return target;
    }

    public static float approachStrength(float current, float target) {
        return Mth.approach(current, target, 0.01F);
    }

    @Override
    protected void onActivate(RandomSource random) {
        target = 0.5F + random.nextFloat() * 7.5F;
    }

    @Override
    protected boolean canActivate() {
        return winter.isActive();
    }

    @Override
    public void tick(RandomSource random) {
        if (isActive() || winter.isActive()) super.tick(random);
        if (isActive() && !winter.isActive()) resetInactive(random);
        if (!isActive()) target = 0;

        // One roll for the entire dimension, using strength before this tick's ramp.
        accumulationOdds = isActive() && random.nextInt(5) == 0
                ? Math.max(20 - (int) (strength / 8.0F * 18.0F), 2) : 0;
        strength = approachStrength(strength, target);
    }

    void tickChunk(ServerLevel level, LevelChunk chunk) {
        if (accumulationOdds == 0) return;
        var random = level.random;
        var column = chunk.getPos().getBlockAt(random.nextInt(16), 0, random.nextInt(16));
        if (random.nextInt(accumulationOdds) != 0) return;

        var snow = WorldgenRegistry.block("snow").defaultBlockState();
        var pos = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING, column);
        var state = level.getBlockState(pos);
        if (state.is(Blocks.AIR) && snow.canSurvive(level, pos)) {
            level.setBlockAndUpdate(pos, snow);
        } else if (state.is(snow.getBlock()) && canDeepen(level, pos, state)) {
            level.setBlockAndUpdate(pos, state.cycle(SnowLayerBlock.LAYERS));
        }
    }

    static boolean canDeepen(LevelReader level, BlockPos pos, BlockState snow) {
        int layers = snow.getValue(SnowLayerBlock.LAYERS);
        if (layers >= 5) return false;
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            var adjacent = pos.relative(direction);
            if (!level.hasChunkAt(adjacent)) return false;
            if (snow.canSurvive(level, adjacent)) {
                var neighbor = level.getBlockState(adjacent);
                if (!neighbor.is(snow.getBlock()) || neighbor.getValue(SnowLayerBlock.LAYERS) < layers) return false;
            }
        }
        return true;
    }

    @Override
    void load(CompoundTag tag) {
        super.load(tag);
        target = isActive() ? tag.getFloat("targetSnowingStrength") : 0;
    }

    @Override
    CompoundTag save() {
        var tag = super.save();
        tag.putFloat("targetSnowingStrength", target);
        return tag;
    }
}

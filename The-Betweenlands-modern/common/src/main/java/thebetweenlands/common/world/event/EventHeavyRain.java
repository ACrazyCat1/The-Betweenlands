package thebetweenlands.common.world.event;

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.concurrent.TimeUnit;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.Heightmap;
import thebetweenlands.common.block.ConnectedSurfaceBlock;
import thebetweenlands.common.registries.BlockRegistry;

public final class EventHeavyRain extends TimedEnvironmentEvent {
    public static final ResourceLocation ID = BlockRegistry.id("heavy_rain");
    private static final ResourceLocation PUDDLE = BlockRegistry.id("puddle");
    // SeasonalEnvironmentEvent uses whole days truncated toward zero, including before the start.
    private static final long WINTER_START = new GregorianCalendar(Calendar.getInstance().get(Calendar.YEAR),
            Calendar.DECEMBER, 24).getTimeInMillis();
    private boolean seedPuddles;
    private int strength;

    @Override
    protected int getOffTime(RandomSource random) {
        return random.nextInt(50000) + 60000;
    }

    @Override
    protected int getOnTime(RandomSource random) {
        return random.nextInt(5000) + 8000;
    }

    @Override
    public void tick(RandomSource random) {
        super.tick(random);
        long winterDay = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - WINTER_START);
        if (winterDay >= 0 && winterDay <= 7) {
            resetInactive(random);
        }
        strength = isActive() ? Math.min(40, strength + 1) : Math.max(0, strength - 1);
        seedPuddles = isActive() && random.nextInt(20) == 0;
    }

    @Override
    void load(CompoundTag tag) {
        super.load(tag);
        strength = Math.clamp(tag.getInt("strength"), 0, 40);
    }

    @Override
    CompoundTag save() {
        CompoundTag tag = super.save();
        tag.putInt("strength", strength);
        return tag;
    }

    public int strength() {
        return strength;
    }

    public void tickChunk(ServerLevel level, LevelChunk chunk) {
        if (!seedPuddles || level.random.nextInt(4) != 0) {
            return;
        }
        var column = chunk.getPos().getBlockAt(level.random.nextInt(16), 0, level.random.nextInt(16));
        var pos = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING, column);
        if (BuiltInRegistries.BLOCK.get(PUDDLE) instanceof ConnectedSurfaceBlock puddle
                && !level.getBlockState(pos.below()).is(puddle)) {
            puddle.placePuddle(level, pos);
        }
    }
}

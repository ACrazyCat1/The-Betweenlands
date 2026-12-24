package thebetweenlands.common.world.event;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import thebetweenlands.common.registries.BlockRegistry;

public final class EventBloodSky extends TimedEnvironmentEvent {
    public static final ResourceLocation ID = BlockRegistry.id("blood_sky");

    @Override
    protected int getOffTime(RandomSource random) {
        return 500000 + random.nextInt(400000);
    }

    @Override
    protected int getOnTime(RandomSource random) {
        return 20000 + random.nextInt(8000);
    }
}

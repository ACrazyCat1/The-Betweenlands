package thebetweenlands.common.world.event;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import thebetweenlands.common.registries.BlockRegistry;

public final class EventDenseFog extends TimedEnvironmentEvent {
    public static final ResourceLocation ID = BlockRegistry.id("dense_fog");

    @Override
    protected int getOffTime(RandomSource random) {
        return random.nextInt(10000) + 30000;
    }

    @Override
    protected int getOnTime(RandomSource random) {
        return random.nextInt(5000) + 5000;
    }
}

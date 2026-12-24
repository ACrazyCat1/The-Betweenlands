package thebetweenlands.common.world.event;

import java.util.Calendar;
import java.util.GregorianCalendar;
import net.minecraft.resources.ResourceLocation;
import thebetweenlands.common.registries.BlockRegistry;

public final class EventSpoopy extends SeasonalEnvironmentEvent {
    public static final ResourceLocation ID = BlockRegistry.id("spook");
    private static final long START = new GregorianCalendar(Calendar.getInstance().get(Calendar.YEAR),
            Calendar.OCTOBER, 23).getTimeInMillis();

    EventSpoopy() {
        super(START, 8);
    }
}

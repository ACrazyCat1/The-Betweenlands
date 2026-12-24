package thebetweenlands.neoforge;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import thebetweenlands.client.network.RecruitmentKeys;
import thebetweenlands.common.registries.BlockRegistry;

@EventBusSubscriber(modid = BlockRegistry.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class BetweenlandsKeyMappings {
    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(RecruitmentKeys.USE_RING);
        event.register(RecruitmentKeys.SECONDARY);
        event.register(RecruitmentKeys.MENU);
    }
}

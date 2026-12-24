package thebetweenlands.forge;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import thebetweenlands.client.network.RecruitmentKeys;
import thebetweenlands.common.registries.BlockRegistry;

@Mod.EventBusSubscriber(modid = BlockRegistry.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class BetweenlandsKeyMappings {
    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(RecruitmentKeys.USE_RING);
        event.register(RecruitmentKeys.SECONDARY);
        event.register(RecruitmentKeys.MENU);
    }
}

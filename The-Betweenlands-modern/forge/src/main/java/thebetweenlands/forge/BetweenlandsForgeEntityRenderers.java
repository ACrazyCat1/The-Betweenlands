package thebetweenlands.forge;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import thebetweenlands.client.render.entity.BetweenlandsEntityRenderers;
import thebetweenlands.common.registries.BlockRegistry;

@Mod.EventBusSubscriber(modid = BlockRegistry.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class BetweenlandsForgeEntityRenderers {
    private BetweenlandsForgeEntityRenderers() {
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        BetweenlandsEntityRenderers.register(event::registerEntityRenderer);
    }
}

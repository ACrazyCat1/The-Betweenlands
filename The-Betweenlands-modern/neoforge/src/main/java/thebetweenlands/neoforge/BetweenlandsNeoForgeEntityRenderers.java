package thebetweenlands.neoforge;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import thebetweenlands.client.render.entity.BetweenlandsEntityRenderers;
import thebetweenlands.client.render.tile.RenderGeckoCage;
import thebetweenlands.client.render.tile.RenderWisp;
import thebetweenlands.common.tile.TileEntityGeckoCage;
import thebetweenlands.common.tile.TileEntityWisp;
import thebetweenlands.common.registries.BlockRegistry;

@EventBusSubscriber(modid = BlockRegistry.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class BetweenlandsNeoForgeEntityRenderers {
    private BetweenlandsNeoForgeEntityRenderers() {
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        BetweenlandsEntityRenderers.register(event::registerEntityRenderer);
        event.registerBlockEntityRenderer(TileEntityGeckoCage.type(), RenderGeckoCage::new);
        event.registerBlockEntityRenderer(TileEntityWisp.type(), RenderWisp::new);
    }
}

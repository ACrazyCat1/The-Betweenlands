package thebetweenlands.forge;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import thebetweenlands.client.render.entity.BetweenlandsEntityRenderers;
import thebetweenlands.client.render.tile.RenderGeckoCage;
import thebetweenlands.client.render.tile.RenderWisp;
import thebetweenlands.common.tile.TileEntityGeckoCage;
import thebetweenlands.common.tile.TileEntityWisp;
import thebetweenlands.common.registries.BlockRegistry;

@Mod.EventBusSubscriber(modid = BlockRegistry.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class BetweenlandsForgeEntityRenderers {
    private BetweenlandsForgeEntityRenderers() {
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        BetweenlandsEntityRenderers.register(event::registerEntityRenderer);
        event.registerBlockEntityRenderer(TileEntityGeckoCage.type(), RenderGeckoCage::new);
        event.registerBlockEntityRenderer(TileEntityWisp.type(), RenderWisp::new);
    }
}

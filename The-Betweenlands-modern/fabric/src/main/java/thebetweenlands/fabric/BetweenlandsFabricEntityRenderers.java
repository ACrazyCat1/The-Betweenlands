package thebetweenlands.fabric;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import thebetweenlands.client.render.entity.BetweenlandsEntityRenderers;
import thebetweenlands.client.render.tile.RenderGeckoCage;
import thebetweenlands.client.render.tile.RenderWisp;
import thebetweenlands.common.tile.TileEntityGeckoCage;
import thebetweenlands.common.tile.TileEntityWisp;

public final class BetweenlandsFabricEntityRenderers implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BetweenlandsEntityRenderers.register(EntityRendererRegistry::register);
        BlockEntityRenderers.register(TileEntityGeckoCage.type(), RenderGeckoCage::new);
        BlockEntityRenderers.register(TileEntityWisp.type(), RenderWisp::new);
    }
}

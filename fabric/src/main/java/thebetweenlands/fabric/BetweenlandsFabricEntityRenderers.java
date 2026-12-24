package thebetweenlands.fabric;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import thebetweenlands.client.render.entity.BetweenlandsEntityRenderers;
import thebetweenlands.client.render.entity.EntityModelScreen;
import thebetweenlands.client.render.tile.RenderGeckoCage;
import thebetweenlands.client.render.tile.RenderWisp;
import thebetweenlands.common.tile.TileEntityGeckoCage;
import thebetweenlands.common.tile.TileEntityWisp;

public final class BetweenlandsFabricEntityRenderers implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, access) ->
                dispatcher.register(ClientCommandManager.literal("blmodels").executes(context -> EntityModelScreen.open())));
        BetweenlandsEntityRenderers.register(EntityRendererRegistry::register);
        BlockEntityRenderers.register(TileEntityGeckoCage.type(), RenderGeckoCage::new);
        BlockEntityRenderers.register(TileEntityWisp.type(), RenderWisp::new);
    }
}

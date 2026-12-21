package thebetweenlands.fabric;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import thebetweenlands.client.render.entity.RenderGecko;
import thebetweenlands.common.registries.EntityRegistry;

public final class BetweenlandsFabricEntityRenderers implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(EntityRegistry.gecko(), RenderGecko::new);
    }
}

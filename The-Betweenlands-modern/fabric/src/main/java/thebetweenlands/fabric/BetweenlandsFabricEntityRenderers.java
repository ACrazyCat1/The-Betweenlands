package thebetweenlands.fabric;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import thebetweenlands.client.render.entity.BetweenlandsEntityRenderers;

public final class BetweenlandsFabricEntityRenderers implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BetweenlandsEntityRenderers.register(EntityRendererRegistry::register);
    }
}

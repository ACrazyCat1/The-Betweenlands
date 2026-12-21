package thebetweenlands.client.render.entity;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import thebetweenlands.common.registries.EntityRegistry;

public final class BetweenlandsEntityRenderers {
    private BetweenlandsEntityRenderers() {
    }

    public static void register(Registrar registrar) {
        registrar.register(EntityRegistry.gecko(), RenderGecko::new);
        registrar.register(EntityRegistry.swampHag(), RenderSwampHag::new);
    }

    @FunctionalInterface
    public interface Registrar {
        <T extends Entity> void register(EntityType<? extends T> type, EntityRendererProvider<T> renderer);
    }
}

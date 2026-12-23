package thebetweenlands.common.entity;

import java.util.function.BiConsumer;
import net.minecraft.world.entity.Entity;

/** Installed by client setup so particles keep ticking even outside the camera frustum. */
public final class EntityVisuals {
    private static BiConsumer<String, Entity> emitter = (id, entity) -> {};

    private EntityVisuals() {}

    public static void install(BiConsumer<String, Entity> clientEmitter) {
        emitter = clientEmitter;
    }

    public static void tick(String id, Entity entity) {
        if (entity.level().isClientSide) {
            emitter.accept(id, entity);
        }
    }
}

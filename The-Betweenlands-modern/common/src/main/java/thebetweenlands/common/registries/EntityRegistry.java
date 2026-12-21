package thebetweenlands.common.registries;

import net.minecraft.world.entity.EntityType;

public final class EntityRegistry {
    private EntityRegistry() {
    }

    public static void register(WorldgenRegistry.Registrar<EntityType<?>> registrar) {
        // Import net.minecraft.world.entity.MobCategory and your EntityExample class.
        // EntityExample needs a constructor accepting EntityType<? extends EntityExample> and Level.
        // registrar.register("example", () -> EntityType.Builder.of(EntityExample::new, MobCategory.CREATURE)
        //         .sized(0.6F, 1.8F)
        //         .clientTrackingRange(4)
        //         .updateInterval(3)
        //         .build(BlockRegistry.id("example").toString()));
    }
}

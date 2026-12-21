package thebetweenlands.common.registries;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import thebetweenlands.common.entity.mobs.EntityGecko;

public final class EntityRegistry {
    private EntityRegistry() {
    }

    public static void register(WorldgenRegistry.Registrar<EntityType<?>> registrar) {
        registrar.register("gecko", EntityRegistry::gecko);

        // Import net.minecraft.world.entity.MobCategory and your EntityExample class.
        // EntityExample needs a constructor accepting EntityType<? extends EntityExample> and Level.
        // registrar.register("example", () -> EntityType.Builder.of(EntityExample::new, MobCategory.CREATURE)
        //         .sized(0.6F, 1.8F)
        //         .clientTrackingRange(4)
        //         .updateInterval(3)
        //         .build(BlockRegistry.id("example").toString()));
    }

    public static EntityType<EntityGecko> gecko() {
        return GeckoType.INSTANCE;
    }

    private static final class GeckoType {
        private static final EntityType<EntityGecko> INSTANCE = EntityType.Builder.of(EntityGecko::new, MobCategory.CREATURE)
                .sized(0.75F, 0.35F)
                .clientTrackingRange(4)
                .updateInterval(1)
                .build(BlockRegistry.id("gecko").toString());
    }
}

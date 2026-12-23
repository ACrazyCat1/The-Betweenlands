package thebetweenlands.common.registries;

import net.minecraft.core.registries.BuiltInRegistries;
import thebetweenlands.common.loot.LootConditions;
import thebetweenlands.common.loot.LootFunctions;

public final class LootTableRegistry {
    private LootTableRegistry() {
    }

    public static void register(WorldgenRegistry.RegistryRegistrar registrar) {
        registrar.register(BuiltInRegistries.LOOT_CONDITION_TYPE, LootConditions::register);
        registrar.register(BuiltInRegistries.LOOT_FUNCTION_TYPE, LootFunctions::register);
    }
}

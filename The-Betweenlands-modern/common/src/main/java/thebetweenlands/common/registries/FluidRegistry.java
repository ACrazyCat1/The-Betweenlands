package thebetweenlands.common.registries;

import java.util.function.Consumer;
import thebetweenlands.common.fluid.BetweenlandsLiquid;

final class FluidRegistry {
    private FluidRegistry() {
    }

    static void preInit(Consumer<BetweenlandsLiquid> registrar) {
        for (BetweenlandsLiquid liquid : BetweenlandsLiquid.values()) {
            registrar.accept(liquid);
        }
    }
}

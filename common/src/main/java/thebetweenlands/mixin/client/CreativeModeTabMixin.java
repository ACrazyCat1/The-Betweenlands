package thebetweenlands.mixin.client;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTab;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thebetweenlands.common.registries.BlockRegistry;

@Mixin(CreativeModeTab.class)
abstract class CreativeModeTabMixin {
    @Inject(method = "shouldDisplay", at = @At("RETURN"), cancellable = true)
    private void showEmptySpecialsTab(CallbackInfoReturnable<Boolean> callback) {
        // The Specials tab has no entries until its legacy items are ported.
        if (!callback.getReturnValueZ()
                && BuiltInRegistries.CREATIVE_MODE_TAB.getOptional(BlockRegistry.id("special"))
                        .filter(tab -> tab == (Object) this).isPresent()) {
            callback.setReturnValue(true);
        }
    }
}

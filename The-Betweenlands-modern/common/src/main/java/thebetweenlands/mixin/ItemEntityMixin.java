package thebetweenlands.mixin;

import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.common.entity.EntityFishBait;
import thebetweenlands.common.registries.ItemRegistry;

@Mixin(ItemEntity.class)
abstract class ItemEntityMixin {
    @Inject(method = "tick", at = @At("TAIL"))
    private void betweenlands$fishBait(CallbackInfo callback) {
        var item = (ItemEntity) (Object) this;
        if (item.isAlive() && item.getItem().is(ItemRegistry.FISH_BAIT.get())) EntityFishBait.tickBait(item);
    }
}

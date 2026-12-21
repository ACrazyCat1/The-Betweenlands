package thebetweenlands.mixin.client;

import net.minecraft.client.renderer.block.model.BlockElementRotation;
import net.minecraft.client.renderer.block.model.FaceBakery;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.client.ModelElementRotation;

@Mixin(FaceBakery.class)
abstract class FaceBakeryMixin {
    @Inject(method = "applyElementRotation", at = @At("HEAD"), cancellable = true)
    private void applyModelElementRotation(Vector3f vertex, BlockElementRotation rotation, CallbackInfo callback) {
        if (rotation == null) {
            return;
        }
        Quaternionf customRotation = ((ModelElementRotation) (Object) rotation).thebetweenlands$getRotation();
        if (customRotation != null) {
            Vector3f pivot = rotation.origin();
            vertex.sub(pivot).rotate(customRotation).add(pivot);
            callback.cancel();
        }
    }
}

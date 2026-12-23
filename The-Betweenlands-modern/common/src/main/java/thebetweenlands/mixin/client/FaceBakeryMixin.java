package thebetweenlands.mixin.client;

import net.minecraft.client.renderer.block.model.BlockElementRotation;
import net.minecraft.client.renderer.block.model.FaceBakery;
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
        var transform = ((ModelElementRotation) (Object) rotation).thebetweenlands$getTransform();
        if (transform != null) {
            if (transform.slope() != null) {
                vertex.y *= transform.slope().height(vertex.x, vertex.z);
                callback.cancel();
                return;
            }
            Vector3f pivot = rotation.origin();
            // Local coordinates let tall models place parts beyond the element bounds of the JSON format.
            if (!transform.localCoordinates()) {
                vertex.sub(pivot);
            }
            vertex.rotate(transform.rotation()).add(pivot);
            callback.cancel();
        }
    }
}

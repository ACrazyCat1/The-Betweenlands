package thebetweenlands.mixin.client;

import com.google.gson.JsonObject;
import net.minecraft.client.renderer.block.model.BlockElementRotation;
import net.minecraft.util.GsonHelper;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thebetweenlands.client.ModelElementRotation;

@Mixin(targets = "net.minecraft.client.renderer.block.model.BlockElement$Deserializer")
abstract class BlockElementDeserializerMixin {
    @Shadow
    private Vector3f getVector3f(JsonObject json, String key) {
        throw new AssertionError();
    }

    @Inject(method = "getRotation", at = @At("RETURN"))
    private void readRotation(JsonObject element, CallbackInfoReturnable<BlockElementRotation> callback) {
        BlockElementRotation rotation = callback.getReturnValue();
        if (rotation == null) {
            return;
        }
        JsonObject json = GsonHelper.getAsJsonObject(element, "rotation");
        String key = "thebetweenlands:euler_degrees";
        if (json.has("thebetweenlands:slope")) {
            var slope = ModelElementRotation.Slope.valueOf(
                    GsonHelper.getAsString(json, "thebetweenlands:slope").toUpperCase(java.util.Locale.ROOT));
            ((ModelElementRotation) (Object) rotation).thebetweenlands$setTransform(
                    new ModelElementRotation.Transform(new Quaternionf(), false, slope));
        } else if (json.has(key)) {
            // Preserve the compound rotations of the legacy model parts.
            Vector3f angles = getVector3f(json, key).mul((float) (Math.PI / 180));
            var transform = new ModelElementRotation.Transform(
                    new Quaternionf().rotationZYX(angles.z, angles.y, angles.x),
                    GsonHelper.getAsBoolean(json, "thebetweenlands:local_coordinates", false), null);
            ((ModelElementRotation) (Object) rotation).thebetweenlands$setTransform(transform);
        }
    }
}

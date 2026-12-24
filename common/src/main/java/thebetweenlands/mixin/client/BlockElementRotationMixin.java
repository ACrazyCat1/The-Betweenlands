package thebetweenlands.mixin.client;

import net.minecraft.client.renderer.block.model.BlockElementRotation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import thebetweenlands.client.ModelElementRotation;

@Mixin(BlockElementRotation.class)
abstract class BlockElementRotationMixin implements ModelElementRotation {
    @Unique
    private Transform thebetweenlands$transform;

    @Override
    public Transform thebetweenlands$getTransform() {
        return thebetweenlands$transform;
    }

    @Override
    public void thebetweenlands$setTransform(Transform transform) {
        thebetweenlands$transform = transform;
    }
}

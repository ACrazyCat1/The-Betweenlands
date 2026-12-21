package thebetweenlands.mixin.client;

import net.minecraft.client.renderer.block.model.BlockElementRotation;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import thebetweenlands.client.ModelElementRotation;

@Mixin(BlockElementRotation.class)
abstract class BlockElementRotationMixin implements ModelElementRotation {
    @Unique
    private Quaternionf thebetweenlands$rotation;

    @Override
    public Quaternionf thebetweenlands$getRotation() {
        return thebetweenlands$rotation;
    }

    @Override
    public void thebetweenlands$setRotation(Quaternionf rotation) {
        thebetweenlands$rotation = rotation;
    }
}

package thebetweenlands.mixin.client;

import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thebetweenlands.client.ConnectedBushGeometry;
import thebetweenlands.client.ConnectedBushModel;

@Mixin(SimpleBakedModel.class)
abstract class SimpleBakedModelMixin implements ConnectedBushModel {
    @Unique
    private ConnectedBushGeometry thebetweenlands$bushGeometry;

    @Override
    public void thebetweenlands$setBushGeometry(ConnectedBushGeometry geometry) {
        thebetweenlands$bushGeometry = geometry;
    }

    @Inject(method = "getQuads(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/Direction;Lnet/minecraft/util/RandomSource;)Ljava/util/List;",
            at = @At("HEAD"), cancellable = true)
    private void renderConnectedBush(BlockState state, Direction side, RandomSource random,
                                     CallbackInfoReturnable<List<BakedQuad>> callback) {
        if (thebetweenlands$bushGeometry != null && side == null) {
            callback.setReturnValue(thebetweenlands$bushGeometry.quads(state, random));
        }
    }
}

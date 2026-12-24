package thebetweenlands.mixin.client;

import java.util.function.Function;
import net.minecraft.client.renderer.block.model.BlockModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.Material;
import net.minecraft.client.resources.model.ModelBaker;
import net.minecraft.client.resources.model.ModelState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thebetweenlands.client.ConnectedBushGeometry;
import thebetweenlands.client.ConnectedBushModel;
import thebetweenlands.common.registries.BlockRegistry;

@Mixin(BlockModel.class)
abstract class BlockModelMixin {
    @Shadow public abstract boolean hasTexture(String name);
    @Shadow public abstract Material getMaterial(String name);

    @Inject(method = "bake(Lnet/minecraft/client/resources/model/ModelBaker;Ljava/util/function/Function;Lnet/minecraft/client/resources/model/ModelState;)Lnet/minecraft/client/resources/model/BakedModel;",
            at = @At("RETURN"))
    private void attachConnectedBushGeometry(ModelBaker baker, Function<Material, TextureAtlasSprite> sprites,
                                             ModelState state, CallbackInfoReturnable<BakedModel> callback) {
        if (hasTexture("betweenlands_bush_twigs") && callback.getReturnValue() instanceof ConnectedBushModel model) {
            Material foliage = getMaterial("particle");
            model.thebetweenlands$setBushGeometry(new ConnectedBushGeometry(sprites.apply(foliage),
                    sprites.apply(getMaterial("betweenlands_bush_twigs")),
                    foliage.texture().equals(BlockRegistry.id("block/leaves_weedwood_bush"))));
        }
    }
}

package thebetweenlands.mixin.client;

import java.util.List;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LivingEntityRenderer.class)
public interface RenderLayerAccessor {
    @Accessor("layers")
    List<RenderLayer<?, ?>> betweenlands$getLayers();
}

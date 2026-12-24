package thebetweenlands.fabric;

import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.renderer.v1.RendererAccess;
import net.fabricmc.fabric.api.renderer.v1.material.BlendMode;
import net.fabricmc.fabric.api.renderer.v1.model.ForwardingBakedModel;
import net.fabricmc.fabric.api.renderer.v1.render.RenderContext;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.registries.BlockRegistry;

final class EdgePlantRenderLayer extends ForwardingBakedModel {
    private EdgePlantRenderLayer(BakedModel model) {
        super(model);
    }

    static void register() {
        ModelLoadingPlugin.register(context -> context.modifyModelAfterBake().register((model, bake) -> {
            var id = bake.resourceId();
            if (model != null && id != null && id.getNamespace().equals(BlockRegistry.MOD_ID)
                    && id.getPath().startsWith("block/edge_") && id.getPath().contains("_wall_part")) {
                return new EdgePlantRenderLayer(model);
            }
            return model;
        }));
    }

    @Override
    public boolean isVanillaAdapter() {
        return false;
    }

    @Override
    public void emitBlockQuads(BlockAndTintGetter level, BlockState state, BlockPos pos,
                               Supplier<RandomSource> random, RenderContext context) {
        var material = RendererAccess.INSTANCE.getRenderer().materialFinder().blendMode(BlendMode.TRANSLUCENT).find();
        context.pushTransform(quad -> {
            quad.material(material);
            return true;
        });
        try {
            super.emitBlockQuads(level, state, pos, random, context);
        } finally {
            context.popTransform();
        }
    }
}

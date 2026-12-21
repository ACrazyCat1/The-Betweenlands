package thebetweenlands.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;
import thebetweenlands.client.render.model.entity.ModelSwampHag;
import thebetweenlands.common.entity.mobs.EntitySwampHag;
import thebetweenlands.common.registries.BlockRegistry;

public final class RenderSwampHag extends MobRenderer<EntitySwampHag, ModelSwampHag> {
    private static final ResourceLocation TEXTURE = BlockRegistry.id("textures/entity/swamp_hag.png");
    // The legacy eye texture has white RGB values in its transparent pixels.
    private static final RenderType EYES =
            RenderType.entityTranslucentEmissive(BlockRegistry.id("textures/entity/swamp_hag_eyes.png"));

    public RenderSwampHag(EntityRendererProvider.Context context) {
        super(context, new ModelSwampHag(ModelSwampHag.createLayer().bakeRoot()), 0.5F);
        addLayer(new EyesLayer<>(this) {
            @Override
            public RenderType renderType() {
                return EYES;
            }
        });
    }

    @Override
    public ResourceLocation getTextureLocation(EntitySwampHag hag) {
        return TEXTURE;
    }

    @Override
    protected void scale(EntitySwampHag hag, PoseStack poseStack, float partialTick) {
        poseStack.scale(0.74F, 0.74F, 0.74F);
    }
}

package thebetweenlands.client.render.entity;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import thebetweenlands.client.render.model.entity.ModelGecko;
import thebetweenlands.common.entity.mobs.EntityGecko;
import thebetweenlands.common.registries.BlockRegistry;

public final class RenderGecko extends MobRenderer<EntityGecko, ModelGecko> {
    private static final ResourceLocation TEXTURE = BlockRegistry.id("textures/entity/gecko.png");

    public RenderGecko(EntityRendererProvider.Context context) {
        super(context, new ModelGecko(ModelGecko.createLayer().bakeRoot()), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(EntityGecko gecko) {
        return TEXTURE;
    }
}

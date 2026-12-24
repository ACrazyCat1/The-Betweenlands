package thebetweenlands.client.render.tile;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import thebetweenlands.client.render.model.entity.ModelGecko;
import thebetweenlands.common.block.container.BlockGeckoCage;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.tile.TileEntityGeckoCage;

public final class RenderGeckoCage implements BlockEntityRenderer<TileEntityGeckoCage> {
    private static final RenderType CAGE = RenderType.entityCutoutNoCull(BlockRegistry.id("textures/tiles/gecko_cage.png"));
    private static final RenderType GECKO = RenderType.entityCutoutNoCull(BlockRegistry.id("textures/entity/gecko.png"));
    private final ModelPart cage = ModelGeckoCage.create();
    private final ModelGecko gecko = new ModelGecko(ModelGecko.createLayer().bakeRoot());

    public RenderGeckoCage(BlockEntityRendererProvider.Context context) {}

    @Override
    public void render(TileEntityGeckoCage tile, float partialTick, PoseStack pose, MultiBufferSource buffers,
            int light, int overlay) {
        pose.pushPose();
        pose.translate(0.5, 1.5, 0.5);
        pose.scale(1, -1, -1);
        pose.mulPose(Axis.YP.rotationDegrees(tile.getBlockState().getValue(BlockGeckoCage.FACING).toYRot()));
        cage.render(pose, buffers.getBuffer(CAGE), light, overlay);
        if (tile.usages() > 0) {
            pose.translate(0, 0.3, 0);
            pose.scale(0.6F, 0.6F, 0.6F);
            gecko.setupAnim(null, 0, 0, tile.getLevel().getGameTime() + partialTick, 0, 0);
            gecko.renderToBuffer(pose, buffers.getBuffer(GECKO), light, overlay);
        }
        pose.popPose();
    }
}

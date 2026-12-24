package thebetweenlands.client.render.tile;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import thebetweenlands.common.block.terrain.BlockWisp;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.tile.TileEntityWisp;

public final class RenderWisp implements BlockEntityRenderer<TileEntityWisp> {
    private static final int[] COLORS = {
            0x7F1659, 0xFFFFFF, 0x0707C8, 0xC8077B, 0x0E2E0B, 0xC8077B, 0x9A6908, 0x4F0303
    };
    private static final RenderType GLOW = RenderType.entityTranslucentEmissive(BlockRegistry.id("textures/particle/wisp.png"));
    private static final float BORDER = 1F / 32;
    private final RandomSource random = RandomSource.create();

    public RenderWisp(BlockEntityRendererProvider.Context context) {}

    @Override
    public void render(TileEntityWisp tile, float partialTick, PoseStack pose, MultiBufferSource buffers,
            int light, int overlay) {
        var camera = Minecraft.getInstance().gameRenderer.getMainCamera();
        var pos = tile.getBlockPos();
        var state = tile.getBlockState();
        float distance = (float) camera.getPosition().distanceTo(pos.getCenter());
        float fade = 1;
        if (!state.getValue(BlockWisp.VISIBLE)) {
            if (distance < 10 || distance > 50) return;
            fade -= Mth.sin(Mth.PI / 20 * Math.min(distance, 20));
        }

        // Reconstruct the live particles at the original default quality (three pairs per second).
        long time = tile.getLevel().getGameTime();
        long pair = time * 3 / 20;
        float age = (time * 3 % 20) / 3F + partialTick;
        int color = state.getValue(BlockWisp.COLOR) * 2;
        var vertices = buffers.getBuffer(GLOW);
        for (; age < 120; age += 20F / 3, pair--) {
            random.setSeed(pos.asLong() ^ pair * 3129871L);
            for (int i = 0; i < 2; i++) {
                float size = (3 - i - age * 0.025F) * 0.1F;
                if (size <= 0) continue;
                pose.pushPose();
                pose.translate(0.5 + jitter(), 0.5 + jitter() + age * age * 0.00008, 0.5 + jitter());
                pose.mulPose(camera.rotation());
                int argb = COLORS[color + i] | (int) (255 * fade * Math.min(age * 0.2F, 1)) << 24;
                vertex(vertices, pose.last(), -size, -size, BORDER, 1 - BORDER, argb);
                vertex(vertices, pose.last(), size, -size, 1 - BORDER, 1 - BORDER, argb);
                vertex(vertices, pose.last(), size, size, 1 - BORDER, BORDER, argb);
                vertex(vertices, pose.last(), -size, size, BORDER, BORDER, argb);
                pose.popPose();
            }
        }
    }

    private float jitter() {
        return (random.nextFloat() - random.nextFloat()) * 0.05F;
    }

    private static void vertex(VertexConsumer vertices, PoseStack.Pose pose, float x, float y, float u, float v, int color) {
        vertices.addVertex(pose, x, y, 0).setColor(color).setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY).setLight(LightTexture.FULL_BRIGHT).setNormal(pose, 0, 0, 1);
    }
}

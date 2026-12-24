package thebetweenlands.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import thebetweenlands.common.capability.decay.DecayStats;
import thebetweenlands.common.registries.BlockRegistry;

public final class DecayLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    public static final RenderType SKIN = RenderType.entityTranslucent(BlockRegistry.id("textures/entity/player_decay.png"));

    public DecayLayer(PlayerRenderer renderer) {
        super(renderer);
    }

    public static int tint(AbstractClientPlayer player) {
        int decay = DecayStats.of(player).level();
        if (decay <= 0 || player.isInvisible()) return 0;
        float glow = (float) (Math.cos(player.tickCount / 10.0) + 1) * 0.075F;
        int alpha = (int) (255 * (0.85F * decay / 20 - glow));
        return alpha <= 0 ? 0 : alpha << 24 | 0xFFFFFF;
    }

    @Override
    public void render(PoseStack pose, MultiBufferSource buffers, int light, AbstractClientPlayer player,
                       float swing, float amount, float partial, float age, float yaw, float pitch) {
        int color = tint(player);
        if (color == 0) return;

        // The original excludes the hat, jacket, sleeves and trouser overlays.
        var model = getParentModel();
        var buffer = buffers.getBuffer(SKIN);
        model.head.render(pose, buffer, light, OverlayTexture.NO_OVERLAY, color);
        model.body.render(pose, buffer, light, OverlayTexture.NO_OVERLAY, color);
        model.rightArm.render(pose, buffer, light, OverlayTexture.NO_OVERLAY, color);
        model.leftArm.render(pose, buffer, light, OverlayTexture.NO_OVERLAY, color);
        model.rightLeg.render(pose, buffer, light, OverlayTexture.NO_OVERLAY, color);
        model.leftLeg.render(pose, buffer, light, OverlayTexture.NO_OVERLAY, color);
    }
}

package thebetweenlands.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.HumanoidArm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.client.render.entity.DecayLayer;

@Mixin(PlayerRenderer.class)
abstract class PlayerDecayRenderMixin extends LivingEntityRenderer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    protected PlayerDecayRenderMixin(EntityRendererProvider.Context context, PlayerModel<AbstractClientPlayer> model, float shadow) {
        super(context, model, shadow);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void betweenlands$addDecay(CallbackInfo ci) {
        addLayer(new DecayLayer((PlayerRenderer) (Object) this));
    }

    @Inject(method = "renderHand", at = @At("TAIL"))
    private void betweenlands$arm(PoseStack pose, MultiBufferSource buffers, int light, AbstractClientPlayer player,
                                  ModelPart arm, ModelPart sleeve, CallbackInfo ci) {
        var model = getModel();
        var mainArm = player.getMainArm() == HumanoidArm.RIGHT ? model.rightArm : model.leftArm;
        if (!player.getMainHandItem().isEmpty() || arm != mainArm) return;
        int color = DecayLayer.tint(player);
        if (color != 0) arm.render(pose, buffers.getBuffer(DecayLayer.SKIN), light, OverlayTexture.NO_OVERLAY, color);
    }
}

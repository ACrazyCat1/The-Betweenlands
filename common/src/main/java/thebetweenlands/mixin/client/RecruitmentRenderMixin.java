package thebetweenlands.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.client.render.entity.RecruitmentRenderer;

@Mixin(EntityRenderer.class)
abstract class RecruitmentRenderMixin {
    @Inject(method = "render", at = @At("HEAD"))
    private void betweenlands$recruitment(Entity entity, float yaw, float partial, PoseStack poses,
            MultiBufferSource buffers, int light, CallbackInfo callback) {
        RecruitmentRenderer.render(entity, partial, poses, buffers);
    }
}

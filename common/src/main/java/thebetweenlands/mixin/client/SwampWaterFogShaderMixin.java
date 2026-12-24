package thebetweenlands.mixin.client;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.renderer.ShaderInstance;
import org.lwjgl.opengl.GL20C;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.client.render.fog.BetweenlandsFog;
import thebetweenlands.client.render.fog.SwampWaterFog;

@Mixin(ShaderInstance.class)
public abstract class SwampWaterFogShaderMixin {
    @Shadow public abstract int getId();

    @Unique private static final int FOG_UNIFORM_UNQUERIED = -2;
    @Unique private int betweenlandsFogUniform = FOG_UNIFORM_UNQUERIED;

    @Unique private int betweenlandsLinearUniform = FOG_UNIFORM_UNQUERIED;

    @Inject(method = "apply", at = @At("RETURN"))
    private void betweenlandsFogDensity(CallbackInfo callback) {
        if (betweenlandsFogUniform == FOG_UNIFORM_UNQUERIED) {
            betweenlandsFogUniform = GL20C.glGetUniformLocation(getId(), "BetweenlandsFogDensity");
        }
        if (betweenlandsFogUniform >= 0) {
            float density = RenderSystem.getShaderFogStart() == Float.MAX_VALUE ? 0.0F : SwampWaterFog.getShaderDensity();
            GL20C.glUniform1f(betweenlandsFogUniform, density);
        }
        if (betweenlandsLinearUniform == FOG_UNIFORM_UNQUERIED) {
            betweenlandsLinearUniform = GL20C.glGetUniformLocation(getId(), "BetweenlandsFogLinear");
        }
        if (betweenlandsLinearUniform >= 0) {
            boolean active = BetweenlandsFog.isLinearShaderActive() && RenderSystem.getShaderFogStart() != Float.MAX_VALUE;
            GL20C.glUniform1f(betweenlandsLinearUniform, active ? 1.0F : 0.0F);
        }
    }
}

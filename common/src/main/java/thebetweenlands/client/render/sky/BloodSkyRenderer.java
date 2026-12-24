package thebetweenlands.client.render.sky;

import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexBuffer;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.lang.ref.WeakReference;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import thebetweenlands.client.audio.ambience.AmbienceEnvironment;
import thebetweenlands.common.world.event.EventBloodSky;
import thebetweenlands.util.GLUProjection;
import thebetweenlands.common.world.event.EventSpoopy;

public final class BloodSkyRenderer {
    public static final ResourceLocation SHADER = BetweenlandsSkyEffects.ID.withPath("blood_sky");
    private static final Matrix4f IDENTITY = new Matrix4f();
    private static final Vec3 LIGHT_DIRECTION = new Vec3(45.0001, 0, 30.0001).normalize();
    private static WeakReference<ClientLevel> world = new WeakReference<>(null);
    private static float previous;
    private static float transparency;
    private static float previousSpoopy;
    private static float spoopy;
    private static ShaderInstance shader;
    private static TextureTarget mask;
    private static VertexBuffer quad;

    private BloodSkyRenderer() {}

    public static void setShader(ShaderInstance instance) {
        shader = instance;
    }

    public static boolean available() {
        return shader != null && Minecraft.getInstance().getMainRenderTarget().getDepthTextureId() > 0;
    }

    public static void tick(ClientLevel level) {
        if (world.get() != level) {
            release();
            world = new WeakReference<>(level);
        }
        previous = transparency;
        transparency = Mth.approach(transparency, AmbienceEnvironment.isActive(level, EventBloodSky.ID) ? 1 : 0, 0.003F);
        if (transparency == 0 || transparency == 1) previous = transparency;
        previousSpoopy = spoopy;
        spoopy = Mth.approach(spoopy, AmbienceEnvironment.isActive(level, EventSpoopy.ID) ? 1 : 0, 0.003F);
        if (spoopy == 0 || spoopy == 1) previousSpoopy = spoopy;
        if (transparency == 0 && spoopy == 0 && mask != null) release();
        // Initialize before the render hook captures this frame's projection.
        if (transparency > 0 || spoopy > 0) GLUProjection.getInstance();
    }

    public static void render(Matrix4f view, Matrix4f projection, float partialTick) {
        float blood = transparency + (transparency - previous) * partialTick;
        float strength = Math.min(1, blood + (spoopy + (spoopy - previousSpoopy) * partialTick) * 0.5F);
        if (strength <= 0.01F) return;
        var client = Minecraft.getInstance();
        if (client.level == null || client.level != world.get() || client.player == null || !available()) return;

        var projector = GLUProjection.getInstance();
        var ray = projector.project(45, 40, 30, GLUProjection.ClampMode.ORTHOGONAL, false);
        var raw = projector.project(45, 40, 30, GLUProjection.ClampMode.NONE, false);
        if (ray.isType(GLUProjection.Projection.Type.FAIL) || raw.isType(GLUProjection.Projection.Type.FAIL)) return;
        var window = client.getWindow();
        float x = (float) (ray.getX() / window.getGuiScaledWidth());
        float y = 1 - (float) (ray.getY() / window.getGuiScaledHeight());
        float rawY = (float) (raw.getY() / window.getGuiScaledWidth());
        float attenuation = attenuation(client.player.getViewVector(partialTick), projector.getFovX() / 2, rawY);
        float density = (0.1F + (blood > 0.01F ? beat(System.nanoTime()) : 0)) * 1.5F;

        var main = client.getMainRenderTarget();
        int texture = RenderSystem.getShaderTexture(0);
        try {
            if (mask == null) {
                mask = new TextureTarget(main.width, main.height, false, Minecraft.ON_OSX);
            } else if (mask.width != main.width || mask.height != main.height) {
                mask.resize(main.width, main.height, Minecraft.ON_OSX);
            }
            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.disableBlend();
            mask.bindWrite(true);
            if (quad == null) quad = createQuad();
            quad.bind();
            shader.safeGetUniform("InverseViewProjection").set(new Matrix4f(projection).mul(view).invert());
            shader.safeGetUniform("MaskPass").set(1);
            RenderSystem.setShaderTexture(0, main.getDepthTextureId());
            quad.drawWithShader(IDENTITY, IDENTITY, shader);

            main.bindWrite(true);
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            shader.safeGetUniform("MaskPass").set(0);
            shader.safeGetUniform("RayPosition").set(x, y);
            shader.safeGetUniform("RayParams").set(density, attenuation, strength / 2.5F);
            RenderSystem.setShaderTexture(0, mask.getColorTextureId());
            quad.drawWithShader(IDENTITY, IDENTITY, shader);
        } finally {
            VertexBuffer.unbind();
            main.bindWrite(true);
            RenderSystem.setShaderTexture(0, texture);
            RenderSystem.disableBlend();
            RenderSystem.depthMask(true);
            RenderSystem.enableDepthTest();
        }
    }

    static float attenuation(Vec3 look, float halfFov, float rawY) {
        var direction = new Vec3(look.x + 0.0001, 0, look.z + 0.0001).normalize();
        float angle = (float) Math.toDegrees(Math.acos(Mth.clamp(LIGHT_DIRECTION.dot(direction), -1, 1)));
        float multiplier = 1;
        if (rawY <= 0) multiplier += Mth.clamp(rawY / 5 * (1 - angle / halfFov), -1, 0);
        if (angle > halfFov) multiplier *= 1 - (angle - halfFov) / 400;
        return multiplier;
    }

    static float beat(long now) {
        double phase = now / 4000000000.0;
        float slow = (float) Math.sin(phase);
        float pulse = Math.abs(slow * slow * (float) Math.sin(phase + 0.05F) * 120) * 180 + 15.5F;
        return Math.abs((float) Math.sin(now / 100000000.0) / 3 / pulse * 30) / 4;
    }

    private static VertexBuffer createQuad() {
        var vertices = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        vertices.addVertex(-1, -1, 0).setUv(0, 0);
        vertices.addVertex(1, -1, 0).setUv(1, 0);
        vertices.addVertex(1, 1, 0).setUv(1, 1);
        vertices.addVertex(-1, 1, 0).setUv(0, 1);
        var buffer = new VertexBuffer(VertexBuffer.Usage.STATIC);
        buffer.bind();
        buffer.upload(vertices.buildOrThrow());
        return buffer;
    }

    static void release() {
        if (mask != null) mask.destroyBuffers();
        if (quad != null) quad.close();
        mask = null;
        quad = null;
        transparency = previous = spoopy = previousSpoopy = 0;
        world.clear();
    }
}

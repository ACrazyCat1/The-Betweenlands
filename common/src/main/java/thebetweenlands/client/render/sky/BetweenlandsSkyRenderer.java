package thebetweenlands.client.render.sky;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexBuffer;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.math.Axis;
import net.minecraft.client.Camera;
import net.minecraft.client.GraphicsStatus;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL12;
import thebetweenlands.client.audio.ambience.AmbienceEnvironment;
import thebetweenlands.client.render.fog.BetweenlandsFog;
import thebetweenlands.client.render.fog.SwampWaterFog;
import thebetweenlands.common.world.event.EventSpoopy;

public final class BetweenlandsSkyRenderer {
    private static final ResourceLocation SPOOPY_TEXTURE =
            BetweenlandsSkyEffects.ID.withPath("textures/sky/spoopy.png");
    private static final ResourceLocation SKY_TEXTURE =
            BetweenlandsSkyEffects.ID.withPath("textures/sky/sky_texture.png");
    public static final ResourceLocation SKY_FOG_SHADER = BetweenlandsSkyEffects.ID.withPath("sky_fog");
    public static final ResourceLocation AURORA_SHADER = BetweenlandsSkyEffects.ID.withPath("aurora");
    private static final AuroraRenderer AURORAS = new AuroraRenderer();
    private static ShaderInstance auroraShader;
    private static final ResourceLocation FOG_TEXTURE =
            BetweenlandsSkyEffects.ID.withPath("textures/sky/fog_texture.png");
    private static final float CELESTIAL_ANGLE = 0.8F;
    private static final double DOME_RADIUS = 55.0D;

    private static VertexBuffer spoopyDome;
    private static VertexBuffer spoopyFlat;
    private static VertexBuffer flatSky;
    private static VertexBuffer skyDome;
    private static ShaderInstance skyFogShader;
    private static int ticks;

    private BetweenlandsSkyRenderer() {
    }

    public static void render(ClientLevel level, Camera camera, float partialTick, Matrix4f positionMatrix,
                              Matrix4f projectionMatrix, boolean foggy) {
        FogType fluid = camera.getFluidInCamera();
        if (foggy || fluid == FogType.LAVA || fluid == FogType.POWDER_SNOW
                || camera.getEntity() instanceof LivingEntity living
                && (living.hasEffect(MobEffects.BLINDNESS) || living.hasEffect(MobEffects.DARKNESS))) {
            return;
        }

        Minecraft client = Minecraft.getInstance();
        boolean fancy = client.options.graphicsMode().get() != GraphicsStatus.FAST;
        VertexBuffer sky;
        Matrix4f view = positionMatrix;
        if (fancy) {
            if (skyDome == null) {
                skyDome = createDome(1);
            }
            sky = skyDome;
        } else {
            if (flatSky == null) {
                flatSky = createFlatSky(0, 1);
            }
            sky = flatSky;
            view = new Matrix4f(positionMatrix).rotate(Axis.XP.rotationDegrees(180.0F));
        }

        float night = Mth.clamp(1.0F - (Mth.cos(CELESTIAL_ANGLE * Mth.TWO_PI) * 2.0F + 0.25F), 0.0F, 1.0F);
        float clear = 1.0F - level.getRainLevel(partialTick);
        float brightness = (night * night * 0.5F + 0.5F) * clear * clear * clear;
        brightness *= BetweenlandsFog.getFade(partialTick) * 0.95F + 0.05F;
        AbstractTexture texture = client.getTextureManager().getTexture(SKY_TEXTURE);
        RenderSystem.setShaderTexture(0, SKY_TEXTURE);
        RenderSystem.setShaderColor(0.1F, 0.8F, 0.55F, brightness / 1.5F);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);
        try {
            if (fancy) {
                texture.bind();
                texture.setFilter(true, false);
            }
            sky.bind();
            sky.drawWithShader(view, projectionMatrix, GameRenderer.getPositionTexShader());
            if (AmbienceEnvironment.isActive(level, EventSpoopy.ID)) {
                // Legacy texture matrix scales UVs by two around the center of the sky.
                if (fancy && spoopyDome == null) spoopyDome = createDome(2);
                if (!fancy && spoopyFlat == null) spoopyFlat = createFlatSky(-0.5F, 1.5F);
                VertexBuffer overlay = fancy ? spoopyDome : spoopyFlat;
                RenderSystem.setShaderTexture(0, SPOOPY_TEXTURE);
                client.getTextureManager().getTexture(SPOOPY_TEXTURE).bind();
                GlStateManager._texParameter(GL12.GL_TEXTURE_2D, GL12.GL_TEXTURE_WRAP_S, GL12.GL_CLAMP_TO_EDGE);
                GlStateManager._texParameter(GL12.GL_TEXTURE_2D, GL12.GL_TEXTURE_WRAP_T, GL12.GL_CLAMP_TO_EDGE);
                overlay.bind();
                overlay.drawWithShader(view, projectionMatrix, GameRenderer.getPositionTexShader());
            }
        } finally {
            VertexBuffer.unbind();
            if (fancy) {
                texture.bind();
                texture.setFilter(false, false);
            }
            RenderSystem.depthMask(true);
            RenderSystem.disableBlend();
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
        if (fancy && skyFogShader != null) {
            renderFog(client, level, camera, partialTick, positionMatrix, projectionMatrix);
        }
        AURORAS.render(level, camera.getPosition(), partialTick, positionMatrix, projectionMatrix, auroraShader);
    }

    public static void setAuroraShader(ShaderInstance shader) {
        auroraShader = shader;
    }

    public static void setSkyFogShader(ShaderInstance shader) {
        skyFogShader = shader;
    }

    public static void tick() {
        ticks++;
        AURORAS.tick(Minecraft.getInstance());
    }

    private static void renderFog(Minecraft client, ClientLevel level, Camera camera, float partialTick,
                                  Matrix4f positionMatrix, Matrix4f projectionMatrix) {
        float renderTicks = ticks + partialTick;
        float rotation = renderTicks * 0.1F;
        float scale = 1.0F / 50.0F * 80.0F;
        Matrix4f domeView = new Matrix4f(positionMatrix).scale(scale)
                .translate(0.0F, 10.0F, 0.0F).scale(1.0F, 0.8F, 1.0F);

        float density = SwampWaterFog.isSubmerged(camera, level) ? SwampWaterFog.density(camera) : 0.0F;
        skyFogShader.safeGetUniform("FogDensity").set(density);
        AbstractTexture texture = client.getTextureManager().getTexture(FOG_TEXTURE);
        int previousTexture = RenderSystem.getShaderTexture(0);
        RenderSystem.setShaderTexture(0, FOG_TEXTURE);
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA,
                GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        RenderSystem.depthMask(false);
        try {
            texture.bind();
            texture.setFilter(true, false);
            skyDome.bind();

            RenderSystem.setShaderColor(0.0F, 0.0F, 0.0F, 0.25F);
            skyDome.drawWithShader(domeView, projectionMatrix, skyFogShader);

            RenderSystem.setShaderColor(0.0F, 0.0F, 0.0F, 0.15F);
            Matrix4f upperView = new Matrix4f(domeView).rotate(Axis.YP.rotationDegrees(rotation))
                    .translate(0.0F, (float) (Math.cos(renderTicks / 150.0F) * 6.0D + 4.0D), 0.0F);
            skyDome.drawWithShader(upperView, projectionMatrix, skyFogShader);

            Matrix4f lowerView = new Matrix4f(domeView).rotate(Axis.YP.rotationDegrees(-rotation / 1.8F))
                    .translate(0.0F, (float) (-Math.sin(renderTicks / 170.0F) * 6.0D + 4.0D), 0.0F);
            skyDome.drawWithShader(lowerView, projectionMatrix, skyFogShader);
        } finally {
            VertexBuffer.unbind();
            texture.bind();
            texture.setFilter(false, false);
            RenderSystem.setShaderTexture(0, previousTexture);
            RenderSystem.depthMask(true);
            RenderSystem.disableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    public static void releaseBuffers() {
        if (spoopyDome != null) spoopyDome.close();
        if (spoopyFlat != null) spoopyFlat.close();
        spoopyDome = spoopyFlat = null;
        AURORAS.release();
        BloodSkyRenderer.release();
        if (flatSky != null) {
            flatSky.close();
            flatSky = null;
        }
        if (skyDome != null) {
            skyDome.close();
            skyDome = null;
        }
    }

    private static VertexBuffer createFlatSky(float min, float max) {
        BufferBuilder vertices = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        vertices.addVertex(-90.0F, -50.0F, -90.0F).setUv(min, min);
        vertices.addVertex(-90.0F, -50.0F, 90.0F).setUv(min, max);
        vertices.addVertex(90.0F, -50.0F, 90.0F).setUv(max, max);
        vertices.addVertex(90.0F, -50.0F, -90.0F).setUv(max, min);
        return upload(vertices);
    }

    private static VertexBuffer createDome(int uvScale) {
        BufferBuilder vertices = Tesselator.getInstance().begin(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.POSITION_TEX);
        for (int x = -12; x < 12; x++) {
            for (int z = -12; z < 12; z++) {
                addDomeVertex(vertices, uvScale, x, z);
                addDomeVertex(vertices, uvScale, x + 1, z + 1);
                addDomeVertex(vertices, uvScale, x, z + 1);
                addDomeVertex(vertices, uvScale, x + 1, z + 1);
                addDomeVertex(vertices, uvScale, x, z);
                addDomeVertex(vertices, uvScale, x + 1, z);
            }
        }
        return upload(vertices);
    }

    private static void addDomeVertex(BufferBuilder vertices, int uvScale, int tileX, int tileZ) {
        Vec3 point = new Vec3(tileX * 5.0D, 20.0D, tileZ * 5.0D).normalize().scale(DOME_RADIUS);
        vertices.addVertex((float) point.x, (float) (point.y - 18.0D), (float) point.z)
                .setUv((float) (point.x * uvScale / (DOME_RADIUS * 2.0D) + 0.5D),
                        (float) (1.0D - (point.z * uvScale / (DOME_RADIUS * 2.0D) + 0.5D)));
    }

    private static VertexBuffer upload(BufferBuilder vertices) {
        VertexBuffer buffer = new VertexBuffer(VertexBuffer.Usage.STATIC);
        buffer.bind();
        try {
            buffer.upload(vertices.buildOrThrow());
        } finally {
            VertexBuffer.unbind();
        }
        return buffer;
    }
}

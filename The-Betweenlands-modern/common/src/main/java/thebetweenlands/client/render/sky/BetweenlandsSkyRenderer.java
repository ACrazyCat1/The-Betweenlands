package thebetweenlands.client.render.sky;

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
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public final class BetweenlandsSkyRenderer {
    private static final ResourceLocation SKY_TEXTURE =
            BetweenlandsSkyEffects.ID.withPath("textures/sky/sky_texture.png");
    private static final float CELESTIAL_ANGLE = 0.8F;
    private static final double DOME_RADIUS = 55.0D;

    private static VertexBuffer flatSky;
    private static VertexBuffer skyDome;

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
                skyDome = createDome();
            }
            sky = skyDome;
        } else {
            if (flatSky == null) {
                flatSky = createFlatSky();
            }
            sky = flatSky;
            view = new Matrix4f(positionMatrix).rotate(Axis.XP.rotationDegrees(180.0F));
        }

        float night = Mth.clamp(1.0F - (Mth.cos(CELESTIAL_ANGLE * Mth.TWO_PI) * 2.0F + 0.25F), 0.0F, 1.0F);
        float clear = 1.0F - level.getRainLevel(partialTick);
        float brightness = (night * night * 0.5F + 0.5F) * clear * clear * clear;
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
    }

    public static void releaseBuffers() {
        if (flatSky != null) {
            flatSky.close();
            flatSky = null;
        }
        if (skyDome != null) {
            skyDome.close();
            skyDome = null;
        }
    }

    private static VertexBuffer createFlatSky() {
        BufferBuilder vertices = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        vertices.addVertex(-90.0F, -50.0F, -90.0F).setUv(0.0F, 0.0F);
        vertices.addVertex(-90.0F, -50.0F, 90.0F).setUv(0.0F, 1.0F);
        vertices.addVertex(90.0F, -50.0F, 90.0F).setUv(1.0F, 1.0F);
        vertices.addVertex(90.0F, -50.0F, -90.0F).setUv(1.0F, 0.0F);
        return upload(vertices);
    }

    private static VertexBuffer createDome() {
        BufferBuilder vertices = Tesselator.getInstance().begin(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.POSITION_TEX);
        for (int x = -12; x < 12; x++) {
            for (int z = -12; z < 12; z++) {
                addDomeVertex(vertices, x, z);
                addDomeVertex(vertices, x + 1, z + 1);
                addDomeVertex(vertices, x, z + 1);
                addDomeVertex(vertices, x + 1, z + 1);
                addDomeVertex(vertices, x, z);
                addDomeVertex(vertices, x + 1, z);
            }
        }
        return upload(vertices);
    }

    private static void addDomeVertex(BufferBuilder vertices, int tileX, int tileZ) {
        Vec3 point = new Vec3(tileX * 5.0D, 20.0D, tileZ * 5.0D).normalize().scale(DOME_RADIUS);
        vertices.addVertex((float) point.x, (float) (point.y - 18.0D), (float) point.z)
                .setUv((float) (point.x / (DOME_RADIUS * 2.0D) + 0.5D),
                        (float) (1.0D - (point.z / (DOME_RADIUS * 2.0D) + 0.5D)));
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

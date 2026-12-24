package thebetweenlands.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.joml.Vector3f;
import org.lwjgl.glfw.GLFW;
import thebetweenlands.client.render.model.animation.EntityMotions;
import thebetweenlands.client.render.model.animation.ModelMotion;
import thebetweenlands.client.render.model.animation.MotionInput;
import thebetweenlands.client.render.model.entity.EntityModelCatalog;

/** Inspect unregistered models without creating entity IDs or writing to a world. */
public final class EntityModelScreen extends Screen {
    private final List<EntityModelCatalog.Entry> models = EntityModelCatalog.entries();
    private final Vector3f center = new Vector3f();
    private final CompoundTag channels = new CompoundTag();
    private ModelMotion motion;
    private int ticks;
    private boolean walking;
    private int index;
    private ModelPart root;
    private float size;
    private float yaw = -30;
    private float pitch = -15;

    private EntityModelScreen() {
        super(Component.literal("Betweenlands entity models"));
        select(0);
    }

    public static int open() {
        Minecraft client = Minecraft.getInstance();
        client.tell(() -> {
            if (client.player != null) {
                client.setScreen(new EntityModelScreen());
            }
        });
        return 1;
    }

    private void select(int next) {
        index = Math.floorMod(next, models.size());
        root = models.get(index).bake();
        motion = EntityMotions.bind(models.get(index).name(), root);
        Vector3f min = new Vector3f(Float.POSITIVE_INFINITY);
        Vector3f max = new Vector3f(Float.NEGATIVE_INFINITY);
        root.visit(new PoseStack(), (pose, path, id, cube) -> {
            for (int i = 0; i < 8; i++) {
                Vector3f point = new Vector3f((i & 1) == 0 ? cube.minX : cube.maxX,
                        (i & 2) == 0 ? cube.minY : cube.maxY, (i & 4) == 0 ? cube.minZ : cube.maxZ);
                pose.pose().transformPosition(point.div(16));
                min.min(point);
                max.max(point);
            }
        });
        center.set(min).add(max).mul(0.5F);
        size = Math.max(0.01F, min.distance(max));
    }

    @Override
    public void tick() {
        ticks++;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        renderBackground(graphics, mouseX, mouseY, delta);
        var entry = models.get(index);
        if (motion != null) {
            float age = ticks + delta;
            motion.apply(new MotionInput(entry.name(), null, age, delta, walking ? age : 0, walking ? 0.65F : 0,
                    0, 0, channels));
        }
        graphics.drawCenteredString(font, (index + 1) + " / " + models.size() + "   " + entry.name(),
                width / 2, 12, 0xFFFFFF);
        graphics.drawCenteredString(font, "← / → Browse    A–Z Jump    Space Walk    Drag Rotate",
                width / 2, height - 18, 0xFFFFFF);
        graphics.flush();
        PoseStack pose = graphics.pose();
        pose.pushPose();
        pose.translate(width / 2.0F, height / 2.0F, 150);
        float scale = Math.min(280, Math.min(width - 20, height - 52)) / size;
        pose.scale(scale, scale, -scale);
        pose.mulPose(Axis.XP.rotationDegrees(pitch));
        pose.mulPose(Axis.YP.rotationDegrees(yaw));
        pose.translate(-center.x, -center.y, -center.z);
        drawLayer(graphics, entry.skin().get());
        if (entry.overlay() != null) {
            drawLayer(graphics, entry.overlay());
        }
        pose.popPose();
    }

    private void drawLayer(GuiGraphics graphics, ResourceLocation texture) {
        var buffers = minecraft.renderBuffers().bufferSource();
        root.render(graphics.pose(), buffers.getBuffer(RenderType.entityTranslucent(texture)),
                LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
        buffers.endBatch();
    }

    @Override
    public boolean keyPressed(int key, int scanCode, int modifiers) {
        if (key == GLFW.GLFW_KEY_SPACE) {
            walking = !walking;
            return true;
        }
        if (key == GLFW.GLFW_KEY_RIGHT || key == GLFW.GLFW_KEY_LEFT) {
            select(index + (key == GLFW.GLFW_KEY_RIGHT ? 1 : -1));
            return true;
        }
        return super.keyPressed(key, scanCode, modifiers);
    }

    @Override
    public boolean charTyped(char character, int modifiers) {
        char initial = Character.toLowerCase(character);
        for (int offset = 1; offset <= models.size(); offset++) {
            int next = (index + offset) % models.size();
            if (models.get(next).name().charAt(0) == initial) {
                select(next);
                return true;
            }
        }
        return super.charTyped(character, modifiers);
    }

    @Override
    public boolean mouseDragged(double x, double y, int button, double dx, double dy) {
        yaw += (float) dx;
        pitch -= (float) dy;
        return true;
    }
}

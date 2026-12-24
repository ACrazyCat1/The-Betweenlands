package thebetweenlands.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.math.Axis;
import java.util.Random;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.registries.BlockRegistry;

public final class GuiCrawler {
    public float updateCounter = 0;
    private float prevPosX = 0;
    private float prevPosY = 0;
    private float posX = 0;
    private float posY = 0;
    private float motionY = 0;
    private float motionX = 0;
    private Random rand;
    private float rotateBias;
    private final int sprite;
    private float rotation;
    private float prevHurtRotation;
    private float hurtRotation;
    private float hurtTint;
    private float alpha = 1;
    private int hurtDir;
    private final int size;

    public boolean dead;
    public boolean dropping;

    public GuiCrawler(float x, float y, float mX, float mY) {
        this.posX = this.prevPosX = x;
        this.posY = this.prevPosY = y;
        this.motionX = mX;
        this.motionY = mY;
        this.rand = new Random();
        this.hurtDir = this.rand.nextBoolean() ? 1 : -1;
        this.sprite = rand.nextInt(4);
        this.size = sprite == 3 ? 32 : 16;
    }

    public void update(int hurtTicks) {
        this.prevHurtRotation = this.hurtRotation;
        if(hurtTicks > 0) {
            this.hurtRotation = (float)Math.pow((hurtTicks / 10.0f) - 0.5f, 5) * 16 * (float) Math.PI;
            this.hurtTint = hurtTicks / 10.0f;
        } else {
            this.hurtRotation = 0;
            this.hurtTint = 0;
        }

        this.updateCounter++;

        if(this.updateCounter > 80) {
            this.dead = true;
        } else if(this.updateCounter > 70) {
            this.alpha = (80 - this.updateCounter) / 10.0f;
        }

        this.prevPosX = this.posX;
        this.prevPosY = this.posY;

        this.posY += this.motionY;
        this.posX += this.motionX;

        double speed = Mth.sqrt(this.motionX * this.motionX + this.motionY * this.motionY);

        Vec3 normal = new Vec3(0, 0, 1);
        Vec3 motion = new Vec3(this.motionX, this.motionY, 0);
        Vec3 side = motion.normalize().cross(normal);

        if(this.rand.nextInt(10) == 0) {
            this.rotateBias = (this.rand.nextFloat() - 0.5f) * 0.1f;
        }

        Vec3 newMotion = motion.add(side.scale(speed * ((this.rand.nextFloat() - 0.5f) * 0.5f + this.rotateBias))).normalize().scale(speed);
        this.motionX = (float) newMotion.x;
        this.motionY = (float) newMotion.y;

        this.rotation = (float) Mth.atan2(this.motionY, this.motionX) + (float) Math.PI * 0.5f;

        if(this.dropping) {
            this.motionY += 8;
            this.motionX *= 0.5f;
        }
    }

    private static final int[] FRAMES = {0, 1, 0, 2};
    private static final ResourceLocation[] SPRITES = new ResourceLocation[4];
    static {
        for (int i = 0; i < SPRITES.length; i++) {
            SPRITES[i] = BlockRegistry.id("textures/particle/swarm_" + (i + 1) + ".png");
        }
    }

    public void render(GuiGraphics graphics, float partialTick) {
        var pose = graphics.pose();
        pose.pushPose();
        pose.translate(Mth.lerp(partialTick, prevPosX, posX) + size / 2F,
                Mth.lerp(partialTick, prevPosY, posY) + size / 2F, 0);
        pose.mulPose(Axis.ZP.rotation(rotation + hurtDir * Mth.lerp(partialTick, prevHurtRotation, hurtRotation)));
        RenderSystem.setShaderColor(1, 1 - hurtTint, 1 - hurtTint, alpha);
        int frame = FRAMES[(int) updateCounter % FRAMES.length];
        graphics.blit(SPRITES[sprite], -size / 2, -size / 2, 0, frame * size, size, size, size, size * 3);
        pose.popPose();
    }
}

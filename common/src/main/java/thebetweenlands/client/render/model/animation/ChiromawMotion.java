package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class ChiromawMotion extends ModelMotion {
    private final ModelPart leg_left1;
    private final ModelPart head_base;
    private final ModelPart lil_tail2;
    private final ModelPart lil_tail3;
    private final ModelPart head_jaw1;
    private final ModelPart lil_tail1;
    private final ModelPart leg_right1;
    private final ModelPart arm_right1;
    private final ModelPart arm_right2;
    private final ModelPart arm_left1;
    private final ModelPart arm_left2;
    private final ModelPart arm_left_lower;
    private final ModelPart arm_left_upper;
    private final ModelPart head_main;
    private final ModelPart chest;
    private final ModelPart jaw_main;
    private final ModelPart arm_right_lower;
    private final ModelPart arm_right_upper;

    ChiromawMotion(ModelPart tree) {
        super(tree);
        leg_left1 = tree.getChild("body_base").getChild("body_buttpart").getChild("leg_left1");
        head_base = tree.getChild("body_base").getChild("neck").getChild("head_base");
        lil_tail2 = tree.getChild("body_base").getChild("body_buttpart").getChild("lil_tail1").getChild("lil_tail2");
        lil_tail3 = lil_tail2.getChild("lil_tail3");
        head_jaw1 = head_base.getChild("head_jaw1");
        lil_tail1 = tree.getChild("body_base").getChild("body_buttpart").getChild("lil_tail1");
        leg_right1 = tree.getChild("body_base").getChild("body_buttpart").getChild("leg_right1");
        arm_right1 = tree.getChild("body_base").getChild("arm_right1");
        arm_right2 = arm_right1.getChild("arm_right2");
        arm_left1 = tree.getChild("body_base").getChild("arm_left1");
        arm_left2 = arm_left1.getChild("arm_left2");
        arm_left_lower = tree.getChild("body").getChild("chest").getChild("arm_left_upper").getChild("arm_left_lower");
        arm_left_upper = tree.getChild("body").getChild("chest").getChild("arm_left_upper");
        head_main = tree.getChild("body").getChild("chest").getChild("head_main");
        chest = tree.getChild("body").getChild("chest");
        jaw_main = head_main.getChild("jaw_main");
        arm_right_lower = tree.getChild("body").getChild("chest").getChild("arm_right_upper").getChild("arm_right_lower");
        arm_right_upper = chest.getChild("arm_right_upper");
    }

    @Override
    protected void animate(MotionInput input) {
        float partialRenderTicks = input.partial();
        float flap = Mth.sin((input.age()) * 0.5F) * 0.6F;
        if (input.flag("Hanging")) {
            arm_right1.zRot = 0.5462880558742251F;
            arm_right2.zRot = 0F;
            arm_left1.zRot = -0.5462880558742251F;
            arm_left2.zRot = 0F;
            arm_right1.yRot = 0.0091106186954104F;
            arm_right2.yRot = 0F;
            arm_left1.yRot = -0.0091106186954104F;
            arm_left2.yRot = 0;
            leg_right1.xRot = -2.276432943376204F;
            leg_left1.xRot = -2.276432943376204F;
            lil_tail1.xRot = 0.27314402793711257F;
            lil_tail2.xRot = 0.36425021489121656F;
            lil_tail3.xRot = 0.40980330836826856F;
            lil_tail1.xRot = 0.27314402793711257F;
            lil_tail2.xRot = 0.36425021489121656F;
            lil_tail3.xRot = 0.40980330836826856F;
            head_jaw1.xRot = 0.9560913642424937F;
            head_base.xRot = 0.091106186954104F;
        } else {
            arm_right1.zRot = 0.5462880558742251F;
            arm_right2.zRot = 0F;
            arm_left1.zRot = -0.5462880558742251F;
            arm_left2.zRot = 0;
            arm_right1.yRot = 0.9091106186954104F;
            arm_right2.yRot = 0F;
            arm_left1.yRot = -0.9091106186954104F;
            arm_left2.yRot = 0;
            float globalSpeed = 1F;
            float globalDegree = 1F;
            float frame = input.age();
            swing(arm_right1, globalSpeed * 0.5f, globalDegree * 1.1f, false, 2.8f, 0.5f, frame, 1F);
            flap(arm_right2, globalSpeed * 0.5f, globalDegree * 0.8f, false, 2.0f, 0f, frame, 1F);
            swing(arm_left1, globalSpeed * 0.5f, globalDegree * 1.1f, true, 2.8f, -0.5f, frame, 1F);
            flap(arm_left2, globalSpeed * 0.5f, globalDegree * 0.8f, true, 2.0f, 0f, frame, 1F);
            walk(arm_right1, globalSpeed * 0.5f, globalDegree * 0.6f * 0.7f, true, 1.2f, 0.15f, frame, 1F);
            walk(arm_right2, globalSpeed * 0.5f, globalDegree * 1.2f * 0.7f, false, 1.2f, -0.9f, frame, 1F);
            walk(arm_left1, globalSpeed * 0.5f, globalDegree * 0.6f * 0.7f, true, 1.2f, 0.15f, frame, 1F);
            walk(arm_left2, globalSpeed * 0.5f, globalDegree * 1.2f * 0.7f, false, 1.2f, -0.9f, frame, 1F);
            leg_right1.xRot = -2.276432943376204F + flap * 0.5F;
            leg_left1.xRot = -2.276432943376204F + flap * 0.5F;
            lil_tail1.xRot = 0.27314402793711257F + flap * 0.5F;
            lil_tail2.xRot = 0.36425021489121656F + flap * 0.25F;
            lil_tail3.xRot = 0.40980330836826856F + flap * 0.125F;
            head_jaw1.xRot = 0.9560913642424937F - flap * 0.5F;
            head_base.xRot = -0.698132F;
            if (input.skin().equals("chiromaw_rider")) {
                float animationShootingTick = input.value("Reload", 0F);
                float animationShooting = animationShootingTick + partialRenderTicks;
                if (input.value("Reload", 0F) < 90) {
                    chest.yRot = 0F + convertDegtoRad(animationShooting);
                    head_main.yRot = 0F - convertDegtoRad(animationShooting);
                    head_main.xRot = -0.5918411493512771F + convertDegtoRad(animationShooting) / (float)Math.PI;
                    jaw_main.xRot = 0.5009094953223726F - convertDegtoRad(animationShooting) / (float)Math.PI;
                    arm_left_upper.yRot = 0.045553093477052F - convertDegtoRad(animationShooting);
                    arm_left_lower.xRot = -0.6829473363053812F + convertDegtoRad(animationShooting) / (float)Math.PI;
                    arm_right_upper.xRot = 0.9105382707654417F - convertDegtoRad(animationShooting);
                    arm_right_upper.zRot = 0.18203784098300857F + convertDegtoRad(animationShooting) / (float)Math.PI;
                    arm_right_lower.xRot = -2.5497515042385164F + convertDegtoRad(animationShooting);
                }
                if (input.value("Reload", 0F) >= 90) {
                    chest.yRot = 0F + convertDegtoRad(90F) - convertDegtoRad(animationShooting -90) * 9;
                    head_main.yRot = 0F - convertDegtoRad(90F) + convertDegtoRad(animationShooting -90) * 9;
                    head_main.xRot = -0.5918411493512771F + convertDegtoRad(90F) / (float)Math.PI - (convertDegtoRad(animationShooting -90) / (float)Math.PI) * 9;
                    jaw_main.xRot = 0.5009094953223726F - convertDegtoRad(90F) / (float)Math.PI + (convertDegtoRad(animationShooting -90) / (float)Math.PI) * 9;
                    arm_left_upper.yRot = 0.045553093477052F - convertDegtoRad(90F) + convertDegtoRad(animationShooting -90)* 9;
                    arm_left_lower.xRot = -0.6829473363053812F + convertDegtoRad(90F) / (float)Math.PI - (convertDegtoRad(animationShooting -90) / (float)Math.PI) * 9;
                    arm_right_upper.xRot = 0.9105382707654417F - convertDegtoRad(90F) + convertDegtoRad(animationShooting -90) * 9;
                    arm_right_upper.zRot = 0.18203784098300857F + convertDegtoRad(90F) / (float)Math.PI - (convertDegtoRad(animationShooting -90) / (float)Math.PI) * 9;
                    arm_right_lower.xRot = -2.5497515042385164F + convertDegtoRad(90F) - convertDegtoRad(animationShooting -90) * 9;
                }
            }
        }
    }
}

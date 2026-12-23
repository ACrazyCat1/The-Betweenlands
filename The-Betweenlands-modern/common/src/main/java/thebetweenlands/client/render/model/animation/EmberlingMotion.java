package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class EmberlingMotion extends ModelMotion {
    private final ModelPart arm_left1;
    private final ModelPart body3;
    private final ModelPart arm_right1;
    private final ModelPart tail7;
    private final ModelPart head_main;
    private final ModelPart gillthingy_right_lower1;
    private final ModelPart tail3;
    private final ModelPart gillthingy_left_lower1;
    private final ModelPart tail1;
    private final ModelPart hindleg_right1;
    private final ModelPart body4;
    private final ModelPart tail2;
    private final ModelPart gillthingy_left_lower2;
    private final ModelPart gillthingy_right_upper1;
    private final ModelPart gillthingy_right_upper2;
    private final ModelPart gillthingy_left_upper2;
    private final ModelPart jaw_lower;
    private final ModelPart hindleg_right2;
    private final ModelPart gillthingy_right_lower2;
    private final ModelPart body2;
    private final ModelPart tail4;
    private final ModelPart tail6;
    private final ModelPart tail5;
    private final ModelPart gillthingy_left_upper1;
    private final ModelPart hindleg_left1;
    private final ModelPart hindleg_left2;

    EmberlingMotion(ModelPart tree) {
        super(tree);
        arm_left1 = tree.getChild("body3").getChild("body2").getChild("body_base").getChild("arm_left1");
        body3 = tree.getChild("body3");
        arm_right1 = tree.getChild("body3").getChild("body2").getChild("body_base").getChild("arm_right1");
        tail7 = tree.getChild("body3").getChild("body4").getChild("body5").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4").getChild("tail5").getChild("tail6").getChild("tail7");
        head_main = tree.getChild("body3").getChild("body2").getChild("body_base").getChild("neckpiece").getChild("head_main");
        gillthingy_right_lower1 = head_main.getChild("gillthingy_right_lower1");
        tail3 = tree.getChild("body3").getChild("body4").getChild("body5").getChild("tail1").getChild("tail2").getChild("tail3");
        gillthingy_left_lower1 = head_main.getChild("gillthingy_left_lower1");
        tail1 = tree.getChild("body3").getChild("body4").getChild("body5").getChild("tail1");
        hindleg_right1 = body3.getChild("hindleg_right1");
        body4 = body3.getChild("body4");
        tail2 = tail1.getChild("tail2");
        gillthingy_left_lower2 = gillthingy_left_lower1.getChild("gillthingy_left_lower2");
        gillthingy_right_upper1 = head_main.getChild("gillthingy_right_upper1");
        gillthingy_right_upper2 = gillthingy_right_upper1.getChild("gillthingy_right_upper2");
        gillthingy_left_upper2 = tree.getChild("body3").getChild("body2").getChild("body_base").getChild("neckpiece").getChild("head_main").getChild("gillthingy_left_upper1").getChild("gillthingy_left_upper2");
        jaw_lower = tree.getChild("body3").getChild("body2").getChild("body_base").getChild("neckpiece").getChild("head_main").getChild("jaw_connection").getChild("jaw_lower");
        hindleg_right2 = hindleg_right1.getChild("hindleg_right2");
        gillthingy_right_lower2 = gillthingy_right_lower1.getChild("gillthingy_right_lower2");
        body2 = body3.getChild("body2");
        tail4 = tail3.getChild("tail4");
        tail6 = tree.getChild("body3").getChild("body4").getChild("body5").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4").getChild("tail5").getChild("tail6");
        tail5 = tail4.getChild("tail5");
        gillthingy_left_upper1 = head_main.getChild("gillthingy_left_upper1");
        hindleg_left1 = body3.getChild("hindleg_left1");
        hindleg_left2 = hindleg_left1.getChild("hindleg_left2");
    }

    @Override
    protected void animate(MotionInput input) {
        living(input);
        float rotationYaw = input.yaw();
        float rotationPitch = input.pitch();
        float heady = Mth.sin((rotationYaw / (180F / (float) Math.PI)) * 0.5F);
        float headx = Mth.sin((rotationPitch / (180F / (float) Math.PI)) * 0.5F);
        if ((input.flag("Sitting") || input.skin().equals("emberling_sleeping"))) {
            head_main.yRot =  0F;
            head_main.xRot = 0F;
        }
        else {
            head_main.yRot = heady;
            head_main.xRot = 0.045553093477052F + headx + input.value("HeadOffset", 0F);
        }
    }

    private void living(MotionInput input) {
        float limbSwing = input.swing();
        float limbSwingAngle = input.speed();
        float animation = Mth.sin(limbSwing * 0.6F) * limbSwingAngle * 0.4F;
        float flap = Mth.sin((input.age()) * 0.2F) * 0.8F;
        float headFlap = Mth.sin((input.age()) * 0.6F) * 0.7F;
        gillthingy_left_upper1.yRot = 0.5918411493512771F - flap * 0.125F;
        gillthingy_left_upper2.yRot = 0.22759093446006054F - flap * 0.25F;
        gillthingy_right_upper1.yRot = -0.5918411493512771F + flap * 0.125F;
        gillthingy_right_upper2.yRot = -0.22759093446006054F + flap * 0.25F;
        gillthingy_left_lower1.yRot = 0.8651597102135892F - flap * 0.125F;
        gillthingy_left_lower2.yRot = 0.31869712141416456F - flap * 0.25F;
        gillthingy_right_lower1.yRot = -0.8651597102135892F + flap * 0.125F;
        gillthingy_right_lower2.yRot = -0.31869712141416456F + flap * 0.25F;
        if (input.flag("FlameAttack")) {
            jaw_lower.xRot = 1F;
            head_main.zRot = 0F + headFlap;
        }
        else {
            jaw_lower.xRot = (!(input.flag("Sitting") || input.skin().equals("emberling_sleeping")) ? 0.40980330836826856F : 0.2F ) + flap * (!(input.flag("Sitting") || input.skin().equals("emberling_sleeping")) ? 0.5F : 0.125F);
            head_main.zRot = 0F;
        }
        if ((input.flag("Sitting") || input.skin().equals("emberling_sleeping"))) {
            body3.y= 20.5F;
            hindleg_left1.xRot = -1.4F;
            hindleg_right1.xRot = -1.4F;
            hindleg_left2.xRot = 0.7740535232594852F;
            hindleg_right2.xRot = 0.7740535232594852F;
            arm_right1.xRot = -1.1F;
            arm_right1.yRot = 0.091106186954104F;
            arm_right1.zRot = 0.18203784098300857F;
            arm_left1.xRot = -1.1F;
            arm_left1.yRot = -0.091106186954104F;
            arm_left1.zRot = -0.18203784098300857F;
            body2.yRot = 0F;
            body4.yRot = 0F ;
            body2.xRot = 0F + flap * 0.0125F;
            body4.xRot = -0.18203784098300857F - flap * 0.025F;
            tail1.yRot = 0.4F;
            tail2.yRot = 0.4F;
            tail3.yRot = 0.4F;
            tail4.yRot = 0.6F;
            tail5.yRot = 0.8F;
            tail6.yRot = 0.4F;
            tail7.yRot = 0.2F;
            tail2.zRot = 0.3F;
            tail3.zRot = 0.3F;
            tail4.zRot = 0.3F;
        }
        else
        {
            body3.y= 15.5F;
            hindleg_left1.xRot = -0.2617993877991494F + animation * 2F;
            hindleg_right1.xRot = -0.2617993877991494F - animation * 2F;
            hindleg_left2.xRot = 0.7740535232594852F;
            hindleg_right2.xRot = 0.7740535232594852F;
            arm_right1.xRot = 0.22759093446006054F + animation * 2F;
            arm_right1.yRot = 0.091106186954104F + animation;
            arm_right1.zRot = 0.18203784098300857F + input.value("Angle", 0F);
            arm_left1.xRot = 0.22759093446006054F - animation * 2F;
            arm_left1.yRot = -0.091106186954104F + animation;
            arm_left1.zRot = -0.18203784098300857F - input.value("Angle", 0F);
            body2.yRot = 0F + animation * 0.8F + input.value("Angle", 0F) * 0.125F;
            body4.yRot = 0F - animation * 0.8F - input.value("Angle", 0F) * 0.125F;
            tail1.yRot = 0F + animation * 0.5F - flap * 0.25F + input.value("Angle", 0F) * 0.125F;
            tail2.yRot = 0F + animation * 0.5F - flap * 0.25F + input.value("Angle", 0F) * 0.125F;
            tail3.yRot = 0F - animation * 0.5F + flap * 0.25F - input.value("Angle", 0F) * 0.125F;
            tail4.yRot = 0F - animation * 0.5F + flap * 0.25F - input.value("Angle", 0F) * 0.125F;
            tail5.yRot = 0F - animation * 0.5F + flap * 0.25F - input.value("Angle", 0F) * 0.125F;
            tail6.yRot = 0F - animation * 0.5F + flap * 0.25F - input.value("Angle", 0F) * 0.125F;
            tail7.yRot = 0F - animation * 0.5F + flap * 0.25F - input.value("Angle", 0F) * 0.125F;
            tail2.zRot = 0F;
            tail3.zRot = 0F;
            tail4.zRot = 0F;
        }
    }
}

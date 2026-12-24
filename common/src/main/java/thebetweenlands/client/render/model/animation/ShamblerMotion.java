package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class ShamblerMotion extends ModelMotion {
    private final ModelPart tail2;
    private final ModelPart mouth_arm3a;
    private final ModelPart tail5;
    private final ModelPart tail6;
    private final ModelPart mouth_arm2a;
    private final ModelPart hindleg_left3;
    private final ModelPart hindleg_right3;
    private final ModelPart hindleg_right1;
    private final ModelPart mouth_arm2c;
    private final ModelPart hindleg_left1;
    private final ModelPart hindleg_left2;
    private final ModelPart mouth_arm3c;
    private final ModelPart mouth_arm4c;
    private final ModelPart tail3;
    private final ModelPart body_base;
    private final ModelPart foot_right1;
    private final ModelPart head1;
    private final ModelPart mouth_arm1a;
    private final ModelPart mouth_arm1c;
    private final ModelPart tail4;
    private final ModelPart foot_left1;
    private final ModelPart hindleg_right2;
    private final ModelPart mouth_arm4a;

    ShamblerMotion(ModelPart tree) {
        super(tree);
        tail2 = tree.getChild("body_base").getChild("body2").getChild("body3").getChild("weird_butt").getChild("surprise_tail").getChild("tail2");
        mouth_arm3a = tree.getChild("body_base").getChild("head1").getChild("mouth_arm3a");
        tail5 = tree.getChild("body_base").getChild("body2").getChild("body3").getChild("weird_butt").getChild("surprise_tail").getChild("tail2").getChild("tail3").getChild("tail4").getChild("tail5");
        tail6 = tail5.getChild("tail6");
        mouth_arm2a = tree.getChild("body_base").getChild("head1").getChild("mouth_arm2a");
        hindleg_left3 = tree.getChild("body_base").getChild("body2").getChild("hindleg_left1").getChild("hindleg_left2").getChild("hindleg_left3");
        hindleg_right3 = tree.getChild("body_base").getChild("body2").getChild("hindleg_right1").getChild("hindleg_right2").getChild("hindleg_right3");
        hindleg_right1 = tree.getChild("body_base").getChild("body2").getChild("hindleg_right1");
        mouth_arm2c = tree.getChild("body_base").getChild("head1").getChild("mouth_arm2a").getChild("mouth_arm2b").getChild("mouth_arm2c");
        hindleg_left1 = tree.getChild("body_base").getChild("body2").getChild("hindleg_left1");
        hindleg_left2 = hindleg_left1.getChild("hindleg_left2");
        mouth_arm3c = tree.getChild("body_base").getChild("head1").getChild("mouth_arm3a").getChild("mouth_arm3b").getChild("mouth_arm3c");
        mouth_arm4c = tree.getChild("body_base").getChild("head1").getChild("mouth_arm4a").getChild("mouth_arm4b").getChild("mouth_arm4c");
        tail3 = tail2.getChild("tail3");
        body_base = tree.getChild("body_base");
        foot_right1 = hindleg_right3.getChild("foot_right1");
        head1 = body_base.getChild("head1");
        mouth_arm1a = head1.getChild("mouth_arm1a");
        mouth_arm1c = tree.getChild("body_base").getChild("head1").getChild("mouth_arm1a").getChild("mouth_arm1b").getChild("mouth_arm1c");
        tail4 = tail3.getChild("tail4");
        foot_left1 = hindleg_left3.getChild("foot_left1");
        hindleg_right2 = hindleg_right1.getChild("hindleg_right2");
        mouth_arm4a = head1.getChild("mouth_arm4a");
    }

    @Override
    protected void animate(MotionInput input) {
        living(input);
        float netHeadYaw = input.yaw();
        head1.yRot = (float)Mth.clamp(Math.toRadians(netHeadYaw), -60, 60);
    }

    private void living(MotionInput input) {
        float limbSwing = input.swing();
        float limbSwingAmount = input.speed();
        float animation = Mth.cos((limbSwing * 1.2F) * 0.75F) * 0.3F * limbSwingAmount * 0.5F;
        float animation2 = Mth.sin((limbSwing * 1.2F) * 0.75F) * 0.3F * limbSwingAmount * 0.5F;
        float flap = Mth.sin((input.age()) * 0.3F) * 0.8F;
        float smoothedAngle = input.value("Angle", 0F);
        float headX = 0F + input.pitch() / (180F / (float) Math.PI);
        hindleg_left1.xRot = 0.5235987755982988F - (animation2 * 14F) + flap * 0.1F - flap * 0.075F/ (180F / (float) Math.PI);
        hindleg_right1.xRot = 0.5235987755982988F - (animation * 14F) + flap * 0.1F - flap * 0.075F/ (180F / (float) Math.PI);
        hindleg_left2.xRot = 0.4363323129985824F + (animation2 * 8F) - flap * 0.05F + flap * 0.075F/ (180F / (float) Math.PI);
        hindleg_right2.xRot = 0.4363323129985824F + (animation * 8F) - flap * 0.05F + flap * 0.075F/ (180F / (float) Math.PI);
        hindleg_left3.xRot = -1.0471975511965976F + (animation2 * 4F) + flap * 0.05F - flap * 0.075F/ (180F / (float) Math.PI);
        hindleg_right3.xRot = -1.0471975511965976F + (animation * 4F) + flap * 0.05F - flap * 0.075F/ (180F / (float) Math.PI);
        foot_left1.xRot = 0.4886921905584123F - (animation2 * 2F) - flap * 0.05F - flap * 0.075F/ (180F / (float) Math.PI);
        foot_right1.xRot = 0.4886921905584123F - (animation * 2F) - flap * 0.05F - flap * 0.075F/ (180F / (float) Math.PI);
        body_base.xRot = 0F - (animation2 * 3F) - flap * 0.05F;
        head1.xRot = headX + (animation2 * 4F) + flap * 0.1F;
        body_base.zRot = 0F - (animation2 * 2F);
        head1.zRot = 0F + (animation2 * 4F);
        hindleg_left1.zRot = 0F + (animation2 * 2F);
        hindleg_right1.zRot = 0F + (animation * 2F);
        mouth_arm1a.yRot = 0F + smoothedAngle / (180F / (float) Math.PI) * 4F - (!input.flag("Open") ? 0F : flap * 0.3F);
        mouth_arm1a.xRot = 0.08726646259971647F - smoothedAngle / (180F / (float) Math.PI) * 3F - (!input.flag("Open") ? 0F : flap * 0.1F);
        mouth_arm2a.yRot = 0F - smoothedAngle / (180F / (float) Math.PI) * 4F + (!input.flag("Open") ? 0F : flap * 0.3F);
        mouth_arm2a.xRot = 0.08726646259971647F - smoothedAngle / (180F / (float) Math.PI) * 3F - (!input.flag("Open") ? 0F : flap * 0.1F);
        mouth_arm3a.yRot = 0F + smoothedAngle / (180F / (float) Math.PI) * 4F - (!input.flag("Open") ? 0F : flap * 0.3F);
        mouth_arm3a.xRot = -0.08726646259971647F + smoothedAngle / (180F / (float) Math.PI) * 3F - (!input.flag("Open") ? 0F : flap * 0.1F);
        mouth_arm4a.yRot = 0F - smoothedAngle / (180F / (float) Math.PI) * 4F + (!input.flag("Open") ? 0F : flap * 0.3F);
        mouth_arm4a.xRot = -0.08726646259971647F + smoothedAngle / (180F / (float) Math.PI) * 3F - (!input.flag("Open") ? 0F : flap * 0.1F);
        mouth_arm1c.yRot = - 0.5462880558742251F + smoothedAngle / (180F / (float) Math.PI) * 3F - (!input.flag("Open") ? 0F : flap * 0.5F);
        mouth_arm2c.yRot = 0.5462880558742251F - smoothedAngle / (180F / (float) Math.PI) * 3F + (!input.flag("Open") ? 0F : flap * 0.5F);
        mouth_arm3c.yRot = -0.5462880558742251F + smoothedAngle / (180F / (float) Math.PI) * 3F - (!input.flag("Open") ? 0F : flap * 0.5F);
        mouth_arm4c.yRot = 0.5462880558742251F - smoothedAngle / (180F / (float) Math.PI) * 3F + (!input.flag("Open") ? 0F : flap * 0.5F);
        tail2.xRot = 0.5009094953223726F - Mth.sin((animation) * 0.5009094953223726F) * 1F - 1F / 9 * input.value("Tongue", 0F) * 0.5F;
        tail3.xRot = 0.7740535232594852F - Mth.sin((animation) * 0.7740535232594852F) * 1F - 1F / 9 * input.value("Tongue", 0F)* 0.5F;
        tail4.xRot = 0.8651597102135892F - Mth.sin((animation) * 0.8651597102135892F) * 1F - 1F / 9 * input.value("Tongue", 0F);
        tail5.xRot = 0.8651597102135892F - Mth.sin((animation) * 0.8651597102135892F) * 1F - 1F / 9 * input.value("Tongue", 0F);
        tail6.xRot = 0.8196066167365371F - Mth.sin((animation) *  0.8196066167365371F) * 1F - 1F / 9 * input.value("Tongue", 0F) * 0.75F;
    }
}

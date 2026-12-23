package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class EmberlingShamanMotion extends ModelMotion {
    private final ModelPart arm_left1;
    private final ModelPart gillthingy_right_upper2;
    private final ModelPart gillthingy_left_lower1;
    private final ModelPart gillthingy_right_lower1;
    private final ModelPart gillthingy_left_upper2;
    private final ModelPart gillthingy_left_upper1;
    private final ModelPart body_base;
    private final ModelPart gillthingy_left_lower2;
    private final ModelPart jaw_lower;
    private final ModelPart arm_left2;
    private final ModelPart hindleg_left2;
    private final ModelPart hindleg_left1;
    private final ModelPart hindleg_right2;
    private final ModelPart gillthingy_right_lower2;
    private final ModelPart hindleg_right1;
    private final ModelPart gillthingy_right_upper1;
    private final ModelPart body3;
    private final ModelPart head_main;
    private final ModelPart arm_right1;

    EmberlingShamanMotion(ModelPart tree) {
        super(tree);
        arm_left1 = tree.getChild("base_rotation").getChild("body_base").getChild("arm_left1");
        gillthingy_right_upper2 = tree.getChild("base_rotation").getChild("body_base").getChild("neckpiece").getChild("head_main").getChild("gillthingy_right_upper1").getChild("gillthingy_right_upper2");
        gillthingy_left_lower1 = tree.getChild("base_rotation").getChild("body_base").getChild("neckpiece").getChild("head_main").getChild("gillthingy_left_lower1");
        gillthingy_right_lower1 = tree.getChild("base_rotation").getChild("body_base").getChild("neckpiece").getChild("head_main").getChild("gillthingy_right_lower1");
        gillthingy_left_upper2 = tree.getChild("base_rotation").getChild("body_base").getChild("neckpiece").getChild("head_main").getChild("gillthingy_left_upper1").getChild("gillthingy_left_upper2");
        gillthingy_left_upper1 = tree.getChild("base_rotation").getChild("body_base").getChild("neckpiece").getChild("head_main").getChild("gillthingy_left_upper1");
        body_base = tree.getChild("base_rotation").getChild("body_base");
        gillthingy_left_lower2 = gillthingy_left_lower1.getChild("gillthingy_left_lower2");
        jaw_lower = tree.getChild("base_rotation").getChild("body_base").getChild("neckpiece").getChild("head_main").getChild("jaw_connection").getChild("jaw_lower");
        arm_left2 = arm_left1.getChild("arm_left2");
        hindleg_left2 = tree.getChild("base_rotation").getChild("body_base").getChild("body2").getChild("body3").getChild("hindleg_left1").getChild("hindleg_left2");
        hindleg_left1 = tree.getChild("base_rotation").getChild("body_base").getChild("body2").getChild("body3").getChild("hindleg_left1");
        hindleg_right2 = tree.getChild("base_rotation").getChild("body_base").getChild("body2").getChild("body3").getChild("hindleg_right1").getChild("hindleg_right2");
        gillthingy_right_lower2 = gillthingy_right_lower1.getChild("gillthingy_right_lower2");
        hindleg_right1 = tree.getChild("base_rotation").getChild("body_base").getChild("body2").getChild("body3").getChild("hindleg_right1");
        gillthingy_right_upper1 = tree.getChild("base_rotation").getChild("body_base").getChild("neckpiece").getChild("head_main").getChild("gillthingy_right_upper1");
        body3 = tree.getChild("base_rotation").getChild("body_base").getChild("body2").getChild("body3");
        head_main = tree.getChild("base_rotation").getChild("body_base").getChild("neckpiece").getChild("head_main");
        arm_right1 = body_base.getChild("arm_right1");
    }

    @Override
    protected void animate(MotionInput input) {
        living(input);
        float rotationYaw = input.yaw();
        float rotationPitch = input.pitch();
        float heady = Mth.sin((rotationYaw / (180F / (float) Math.PI)) * 0.5F);
        float headx = Mth.sin((rotationPitch / (180F / (float) Math.PI)) * 0.5F);
        head_main.yRot = heady;
        head_main.xRot = 0.18203784098300857F + headx + input.value("HeadOffset", 0F);
    }

    private void living(MotionInput input) {
        float limbSwing = input.swing();
        float limbSwingAngle = input.speed();
        float animation = Mth.sin(limbSwing * 0.6F) * limbSwingAngle * 0.5F;
        float flap = Mth.sin((input.age()) * 0.2F) * 0.8F;
        hindleg_left1.xRot = 0.5009094953223726F + animation * 2F;
        hindleg_right1.xRot = 0.5009094953223726F - animation * 2F;
        hindleg_left2.xRot = 0.31869712141416456F;
        hindleg_right2.xRot = 0.31869712141416456F;
        arm_right1.xRot = -0.4553564018453205F - animation;
        arm_right1.yRot = -0.136659280431156F - animation * 2F;
        arm_right1.zRot = 1.3658946726107624F + input.value("Angle", 0F);
        arm_left1.xRot = 0.36425021489121656F - animation * 2F;
        arm_left2.xRot = -1.1383037381507017F + animation;
        arm_left1.yRot = -0.27314402793711257F + animation;
        arm_left1.zRot = -0.22759093446006054F - input.value("Angle", 0F);
        body_base.xRot = -0.18203784098300857F - animation * 0.5F + flap * 0.025F - input.value("Angle", 0F) * 0.125F;
        body3.xRot = -0.22759093446006054F + animation * 0.5F - flap * 0.05F + input.value("Angle", 0F) * 0.125F;
        jaw_lower.xRot = 0.40980330836826856F + flap * 0.5F;
        gillthingy_left_upper1.yRot = 0.5918411493512771F - flap * 0.125F;
        gillthingy_left_upper2.yRot = 0.22759093446006054F - flap * 0.25F;
        gillthingy_right_upper1.yRot = -0.5918411493512771F + flap * 0.125F;
        gillthingy_right_upper2.yRot = -0.22759093446006054F + flap * 0.25F;
        gillthingy_left_lower1.yRot = 0.8651597102135892F - flap * 0.125F;
        gillthingy_left_lower2.yRot = 0.31869712141416456F - flap * 0.25F;
        gillthingy_right_lower1.yRot = -0.8651597102135892F + flap * 0.125F;
        gillthingy_right_lower2.yRot = -0.31869712141416456F + flap * 0.25F;
    }
}

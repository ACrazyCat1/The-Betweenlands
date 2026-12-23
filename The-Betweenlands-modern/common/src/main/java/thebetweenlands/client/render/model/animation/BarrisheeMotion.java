package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class BarrisheeMotion extends ModelMotion {
    private final ModelPart finger_left_mid_1;
    private final ModelPart finger_right_mid_2;
    private final ModelPart shoulder_right;
    private final ModelPart finger_right_outer_1;
    private final ModelPart finger_left_outer_2;
    private final ModelPart finger_left_mid_2;
    private final ModelPart jaw1;
    private final ModelPart finger_left_inner_2;
    private final ModelPart arm_left_2;
    private final ModelPart jaw_back;
    private final ModelPart cog1_1;
    private final ModelPart finger_left_outer;
    private final ModelPart finger_right_inner;
    private final ModelPart belly_1;
    private final ModelPart hand_right_1;
    private final ModelPart finger_right_inner_2;
    private final ModelPart finger_right_mid_1;
    private final ModelPart neck;
    private final ModelPart base_rotation_bit;
    private final ModelPart head_main;
    private final ModelPart shoulder_left;
    private final ModelPart finger_left_outer_1;
    private final ModelPart arm_right_2;
    private final ModelPart finger_right_outer_2;
    private final ModelPart finger_right_inner_1;
    private final ModelPart finger_left_mid;
    private final ModelPart cogbeam;
    private final ModelPart finger_right_mid;
    private final ModelPart finger_right_outer;
    private final ModelPart finger_left_inner;
    private final ModelPart finger_left_inner_1;
    private final ModelPart hand_left_1;

    BarrisheeMotion(ModelPart tree) {
        super(tree);
        finger_left_mid_1 = tree.getChild("base_rotation_bit").getChild("chest_left").getChild("shoulder_left").getChild("arm_left_1").getChild("arm_left_2").getChild("hand_left_1").getChild("finger_left_mid").getChild("finger_left_mid_1");
        finger_right_mid_2 = tree.getChild("base_rotation_bit").getChild("chest_right").getChild("shoulder_right").getChild("arm_right_1").getChild("arm_right_2").getChild("hand_right_1").getChild("finger_right_mid").getChild("finger_right_mid_1").getChild("finger_right_mid_2");
        shoulder_right = tree.getChild("base_rotation_bit").getChild("chest_right").getChild("shoulder_right");
        finger_right_outer_1 = tree.getChild("base_rotation_bit").getChild("chest_right").getChild("shoulder_right").getChild("arm_right_1").getChild("arm_right_2").getChild("hand_right_1").getChild("finger_right_outer").getChild("finger_right_outer_1");
        finger_left_outer_2 = tree.getChild("base_rotation_bit").getChild("chest_left").getChild("shoulder_left").getChild("arm_left_1").getChild("arm_left_2").getChild("hand_left_1").getChild("finger_left_outer").getChild("finger_left_outer_1").getChild("finger_left_outer_2");
        finger_left_mid_2 = finger_left_mid_1.getChild("finger_left_mid_2");
        jaw1 = tree.getChild("base_rotation_bit").getChild("neck").getChild("head_main").getChild("jaw_back").getChild("jaw1");
        finger_left_inner_2 = tree.getChild("base_rotation_bit").getChild("chest_left").getChild("shoulder_left").getChild("arm_left_1").getChild("arm_left_2").getChild("hand_left_1").getChild("finger_left_inner").getChild("finger_left_inner_1").getChild("finger_left_inner_2");
        arm_left_2 = tree.getChild("base_rotation_bit").getChild("chest_left").getChild("shoulder_left").getChild("arm_left_1").getChild("arm_left_2");
        jaw_back = tree.getChild("base_rotation_bit").getChild("neck").getChild("head_main").getChild("jaw_back");
        cog1_1 = tree.getChild("base_rotation_bit").getChild("belly_1").getChild("cog1_1");
        finger_left_outer = tree.getChild("base_rotation_bit").getChild("chest_left").getChild("shoulder_left").getChild("arm_left_1").getChild("arm_left_2").getChild("hand_left_1").getChild("finger_left_outer");
        finger_right_inner = tree.getChild("base_rotation_bit").getChild("chest_right").getChild("shoulder_right").getChild("arm_right_1").getChild("arm_right_2").getChild("hand_right_1").getChild("finger_right_inner");
        belly_1 = tree.getChild("base_rotation_bit").getChild("belly_1");
        hand_right_1 = tree.getChild("base_rotation_bit").getChild("chest_right").getChild("shoulder_right").getChild("arm_right_1").getChild("arm_right_2").getChild("hand_right_1");
        finger_right_inner_2 = tree.getChild("base_rotation_bit").getChild("chest_right").getChild("shoulder_right").getChild("arm_right_1").getChild("arm_right_2").getChild("hand_right_1").getChild("finger_right_inner").getChild("finger_right_inner_1").getChild("finger_right_inner_2");
        finger_right_mid_1 = tree.getChild("base_rotation_bit").getChild("chest_right").getChild("shoulder_right").getChild("arm_right_1").getChild("arm_right_2").getChild("hand_right_1").getChild("finger_right_mid").getChild("finger_right_mid_1");
        neck = tree.getChild("base_rotation_bit").getChild("neck");
        base_rotation_bit = tree.getChild("base_rotation_bit");
        head_main = neck.getChild("head_main");
        shoulder_left = tree.getChild("base_rotation_bit").getChild("chest_left").getChild("shoulder_left");
        finger_left_outer_1 = finger_left_outer.getChild("finger_left_outer_1");
        arm_right_2 = tree.getChild("base_rotation_bit").getChild("chest_right").getChild("shoulder_right").getChild("arm_right_1").getChild("arm_right_2");
        finger_right_outer_2 = finger_right_outer_1.getChild("finger_right_outer_2");
        finger_right_inner_1 = finger_right_inner.getChild("finger_right_inner_1");
        finger_left_mid = tree.getChild("base_rotation_bit").getChild("chest_left").getChild("shoulder_left").getChild("arm_left_1").getChild("arm_left_2").getChild("hand_left_1").getChild("finger_left_mid");
        cogbeam = tree.getChild("base_rotation_bit").getChild("belly_1").getChild("belly_2").getChild("cogbeam");
        finger_right_mid = hand_right_1.getChild("finger_right_mid");
        finger_right_outer = hand_right_1.getChild("finger_right_outer");
        finger_left_inner = tree.getChild("base_rotation_bit").getChild("chest_left").getChild("shoulder_left").getChild("arm_left_1").getChild("arm_left_2").getChild("hand_left_1").getChild("finger_left_inner");
        finger_left_inner_1 = finger_left_inner.getChild("finger_left_inner_1");
        hand_left_1 = arm_left_2.getChild("hand_left_1");
    }

    @Override
    protected void animate(MotionInput input) {
        float limbSwing = input.swing();
        float limbSwingAngle = input.speed();
        float partialRenderTicks = input.partial();
        float animation = limbSwing * 0.1F;
        float animation2 = Mth.sin((limbSwing) * 0.5F) * 0.4F * limbSwingAngle * 2.5F;
        float animation3 = Mth.sin((limbSwing) * 0.5F) * 0.4F * limbSwingAngle * 0.15707963267948966F* 0.5F;
        float standingAngle = input.value("Standing", 0F);
        float flap = Mth.sin((input.age()) * 0.6F) * 0.8F;
        float flap2 = Mth.sin((input.age()) * 0.3F) * 0.8F;
        cog1_1.zRot = 0F + animation;
        cog1_1.xRot = 0 + animation3;
        if ((input.value("Standing", 0F) > 0)) {
            base_rotation_bit.xRot = convertDegtoRad(-65F) + (convertDegtoRad(65F) * standingAngle);
            neck.xRot = convertDegtoRad(60F) - (convertDegtoRad(60F) * standingAngle);
            head_main.xRot = convertDegtoRad(5F) - (convertDegtoRad(5F) * standingAngle);
            belly_1.xRot = convertDegtoRad(30F) - (convertDegtoRad(70F) * standingAngle);
        }
        if (input.flag("Screaming") && input.value("ScreamTicks", 0F) >= 20 && input.value("ScreamTicks", 0F) <= 30) {
            float fudge = input.value("ScreamTicks", 0F) - 20 + partialRenderTicks;
            base_rotation_bit.xRot = convertDegtoRad(0F) - (convertDegtoRad(10F) * fudge * 0.1F);
            belly_1.xRot = convertDegtoRad(-40F) + (convertDegtoRad(10F) * fudge * 0.1F);
            neck.xRot = convertDegtoRad(0F) - (convertDegtoRad(45F) * fudge * 0.1F);
            head_main.xRot = convertDegtoRad(0F) + (convertDegtoRad(25F) * fudge * 0.1F);
            jaw_back.xRot = convertDegtoRad(0F) + (convertDegtoRad(10F) * fudge * 0.1F);
            jaw1.xRot = convertDegtoRad(20F) + (convertDegtoRad(45F) * fudge * 0.1F);
            shoulder_right.xRot = convertDegtoRad(0F) + (convertDegtoRad(30F) * fudge * 0.1F);
            shoulder_right.zRot = convertDegtoRad(-25F) + (convertDegtoRad(-5F) * fudge * 0.1F);
            shoulder_left.xRot = convertDegtoRad(0F) + (convertDegtoRad(30F) * fudge * 0.1F);
            shoulder_left.zRot = convertDegtoRad(25F) + (convertDegtoRad(5F) * fudge * 0.1F);
            hand_right_1.xRot = convertDegtoRad(25F) - (convertDegtoRad(20F) * fudge * 0.1F);
            hand_left_1.xRot = convertDegtoRad(25F) - (convertDegtoRad(20F) * fudge * 0.1F);
        }
        if (input.flag("Screaming") && input.value("ScreamTicks", 0F) > 30 && input.value("ScreamTicks", 0F) < 40) {
            base_rotation_bit.xRot = convertDegtoRad(-10F);
            belly_1.xRot = convertDegtoRad(-30F);
            neck.xRot = convertDegtoRad(-45F);
            jaw_back.xRot = convertDegtoRad(10F);
            jaw1.xRot = convertDegtoRad(65F);
            shoulder_right.xRot = convertDegtoRad(30F);
            shoulder_right.zRot = convertDegtoRad(-30F);
            shoulder_left.xRot = convertDegtoRad(30F);
            shoulder_left.zRot = convertDegtoRad(30F);
            hand_right_1.xRot = convertDegtoRad(5F);
            hand_left_1.xRot = convertDegtoRad(5F);
            head_main.zRot = 0F + animation2 * 0.25F + flap * 0.25F;
        }
        if (input.flag("Screaming") && input.value("ScreamTicks", 0F) >= 40) {
            float fudge = input.value("ScreamTicks", 0F) - 40 + partialRenderTicks;
            base_rotation_bit.xRot = convertDegtoRad(-10F) + (convertDegtoRad(10F) * fudge * 0.1F);
            belly_1.xRot = convertDegtoRad(-30F) - (convertDegtoRad(10F) * fudge * 0.1F);
            neck.xRot = convertDegtoRad(-45F) + (convertDegtoRad(45F) * fudge * 0.1F);
            head_main.xRot = convertDegtoRad(25F) - (convertDegtoRad(25F) * fudge * 0.1F);
            jaw_back.xRot = convertDegtoRad(10F) - (convertDegtoRad(10F) * fudge * 0.1F);
            jaw1.xRot = convertDegtoRad(65F) - (convertDegtoRad(45F) * fudge * 0.1F);
            shoulder_right.xRot = convertDegtoRad(30F) - (convertDegtoRad(30F) * fudge * 0.1F);
            shoulder_right.zRot = convertDegtoRad(-30F) + (convertDegtoRad(5F) * fudge * 0.1F);
            shoulder_left.xRot = convertDegtoRad(30F) - (convertDegtoRad(30F) * fudge * 0.1F);
            shoulder_left.zRot = convertDegtoRad(30F) - (convertDegtoRad(5F) * fudge * 0.1F);
            hand_right_1.xRot = convertDegtoRad(5F) + (convertDegtoRad(20F) * fudge * 0.1F);
            hand_left_1.xRot = convertDegtoRad(5F) + (convertDegtoRad(20F) * fudge * 0.1F);
        }
        if (!input.flag("Ambush") && !input.flag("Screaming") && !input.flag("Slamming") || input.flag("Ambush") && input.value("Standing", 0F) == 1 && !input.flag("Screaming") && !input.flag("Slamming")) {
            cogbeam.xRot = 0F + animation;
            neck.xRot = 0F - flap2 * 0.0625F;
            head_main.xRot = 0F + flap2 * 0.0625F;
            head_main.zRot = 0F + animation2 * 0.25F;
            jaw_back.xRot = 0F + - flap2 * 0.125F;
            jaw1.xRot = convertDegtoRad(20F) - flap2 * 0.0625F;
            shoulder_left.xRot = 0F + animation2 * 0.5F;
            shoulder_right.xRot = 0F - animation2 * 0.5F;
            arm_left_2.xRot = 0F + animation2;
            arm_right_2.xRot = 0F - animation2;
            hand_left_1.xRot = 0.36425021489121656F - shoulder_left.xRot - arm_left_2.xRot - animation2 * 0.5F;
            hand_right_1.xRot = 0.36425021489121656F - shoulder_right.xRot - arm_right_2.xRot + animation2 * 0.5F;
            finger_left_inner.xRot = -0.17453292519943295F + animation2;
            finger_left_inner_1.xRot = 0.7853981633974483F + animation2;
            finger_left_inner_2.xRot = -0.5235987755982988F - animation2;
            finger_left_mid.xRot = -0.17453292519943295F + animation2;
            finger_left_mid_1.xRot = 0.7853981633974483F + animation2;
            finger_left_mid_2.xRot = -0.5235987755982988F - animation2;
            finger_left_outer.xRot = -0.17453292519943295F + animation2;
            finger_left_outer_1.xRot = 0.7853981633974483F + animation2;
            finger_left_outer_2.xRot = -0.5235987755982988F - animation2;
            finger_right_inner.xRot = -0.17453292519943295F - animation2;
            finger_right_inner_1.xRot = 0.7853981633974483F - animation2;
            finger_right_inner_2.xRot = -0.5235987755982988F + animation2;
            finger_right_mid.xRot = -0.17453292519943295F - animation2;
            finger_right_mid_1.xRot = 0.7853981633974483F - animation2;
            finger_right_mid_2.xRot = -0.5235987755982988F + animation2;
            finger_right_outer.xRot = -0.17453292519943295F - animation2;
            finger_right_outer_1.xRot = 0.7853981633974483F - animation2;
            finger_right_outer_2.xRot = -0.5235987755982988F + animation2;
            base_rotation_bit.xRot = 0F - animation2 * 0.125F;
            base_rotation_bit.zRot = 0F - animation2 * 0.125F;
            belly_1.xRot = -0.6457718232379019F + animation2 * 0.125F;
            belly_1.zRot = -0.08726646259971647F + animation2 * 0.125F;
        }
    }
}

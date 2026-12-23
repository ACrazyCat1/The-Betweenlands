package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class CryptCrawlerMotion extends ModelMotion {
    private final ModelPart leg_front_right1_0;
    private final ModelPart tinyurn1_0;
    private final ModelPart leg_front_left2_0;
    private final ModelPart leg_back_right1_0;
    private final ModelPart body_main_0;
    private final ModelPart lowerjaw_0;
    private final ModelPart leg_back_left3_0;
    private final ModelPart tinyurn2_0;
    private final ModelPart leg_back_right3_0;
    private final ModelPart leg_back_right2_0;
    private final ModelPart body_lower_0;
    private final ModelPart leg_front_right3_0;
    private final ModelPart tinyurn3_0;
    private final ModelPart head1_0;
    private final ModelPart tail3_0;
    private final ModelPart tail1_0;
    private final ModelPart tail4_0;
    private final ModelPart leg_front_left3_0;
    private final ModelPart leg_front_right2_0;
    private final ModelPart neck_0;
    private final ModelPart leg_front_left1_0;
    private final ModelPart tail2_0;
    private final ModelPart leg_back_left2_0;
    private final ModelPart leg_back_left1_0;
    private final ModelPart leg_back_right1_1;
    private final ModelPart leg_front_right2_1;
    private final ModelPart body_main_1;
    private final ModelPart leg_front_right1_1;
    private final ModelPart neck_1;
    private final ModelPart body_lower_1;
    private final ModelPart head1_1;
    private final ModelPart tail1_1;
    private final ModelPart leg_front_left2_1;
    private final ModelPart tail4_1;
    private final ModelPart leg_front_left1_1;
    private final ModelPart leg_back_left2_1;
    private final ModelPart lowerjaw_1;
    private final ModelPart leg_front_left3_1;
    private final ModelPart tail3_1;
    private final ModelPart leg_back_right2_1;
    private final ModelPart tail2_1;
    private final ModelPart leg_back_left1_1;
    private final ModelPart leg_back_left3_1;
    private final ModelPart leg_back_right3_1;
    private final ModelPart leg_front_right3_1;

    CryptCrawlerMotion(ModelPart tree) {
        super(tree);
        leg_front_right1_0 = tree.getChild("body_main_0").getChild("leg_front_right1_0");
        tinyurn1_0 = tree.getChild("body_main_0").getChild("body_lower_0").getChild("tinyurn1_0");
        leg_front_left2_0 = tree.getChild("body_main_0").getChild("leg_front_left1_0").getChild("leg_front_left2_0");
        leg_back_right1_0 = tree.getChild("body_main_0").getChild("body_lower_0").getChild("leg_back_right1_0");
        body_main_0 = tree.getChild("body_main_0");
        lowerjaw_0 = tree.getChild("body_main_0").getChild("neck_0").getChild("head1_0").getChild("lowerjaw_0");
        leg_back_left3_0 = tree.getChild("body_main_0").getChild("body_lower_0").getChild("leg_back_left1_0").getChild("leg_back_left2_0").getChild("leg_back_left3_0");
        tinyurn2_0 = tree.getChild("body_main_0").getChild("body_lower_0").getChild("tinyurn2_0");
        leg_back_right3_0 = tree.getChild("body_main_0").getChild("body_lower_0").getChild("leg_back_right1_0").getChild("leg_back_right2_0").getChild("leg_back_right3_0");
        leg_back_right2_0 = leg_back_right1_0.getChild("leg_back_right2_0");
        body_lower_0 = body_main_0.getChild("body_lower_0");
        leg_front_right3_0 = tree.getChild("body_main_0").getChild("leg_front_right1_0").getChild("leg_front_right2_0").getChild("leg_front_right3_0");
        tinyurn3_0 = body_lower_0.getChild("tinyurn3_0");
        head1_0 = tree.getChild("body_main_0").getChild("neck_0").getChild("head1_0");
        tail3_0 = tree.getChild("body_main_0").getChild("body_lower_0").getChild("tail1_0").getChild("tail2_0").getChild("tail3_0");
        tail1_0 = body_lower_0.getChild("tail1_0");
        tail4_0 = tail3_0.getChild("tail4_0");
        leg_front_left3_0 = leg_front_left2_0.getChild("leg_front_left3_0");
        leg_front_right2_0 = leg_front_right1_0.getChild("leg_front_right2_0");
        neck_0 = body_main_0.getChild("neck_0");
        leg_front_left1_0 = body_main_0.getChild("leg_front_left1_0");
        tail2_0 = tail1_0.getChild("tail2_0");
        leg_back_left2_0 = tree.getChild("body_main_0").getChild("body_lower_0").getChild("leg_back_left1_0").getChild("leg_back_left2_0");
        leg_back_left1_0 = body_lower_0.getChild("leg_back_left1_0");
        leg_back_right1_1 = tree.getChild("body_main_1").getChild("body_lower_1").getChild("leg_back_right1_1");
        leg_front_right2_1 = tree.getChild("body_main_1").getChild("leg_front_right1_1").getChild("leg_front_right2_1");
        body_main_1 = tree.getChild("body_main_1");
        leg_front_right1_1 = body_main_1.getChild("leg_front_right1_1");
        neck_1 = body_main_1.getChild("neck_1");
        body_lower_1 = body_main_1.getChild("body_lower_1");
        head1_1 = neck_1.getChild("head1_1");
        tail1_1 = body_lower_1.getChild("tail1_1");
        leg_front_left2_1 = tree.getChild("body_main_1").getChild("leg_front_left1_1").getChild("leg_front_left2_1");
        tail4_1 = tree.getChild("body_main_1").getChild("body_lower_1").getChild("tail1_1").getChild("tail2_1").getChild("tail3_1").getChild("tail4_1");
        leg_front_left1_1 = body_main_1.getChild("leg_front_left1_1");
        leg_back_left2_1 = tree.getChild("body_main_1").getChild("body_lower_1").getChild("leg_back_left1_1").getChild("leg_back_left2_1");
        lowerjaw_1 = head1_1.getChild("lowerjaw_1");
        leg_front_left3_1 = leg_front_left2_1.getChild("leg_front_left3_1");
        tail3_1 = tree.getChild("body_main_1").getChild("body_lower_1").getChild("tail1_1").getChild("tail2_1").getChild("tail3_1");
        leg_back_right2_1 = leg_back_right1_1.getChild("leg_back_right2_1");
        tail2_1 = tail1_1.getChild("tail2_1");
        leg_back_left1_1 = body_lower_1.getChild("leg_back_left1_1");
        leg_back_left3_1 = leg_back_left2_1.getChild("leg_back_left3_1");
        leg_back_right3_1 = leg_back_right2_1.getChild("leg_back_right3_1");
        leg_front_right3_1 = leg_front_right2_1.getChild("leg_front_right3_1");
    }

    @Override
    protected void animate(MotionInput input) {
        living(input);
        float rotationYaw = input.yaw();
        float rotationPitch = input.pitch();
        float heady = Mth.sin((rotationYaw / (180F / (float) Math.PI)) * 0.5F);
        float headx = Mth.sin((rotationPitch / (180F / (float) Math.PI)) * 0.5F);
        if (!input.skin().equals("crypt_crawler_biped")) {
            neck_0.yRot = heady;
        } else {
            neck_1.yRot = heady;
            neck_1.xRot = 0.36425021489121656F + headx;
        }
    }

    private void living(MotionInput input) {
        float limbSwing = input.swing();
        float limbSwingAngle = input.speed();
        if (!input.skin().equals("crypt_crawler_biped")) {
            float animation = Mth.sin((limbSwing * 1.1F + 2) * 0.5F) * 0.3F * limbSwingAngle * 0.3F;
            float animation2 = Mth.sin((limbSwing * 1.1F) * 0.5F) * 0.3F * limbSwingAngle * 0.3F;
            float animation3 = Mth.sin((limbSwing * 1.1F + 4) * 0.5F) * 0.3F * limbSwingAngle * 0.3F;
            float flap = Mth.sin((input.age()) * 0.3F) * 0.8F;
            float standingAngle = input.value("Standing", 0F);
            tail1_0.xRot = -0.40980330836826856F + (standingAngle * 0.75F)- animation * 1F;
            tail2_0.xRot = -0.22759093446006054F + (standingAngle * 0.75F)- animation * 3F;
            tail3_0.xRot = -0.22759093446006054F + (standingAngle * 0.75F)- animation * 4F;
            tail4_0.xRot = 0.22759093446006054F + (standingAngle * 0.75F)- animation * 5F;
            tinyurn1_0.xRot = 0.136659280431156F + (standingAngle);
            tinyurn2_0.xRot = 0.136659280431156F + (standingAngle);
            tinyurn3_0.xRot = 0.136659280431156F + (standingAngle);
            if (input.value("Standing", 0F) < 0.01f) {
                leg_front_right1_0.xRot = 0.27314402793711257F + (animation2 * 8F) + flap * 0.05F;
                leg_front_right2_0.xRot = -0.5918411493512771F + (animation2 * 6F) - flap * 0.025F;
                leg_front_right3_0.xRot = 0.5918411493512771F -(standingAngle*1.25F) -0.17453292519943295F - animation2 * 18F + flap * 0.05F;
                leg_front_left1_0.xRot = 0.27314402793711257F + (animation * 8F) + flap * 0.05F;
                leg_front_left2_0.xRot = -0.5918411493512771F + (animation * 6F) - flap * 0.025F;
                leg_front_left3_0.xRot = 0.5918411493512771F -(standingAngle * 1.25F) -0.17453292519943295F - (animation * 18F) + flap * 0.05F;
                leg_back_right1_0.xRot = 0.27314402793711257F -(standingAngle * 0.75F) -0.1F - (animation2 * 6F) - flap * 0.05F;
                leg_back_left1_0.xRot = 0.27314402793711257F -(standingAngle * 0.75F) -0.1F - (animation3 * 6F) - flap * 0.05F;
                leg_back_right1_0.yRot = 0.18203784098300857F - (standingAngle * 0.0625F);
                leg_back_left1_0.yRot = -0.18203784098300857F + (standingAngle * 0.0625F);
                leg_back_right2_0.xRot = standingAngle -0.7740535232594852F + (leg_back_right1_0.xRot + animation2) + flap * 0.1F;
                leg_back_left2_0.xRot = standingAngle -0.7740535232594852F + (leg_back_left1_0.xRot + animation3) + flap * 0.1F;
                leg_back_right3_0.xRot = 0.8651597102135892F -(standingAngle * 0.5F) - (leg_back_right1_0.xRot * 1.25F) - flap * 0.05F;
                leg_back_left3_0.xRot = 0.8651597102135892F -(standingAngle * 0.5F) - (leg_back_left1_0.xRot * 1.25F) - flap * 0.05F;
                body_main_0.xRot = 0.091106186954104F - standingAngle - (animation2 * 3F) - flap * 0.025F;
                body_main_0.zRot = 0F - animation2 * 1.5F;
                body_lower_0.xRot = -0.22759093446006054F + standingAngle + (animation2 * 2F) + flap * 0.05F;
                neck_0.xRot = 0.27314402793711257F -(standingAngle * 0.5F) -0.17453292519943295F + (animation2 * 2.9F) + flap * 0.025F;
                head1_0.xRot = -(standingAngle * 0.5F) + 0.17453292519943295F;
                head1_0.zRot = -(standingAngle * 0.1F * flap * 6F);
                body_main_0.y = 12.0f;
            } else {
                leg_front_right1_0.xRot = 0.27314402793711257F + (standingAngle * 0.5F * flap) + animation2 * 6F;
                leg_front_left1_0.xRot = 0.27314402793711257F + (standingAngle * 0.5F * flap) + animation * 6F;
                leg_front_right2_0.xRot = -0.5918411493512771F + animation2 * 5F;
                leg_front_left2_0.xRot = -0.5918411493512771F + animation * 5F;
                leg_front_right3_0.xRot = 0.5918411493512771F + (standingAngle * 1.25F) -0.17453292519943295F - animation2 * 12F;
                leg_front_left3_0.xRot = 0.5918411493512771F + (standingAngle * 1.25F) -0.17453292519943295F - animation * 12F;
                leg_back_right1_0.xRot = 0.27314402793711257F + (standingAngle * 0.5F) - animation2 * 5F;
                leg_back_left1_0.xRot =  0.27314402793711257F + (standingAngle * 0.5F) - animation3 * 5F;
                leg_back_right1_0.yRot = 0.18203784098300857F - (standingAngle * 0.1625F);
                leg_back_left1_0.yRot = -0.18203784098300857F + (standingAngle * 0.1625F);
                leg_back_right2_0.xRot = -0.7740535232594852F + (standingAngle * 1.25F) + (leg_back_right1_0.xRot + animation2);
                leg_back_left2_0.xRot = -0.7740535232594852F + (standingAngle * 1.25F) + (leg_back_left1_0.xRot + animation3);
                leg_back_right3_0.xRot = 0.8651597102135892F +(standingAngle * 0.125F) - leg_back_right1_0.xRot * 1.25F;
                leg_back_left3_0.xRot = 0.8651597102135892F +(standingAngle * 0.125F) - leg_back_left1_0.xRot * 1.25F;
                body_main_0.xRot = 0.091106186954104F - (standingAngle) - animation2 * 2F;
                body_lower_0.xRot = -0.22759093446006054F - (standingAngle * 0.5F) + animation2 * 2F;
                neck_0.xRot = 0.27314402793711257F + (standingAngle * 0.25F) -0.17453292519943295F + animation2 * 2.9F;
                head1_0.xRot = 0.17453292519943295F + (standingAngle * 0.5F);
                body_main_0.zRot = 0F - animation2 * 1.5F * (1 - standingAngle);
                body_main_0.y = 12.0f - standingAngle * 5.8f;
            }
            if (!input.grounded()) {
                lowerjaw_0.xRot = -0.091106186954104F;
            } else {
                if (standingAngle > 0) {
                    lowerjaw_0.xRot = 0.091106186954104F + flap * 0.5F;
                } else {
                    lowerjaw_0.xRot = -0.091106186954104F + flap * 0.3F;
                }
            }
        } else {
            float animation = Mth.sin(limbSwing * 0.4F) * limbSwingAngle * 0.2F;
            float flap = Mth.sin((input.age()) * 0.3F) * 0.8F;
            tail1_1.xRot = 0.36425021489121656F - animation * 0.25F;
            tail2_1.xRot = 0.22759093446006054F - animation * 0.5F;
            tail3_1.xRot = 0.22759093446006054F - animation * 0.75F;
            tail4_1.xRot = 0.22759093446006054F - animation * 1F;
            if (!input.flag("Blocking")) {
                leg_front_right1_1.xRot = 0.9105382707654417F - 1F + animation * 2F;
                leg_front_left1_1.xRot = 0.9105382707654417F - 1F - animation * 2F;
                leg_front_right1_1.zRot = -0.091106186954104F + 0.25F;
                leg_front_left1_1.zRot = 0.091106186954104F - 0.25F;
                leg_front_right1_1.yRot = -0.31869712141416456F;
                leg_front_left1_1.yRot = 0.31869712141416456F;
                leg_front_right2_1.xRot = -0.27314402793711257F;
                leg_front_left2_1.xRot = -0.27314402793711257F;
                leg_front_right3_1.xRot = 1.1838568316277536F;
                leg_front_left3_1.xRot = 1.1838568316277536F;
                leg_front_left3_1.zRot = 0.0F;
            } else {
                leg_front_right1_1.xRot = 0.9105382707654417F - 1F;
                leg_front_left1_1.xRot = 0.9105382707654417F - 1F - (animation - flap * 0.025F);
                leg_front_right1_1.zRot = -0.091106186954104F + 0.25F;
                leg_front_left1_1.zRot = 0.091106186954104F - 0.25F;
                leg_front_right1_1.yRot = -0.31869712141416456F;
                leg_front_left1_1.yRot = 0.6F;
                leg_front_right2_1.xRot = -0.27314402793711257F;
                leg_front_left2_1.xRot = -0.27314402793711257F;
                leg_front_right3_1.xRot = 1.1838568316277536F;
                leg_front_left3_1.xRot = 1.6F;
                leg_front_left3_1.zRot = 0.8F;
            }
            leg_back_right1_1.xRot = 1.6390387005478748F + animation * 5F - flap * 0.05F;
            leg_back_left1_1.xRot =  1.6390387005478748F  - animation * 5F - flap * 0.05F;
            leg_back_right1_1.yRot = -0.045553093477052F;
            leg_back_left1_1.yRot = -0.045553093477052F;
            leg_back_right2_1.xRot = -1.0927506446736497F - animation * 5F + flap * 0.05F;
            leg_back_left2_1.xRot = -1.0927506446736497F + animation * 5F + flap * 0.05F;
            leg_back_right3_1.xRot = 0.7740535232594852F + animation * 5F - flap * 0.05F;
            leg_back_left3_1.xRot = 0.7740535232594852F - animation * 5F - flap * 0.05F;
            body_main_1.xRot = -0.7740535232594852F - animation - flap * 0.025F;
            body_lower_1.xRot = -0.40980330836826856F + animation + flap * 0.05F;
            head1_1.xRot = 0.5462880558742251F;
            if (!input.grounded()) {
                lowerjaw_1.xRot = -0.091106186954104F;
            }
            else {
                lowerjaw_1.xRot = 0.091106186954104F + flap * 0.5F;
            }
            boolean leftHand = input.flag("LeftHand");
            ModelPart modelrenderer = leftHand ? leg_front_left1_1 : leg_front_right1_1;
            if (input.attack() > 0.0F) {
                float f1 = input.attack();
                body_main_1.yRot = Mth.sin(Mth.sqrt(f1) * ((float) Math.PI * 2F)) * 0.5F;
                if (leftHand) {
                    body_main_1.yRot *= -1.0F;
                }
                f1 = 1.0F - input.attack();
                f1 = f1 * f1;
                f1 = f1 * f1;
                f1 = 1.0F - f1;
                float f2 = Mth.sin(f1 * (float) Math.PI);
                float f3 = Mth.sin(input.attack() * (float) Math.PI) * -(head1_1.xRot + 0.7F) * 0.75F;
                modelrenderer.xRot = (float) ((double) modelrenderer.xRot - ((double) f2 * 0.8D + (double) f3));
                modelrenderer.yRot += body_main_1.yRot;
                modelrenderer.zRot += Mth.sin(input.attack() * (float) Math.PI) * -0.4F;
            }
        }
    }
}

package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;

final class GiantToadMotion extends ModelMotion {
    private final ModelPart leg_back_right2;
    private final ModelPart eyebrow_left2;
    private final ModelPart beardthing_right3;
    private final ModelPart leg_back_right1;
    private final ModelPart snout2;
    private final ModelPart foot_front_left1;
    private final ModelPart beardthing_left2;
    private final ModelPart foot_back_left1;
    private final ModelPart eyebrow_left3;
    private final ModelPart beardthing_left1;
    private final ModelPart leg_back_left1;
    private final ModelPart head_base;
    private final ModelPart leg_front_left2;
    private final ModelPart leg_front_right2;
    private final ModelPart leg_back_left2;
    private final ModelPart foot_back_right1;
    private final ModelPart body_base;
    private final ModelPart eyebrow_left1;
    private final ModelPart leg_front_left1;
    private final ModelPart foot_front_right1;
    private final ModelPart beardthing_right2;
    private final ModelPart eyebrow_right3;
    private final ModelPart eyebrow_right2;
    private final ModelPart beardthing_left3;
    private final ModelPart beardthing_right1;
    private final ModelPart eyebrow_right1;
    private final ModelPart leg_front_right1;

    GiantToadMotion(ModelPart tree) {
        super(tree);
        leg_back_right2 = tree.getChild("body_base").getChild("leg_back_right1").getChild("leg_back_right2");
        eyebrow_left2 = tree.getChild("body_base").getChild("tubbyneck").getChild("head_base").getChild("eyebrow_left1").getChild("eyebrow_left2");
        beardthing_right3 = tree.getChild("body_base").getChild("tubbyneck").getChild("head_base").getChild("lower_jaw").getChild("beardthing_right3");
        leg_back_right1 = tree.getChild("body_base").getChild("leg_back_right1");
        snout2 = tree.getChild("body_base").getChild("tubbyneck").getChild("head_base").getChild("snout1").getChild("snout2");
        foot_front_left1 = tree.getChild("body_base").getChild("leg_front_left1").getChild("leg_front_left2").getChild("foot_front_left1");
        beardthing_left2 = tree.getChild("body_base").getChild("tubbyneck").getChild("head_base").getChild("beardthing_left1").getChild("beardthing_left2");
        foot_back_left1 = tree.getChild("body_base").getChild("leg_back_left1").getChild("leg_back_left2").getChild("foot_back_left1");
        eyebrow_left3 = tree.getChild("body_base").getChild("tubbyneck").getChild("head_base").getChild("eyebrow_left1").getChild("eyebrow_left3");
        beardthing_left1 = tree.getChild("body_base").getChild("tubbyneck").getChild("head_base").getChild("beardthing_left1");
        leg_back_left1 = tree.getChild("body_base").getChild("leg_back_left1");
        head_base = tree.getChild("body_base").getChild("tubbyneck").getChild("head_base");
        leg_front_left2 = tree.getChild("body_base").getChild("leg_front_left1").getChild("leg_front_left2");
        leg_front_right2 = tree.getChild("body_base").getChild("leg_front_right1").getChild("leg_front_right2");
        leg_back_left2 = leg_back_left1.getChild("leg_back_left2");
        foot_back_right1 = leg_back_right2.getChild("foot_back_right1");
        body_base = tree.getChild("body_base");
        eyebrow_left1 = head_base.getChild("eyebrow_left1");
        leg_front_left1 = body_base.getChild("leg_front_left1");
        foot_front_right1 = leg_front_right2.getChild("foot_front_right1");
        beardthing_right2 = tree.getChild("body_base").getChild("tubbyneck").getChild("head_base").getChild("beardthing_right1").getChild("beardthing_right2");
        eyebrow_right3 = tree.getChild("body_base").getChild("tubbyneck").getChild("head_base").getChild("eyebrow_right1").getChild("eyebrow_right3");
        eyebrow_right2 = tree.getChild("body_base").getChild("tubbyneck").getChild("head_base").getChild("eyebrow_right1").getChild("eyebrow_right2");
        beardthing_left3 = tree.getChild("body_base").getChild("tubbyneck").getChild("head_base").getChild("lower_jaw").getChild("beardthing_left3");
        beardthing_right1 = head_base.getChild("beardthing_right1");
        eyebrow_right1 = head_base.getChild("eyebrow_right1");
        leg_front_right1 = body_base.getChild("leg_front_right1");
    }

    @Override
    protected void animate(MotionInput input) {
        float frame = input.age();
        float leapingProgress = input.leap();
        float swimProgress = input.value("Swim", input.water() ? input.speed() : 0);
        float inWaterProgress = input.value("WaterStance", input.water() ? 1 : 0);
        scale(snout2, 0.998F);
        bob(body_base, 0.07f, 0.1f, false, frame, 1);
        bob(leg_back_left1, 0.07f, -0.1f, false, frame, 1);
        bob(leg_back_right1, 0.07f, -0.1f, false, frame, 1);
        bob(leg_front_left1, 0.07f, -0.1f, false, frame, 1);
        bob(leg_front_right1, 0.07f, -0.1f, false, frame, 1);
        walk(head_base, 0.07f, 0.035f, false, 1, 0, frame, 1);
        walk(beardthing_left1, 0.07f, -0.15f, false, 1.8f, 0, frame, 1);
        walk(beardthing_right1, 0.07f, -0.15f, false, 1.8f, 0, frame, 1);
        walk(beardthing_left2, 0.07f, -0.15f, false, 1.8f, 0, frame, 1);
        walk(beardthing_right2, 0.07f, -0.15f, false, 1.8f, 0, frame, 1);
        walk(beardthing_left3, 0.07f, -0.15f, false, 1.8f, 0, frame, 1);
        walk(beardthing_right3, 0.07f, -0.15f, false, 1.8f, 0, frame, 1);
        walk(eyebrow_left1, 0.07f, 0.1f, false, 1f, 0, frame, 1);
        walk(eyebrow_left3, 0.07f, -0.1f, false, 1f, 0, frame, 1);
        walk(eyebrow_left2, 0.1f, 0.2f, false, 2, 0, frame, 1);
        bob(eyebrow_left1, 0.07f, 0.2f, false, frame, 1);
        walk(eyebrow_right1, 0.07f, 0.1f, false, 1f, 0, frame, 1);
        walk(eyebrow_right3, 0.07f, -0.1f, false, 1f, 0, frame, 1);
        walk(eyebrow_right2, 0.1f, 0.2f, false, 2, 0, frame, 1);
        bob(eyebrow_right1, 0.07f, 0.2f, false, frame, 1);
        bob(body_base, 0.1f, 0.6f * inWaterProgress, false, frame, 1);
        body_base.xRot += 0.25 * inWaterProgress;
        head_base.xRot -= 0.4 * inWaterProgress;
        head_base.z += 2.5F * inWaterProgress;
        leg_back_left1.xRot += 0.8 * inWaterProgress;
        leg_back_right1.xRot += 0.8 * inWaterProgress;
        leg_front_left1.xRot -= 0.6 * inWaterProgress;
        leg_front_right1.xRot -= 0.6 * inWaterProgress;
        leg_front_left2.yRot -= 0.6 * inWaterProgress;
        leg_front_right2.yRot += 0.6 * inWaterProgress;
        if (swimProgress - 0.05F > leapingProgress) {
            body_base.xRot += 0.2 * swimProgress;
            leg_back_left1.yRot += -0.1F * swimProgress;
            leg_back_right1.yRot += 0.1F * swimProgress;
            leg_back_left1.xRot += 1.8 * swimProgress;
            leg_back_right1.xRot += 1.8 * swimProgress;
            leg_back_left1.zRot -= 1.2 * swimProgress;
            leg_back_right1.zRot += 1.2 * swimProgress;
            foot_back_left1.xRot += 2 * swimProgress;
            foot_back_right1.xRot += 2 * swimProgress;
            leg_back_left2.xRot -= 2 * swimProgress;
            leg_back_right2.xRot -= 2 * swimProgress;
            leg_front_left1.xRot += 0.8 * 2 * swimProgress;
            leg_front_left1.zRot += 0.4 * swimProgress;
            leg_front_left2.yRot -= 1.8 * 2 * swimProgress;
            foot_front_left1.xRot += 1 * swimProgress;
            foot_front_left1.yRot += 1.5 * swimProgress;
            foot_front_left1.zRot -= 1.5 * swimProgress;
            leg_front_right1.xRot += 0.8 * 2 * swimProgress;
            leg_front_right1.zRot -= 0.4 * swimProgress;
            leg_front_right2.yRot += 1.8 * 2 * swimProgress;
            foot_front_right1.xRot += 1 * swimProgress;
            foot_front_right1.yRot -= 1.5 * swimProgress;
            foot_front_right1.zRot += 1.5 * swimProgress;
        } else {
            body_base.xRot += 0.2 * leapingProgress;
            leg_back_left1.xRot += 2.3 * leapingProgress;
            leg_back_right1.xRot += 2.3 * leapingProgress;
            leg_back_left1.zRot -= 0.2 * leapingProgress;
            leg_back_right1.zRot += 0.2 * leapingProgress;
            foot_back_left1.xRot += 2 * leapingProgress;
            foot_back_right1.xRot += 2 * leapingProgress;
            leg_back_left2.xRot -= 2 * leapingProgress;
            leg_back_right2.xRot -= 2 * leapingProgress;
            leg_front_left1.xRot -= 0.8 * leapingProgress;
            leg_front_right1.xRot -= 0.8 * leapingProgress;
            leg_front_left2.zRot -= 0.8 * leapingProgress;
            leg_front_right2.zRot += 0.8 * leapingProgress;
        }
    }
}

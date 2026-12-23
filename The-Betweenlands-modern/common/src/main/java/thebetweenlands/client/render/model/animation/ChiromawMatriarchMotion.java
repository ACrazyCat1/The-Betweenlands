package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;

final class ChiromawMatriarchMotion extends ModelMotion {
    private final ModelPart arm_right1b;
    private final ModelPart arm_right1a;
    private final ModelPart tail2;
    private final ModelPart crest_mid1a;
    private final ModelPart tail5;
    private final ModelPart jaw;
    private final ModelPart arm_right1c;
    private final ModelPart body2;
    private final ModelPart body1;
    private final ModelPart crest_left1a;
    private final ModelPart leg_left1b;
    private final ModelPart tail4;
    private final ModelPart arm_left1a;
    private final ModelPart head1;
    private final ModelPart arm_left1b;
    private final ModelPart leg_right1b;
    private final ModelPart tail1;
    private final ModelPart arm_left1c;
    private final ModelPart crest_right1a;
    private final ModelPart tail3;
    private final ModelPart leg_left1a;
    private final ModelPart leg_right1a;
    private final ModelPart[] partsTailAndBum;
    private final ModelPart[] partsTail;

    ChiromawMatriarchMotion(ModelPart tree) {
        super(tree);
        arm_right1b = tree.getChild("body_base").getChild("body1").getChild("body2").getChild("arm_right1a").getChild("arm_right1b");
        arm_right1a = tree.getChild("body_base").getChild("body1").getChild("body2").getChild("arm_right1a");
        tail2 = tree.getChild("body_base").getChild("tail1").getChild("tail2");
        crest_mid1a = tree.getChild("body_base").getChild("body1").getChild("body2").getChild("neck1").getChild("neck2").getChild("head1").getChild("crest_mid1a");
        tail5 = tree.getChild("body_base").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4").getChild("tail5");
        jaw = tree.getChild("body_base").getChild("body1").getChild("body2").getChild("neck1").getChild("neck2").getChild("head1").getChild("head2").getChild("jaw");
        arm_right1c = arm_right1b.getChild("arm_right1c");
        body2 = tree.getChild("body_base").getChild("body1").getChild("body2");
        body1 = tree.getChild("body_base").getChild("body1");
        crest_left1a = tree.getChild("body_base").getChild("body1").getChild("body2").getChild("neck1").getChild("neck2").getChild("head1").getChild("crest_left1a");
        leg_left1b = tree.getChild("body_base").getChild("leg_left1a").getChild("leg_left1b");
        tail4 = tree.getChild("body_base").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4");
        arm_left1a = body2.getChild("arm_left1a");
        head1 = tree.getChild("body_base").getChild("body1").getChild("body2").getChild("neck1").getChild("neck2").getChild("head1");
        arm_left1b = arm_left1a.getChild("arm_left1b");
        leg_right1b = tree.getChild("body_base").getChild("leg_right1a").getChild("leg_right1b");
        tail1 = tree.getChild("body_base").getChild("tail1");
        arm_left1c = arm_left1b.getChild("arm_left1c");
        crest_right1a = head1.getChild("crest_right1a");
        tail3 = tail2.getChild("tail3");
        leg_left1a = tree.getChild("body_base").getChild("leg_left1a");
        leg_right1a = tree.getChild("body_base").getChild("leg_right1a");
        partsTailAndBum = new ModelPart[]{body1, tail1, tail2, tail3, tail4, tail5};
        partsTail = new ModelPart[]{tail1, tail2, tail3, tail4, tail5};
    }

    @Override
    protected void animate(MotionInput input) {
        float globalSpeed = 1F;
        float globalDegree = 0.5F;
        float rippleSpeed = 1F;
        float frame = input.age();
        float flapFrame = input.age();
        beginBlend();
        float landingPercent = input.value("Landing", 0F);
        float nestingPercent = input.value("Nesting", 0F);
        float spinningPercent = input.value("Spinning", 0F);
        float flyingPercent = Math.max(0, 1.0f - landingPercent - nestingPercent - spinningPercent);
        float featherControl = (float) ((Math.sin(0.05 * frame - Math.cos(0.05 * frame))) * 0.5);
        blend(() -> {
            reset();
            jaw.xRot = 0.8651597102135892F;
            head1.xRot = 0.136659280431156F;
            crest_left1a.xRot -= 0.25 * featherControl * Math.cos(0.5 * frame);
            crest_right1a.xRot -= 0.25 * featherControl * Math.cos(0.5 * frame);
            crest_mid1a.xRot -= 0.25 * featherControl * Math.cos(0.5 * frame);
            walk(jaw, rippleSpeed * 0.125f, globalDegree * 0.5f, false, 2.0f, 0f, frame, 1F);
            walk(body2, rippleSpeed * 0.125f, globalDegree * 0.125f, true, 2.0f, 0f, frame, 1F);
            walk(arm_right1c, rippleSpeed * 0.125f, globalDegree * 0.125f, false, 2.0f, 0f, frame, 1F);
            walk(arm_left1c, rippleSpeed * 0.125f, globalDegree * 0.125f, true, 2.0f, 0f, frame, 1F);
            swing(arm_right1c, rippleSpeed * 0.125f, globalDegree * 0.125f, true, 2.0f, 0f, frame, 1F);
            swing(arm_left1c, rippleSpeed * 0.125f, globalDegree * 0.125f, false, 2.0f, 0f, frame, 1F);
            chainSwing(partsTail, rippleSpeed * 0.125f, globalDegree * 0.25f, 2f, frame, 1F);
        }, nestingPercent);
        class FlyingPose {
            public void apply(float globalSpeed, float globalDegree, float rippleSpeed) {
                head1.xRot = -0.398132F;
                if (!input.ridden()) {
                    leg_right1a.xRot = 0.7285004297824331F;
                    leg_left1a.xRot = 0.7285004297824331F;
                    leg_right1b.xRot = 1.367539130330308F;
                    leg_left1b.xRot = 1.367539130330308F;
                }
                flap(arm_right1a, input.value("FlapSpeed", 0.5F), globalDegree * 1.2f, false, 2.0f, 0f, flapFrame, 1F);
                swing(arm_right1b, input.value("FlapSpeed", 0.5F), globalDegree * 1.5f, false, 2.8f, 0.5f, flapFrame, 1F);
                flap(arm_right1c, input.value("FlapSpeed", 0.5F), globalDegree * 2.5f, false, 2.0f, 0f, flapFrame, 1F);
                flap(arm_left1a, input.value("FlapSpeed", 0.5F), globalDegree * 1.2f, true, 2.0f, 0f, flapFrame, 1F);
                swing(arm_left1b, input.value("FlapSpeed", 0.5F), globalDegree * 1.5f, true, 2.8f, -0.5f, flapFrame, 1F);
                flap(arm_left1c, input.value("FlapSpeed", 0.5F), globalDegree * 2.5f, true, 2.0f, 0f, flapFrame, 1F);
                walk(arm_right1b, input.value("FlapSpeed", 0.5F), globalDegree * 1f, true, 1.2f, 0.15f, flapFrame, 1F);
                walk(arm_right1c, input.value("FlapSpeed", 0.5F), globalDegree * 1.2f, false, 1.2f, -0.9f, flapFrame, 1F);
                walk(arm_left1b, input.value("FlapSpeed", 0.5F), globalDegree * 1f, true, 1.2f, 0.15f, flapFrame, 1F);
                walk(arm_left1c, input.value("FlapSpeed", 0.5F), globalDegree * 1.2f, false, 1.2f, -0.9f, flapFrame, 1F);
                chainWave(partsTailAndBum, rippleSpeed * 0.5f, globalDegree * 0.25f, 2f, frame, 1F);
                swing(head1, rippleSpeed * 0.5f, globalDegree * 0.25f, false, 2.0f, 0f, frame, 1F);
                walk(head1, rippleSpeed * 0.5f, globalDegree * 0.25f, true, 2.0f, 0f, frame, 1F);
                walk(jaw, rippleSpeed * 0.5f, globalDegree * 1f, true, 2.0f, 0f, frame, 1F);
            }
        }
        class SpinningPose {
            public void apply(float globalSpeed, float globalDegree, float rippleSpeed) {
                jaw.xRot = 0.8651597102135892F;
                head1.xRot = 0.136659280431156F;
            }
        }
        FlyingPose idlePose = new FlyingPose();
        SpinningPose spinningPose = new SpinningPose();
        blend(() -> {
            reset();
            idlePose.apply(globalSpeed, globalDegree, rippleSpeed);
        }, flyingPercent);
        blend(() -> {
            reset();
            arm_right1a.xRot = 0.3553564018453205F;
            arm_left1a.xRot = 0.3553564018453205F;
            idlePose.apply(1.5f, 0.25f, 0);
        }, landingPercent);
        blend(() -> {
            reset();
            spinningPose.apply(0f, 0f, 0);
        }, spinningPercent);
        finishBlend();
    }
}

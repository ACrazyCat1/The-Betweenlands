package thebetweenlands.client.render.model.animation;

import java.util.Random;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class DreadfulMummyMotion extends ModelMotion {
    private final ModelPart aestheticleg1b;
    private final ModelPart spiderleg3;
    private final ModelPart legleft1;
    private final ModelPart spiderleg1;
    private final ModelPart aestheticleg1;
    private final ModelPart head1;
    private final ModelPart frontLeftArmJoint;
    private final ModelPart tongue3;
    private final ModelPart neck;
    private final ModelPart legright1;
    private final ModelPart armright1;
    private final ModelPart spiderleg2;
    private final ModelPart shoulders;
    private final ModelPart frontRightArmJoint;
    private final ModelPart spiderleg1a;
    private final ModelPart spiderleg3a;
    private final ModelPart aestheticleg2;
    private final ModelPart tongue4;
    private final ModelPart aestheticleg2a;
    private final ModelPart jaw;
    private final ModelPart tongue5;
    private final ModelPart spiderleg2a;
    private final ModelPart body_base;
    private final ModelPart tongue2;
    private final ModelPart tongue1;
    private final ModelPart backLeftLegJoint;
    private final ModelPart armleft1;
    private final ModelPart aestheticleg1a;
    private final ModelPart legright2;
    private final ModelPart armleft2;
    private final ModelPart[] tongue;
    private final ModelPart[] tentacle1;
    private final ModelPart[] tentacle2;

    DreadfulMummyMotion(ModelPart tree) {
        super(tree);
        aestheticleg1b = tree.getChild("shoulders").getChild("aestheticleg1").getChild("aestheticleg1a").getChild("aestheticleg1b");
        spiderleg3 = tree.getChild("shoulders").getChild("backLeftLegJoint").getChild("spiderleg3");
        legleft1 = tree.getChild("shoulders").getChild("body_base").getChild("sexybutt").getChild("legleft1");
        spiderleg1 = tree.getChild("shoulders").getChild("frontLeftArmJoint").getChild("spiderleg1");
        aestheticleg1 = tree.getChild("shoulders").getChild("aestheticleg1");
        head1 = tree.getChild("shoulders").getChild("neck").getChild("head1");
        frontLeftArmJoint = tree.getChild("shoulders").getChild("frontLeftArmJoint");
        tongue3 = tree.getChild("shoulders").getChild("neck").getChild("head1").getChild("tongue1").getChild("tongue2").getChild("tongue3");
        neck = tree.getChild("shoulders").getChild("neck");
        legright1 = tree.getChild("shoulders").getChild("body_base").getChild("sexybutt").getChild("legright1");
        armright1 = tree.getChild("shoulders").getChild("shoulderright").getChild("armright1");
        spiderleg2 = tree.getChild("shoulders").getChild("frontRightArmJoint").getChild("spiderleg2");
        shoulders = tree.getChild("shoulders");
        frontRightArmJoint = shoulders.getChild("frontRightArmJoint");
        spiderleg1a = spiderleg1.getChild("spiderleg1a");
        spiderleg3a = spiderleg3.getChild("spiderleg3a");
        aestheticleg2 = shoulders.getChild("aestheticleg2");
        tongue4 = tongue3.getChild("tongue4");
        aestheticleg2a = aestheticleg2.getChild("aestheticleg2a");
        jaw = tree.getChild("shoulders").getChild("neck").getChild("head1").getChild("head2").getChild("jaw");
        tongue5 = tongue4.getChild("tongue5");
        spiderleg2a = spiderleg2.getChild("spiderleg2a");
        body_base = shoulders.getChild("body_base");
        tongue2 = tree.getChild("shoulders").getChild("neck").getChild("head1").getChild("tongue1").getChild("tongue2");
        tongue1 = head1.getChild("tongue1");
        backLeftLegJoint = shoulders.getChild("backLeftLegJoint");
        armleft1 = tree.getChild("shoulders").getChild("shoulderleft").getChild("armleft1");
        aestheticleg1a = aestheticleg1.getChild("aestheticleg1a");
        legright2 = legright1.getChild("legright2");
        armleft2 = armleft1.getChild("armleft2");
        tongue = new ModelPart[]{tongue1, tongue2, tongue3, tongue4, tongue5};
        tentacle1 = new ModelPart[]{aestheticleg1, aestheticleg1a, aestheticleg1b};
        tentacle2 = new ModelPart[]{aestheticleg2, aestheticleg2a};
    }

    @Override
    protected void animate(MotionInput input) {
        living(input);
        float f = input.swing();
        float f1 = input.speed();
        float f2 = input.age();
        float f3 = input.yaw();
        float f4 = input.pitch();
        float partialTicks = f2 - ((int) input.age());
        float spawningProgress = input.value("Spawn", 1F);
        body_base.xRot -= Math.min((1 - spawningProgress) * 1.5f, 0.7f);
        head1.xRot -= Math.min((1 - spawningProgress) * 2.0f, 1.5f);
        legleft1.xRot += (1 - spawningProgress) * 0.85f;
        legright1.xRot += (1 - spawningProgress) * 0.85f;
        faceTarget(neck, 1, Mth.clamp(Mth.wrapDegrees(f3), -25, 25), Mth.clamp(Mth.wrapDegrees(f4), -35, 35));
        if (input.deathTicks() > 0) {
            double contractAngle = body_base.xRot - body_base.xRot / (input.deathTicks() / 120.0D + 1.0D);
            body_base.xRot -= contractAngle;
            legright1.xRot += contractAngle;
            f1 += Math.cos(input.deathTicks()) / 2.0F * Math.sin(input.deathTicks() / 2.0D);
            if (input.deathTicks() > 60) {
                float progress = (input.deathTicks() - 60) / 40.0F;
                float rotateAngle = progress * (float)Math.PI * 2.0F / 8F;
                shoulders.xRot = rotateAngle;
                body_base.xRot = rotateAngle;
            }
        }
        float speed = 0.3f;
        float degree = 0.65f;
        float height = 0.7f;
        swing(frontLeftArmJoint, speed, degree * 0.5f, false, 0f, 0.3f, f, f1);
        swing(frontRightArmJoint, speed, degree * 0.5f, false, 0f, 0f, f, f1);
        walk(spiderleg1, speed, degree * 0.4f, true, (float) (Math.PI / 2), -0.1f, f, f1);
        walk(spiderleg1a, speed, degree * 0.4f, false, (float) (Math.PI/2), 0, f, f1);
        walk(spiderleg2, speed, degree * 0.4f, false, (float) (Math.PI/2), -0.1f, f, f1);
        walk(spiderleg2a, speed, degree * 0.4f, true, (float) (Math.PI/2), 0, f, f1);
        swing(backLeftLegJoint, speed, degree * 0.5f, false, (float) (Math.PI), 0f, f, f1);
        walk(spiderleg3, speed, degree * 0.4f, true, (float) (Math.PI / 2) + (float) (Math.PI), -0.1f, f, f1);
        walk(spiderleg3a, speed, degree * 0.4f, false, (float) (Math.PI/2) + (float) (Math.PI), 0, f, f1);
        walk(legright1, speed, degree * 0.6f, false, 2, 0.1f, f, f1);
        walk(legright2, speed, degree * 0.6f, false, 0, 0.3f, f, f1);
        bob(shoulders, 2 * speed, height, false, f, f1);
        walk(shoulders, 2 * speed, height * 0.05f, true, (float) (Math.PI), 0, f, f1);
        walk(neck, 2 * speed, height * 0.05f, true, (float) (Math.PI) + 0.5f, 0, f, f1);
        walk(head1, 2 * speed, height * 0.05f, true, (float) (Math.PI) + 1, 0, f, f1);
        walk(jaw, 2 * speed, height * 0.3f, false, (float) (Math.PI) + 1.5f, 0, f, f1);
        chainWave(tongue, 2 * speed, height * 0.2f, -3, f, f1);
        tongue1.xRot -= 0.2 * f1;
        swing(neck, speed, height * 0.2f, true, (float) (Math.PI) + 0.5f, 0, f, f1);
        swing(head1, speed, height * 0.2f, true, (float) (Math.PI) + 1, 0, f, f1);
        chainSwing(tongue, speed, height * 0.2f, -2, f, f1);
        walk(legleft1, 2 * speed, height * 0.3f, false, 0, 0, f, f1);
        walk(armright1, 2 * speed, height * 0.2f, false, (float) (Math.PI) - 1, 0, f, f1);
        walk(armleft1, 2 * speed, height * 0.2f, false, (float) (Math.PI) - 1, 0, f, f1);
        walk(armleft2, 2 * speed, height * 0.2f, false, (float) (Math.PI) - 3f, 0, f, f1);
        chainWave(tentacle1, 2 * speed, height * 0.2f, -3, f, f1);
        chainWave(tentacle2, 2 * speed, height * 0.2f, -2, f, f1);
    }

    private void living(MotionInput input) {
        float frame = input.age();
        chainWave(tentacle1, 0.2f, 0.3f, -2, frame, 1);
        chainWave(tentacle2, 0.3f, 0.3f, -2, frame, 1);
        if (input.flag("Eating")) {
            walk(neck, 0.8f, 0.7f, false, 0, -0.2f, frame, 1);
            walk(head1, 0.8f, 0.7f, true, 0, 0.2f, frame, 1);
            walk(jaw, 0.8f, 0.8f, true, -0.7f, -0.6f, frame, 1);
            walk(tongue1, 0.8f, 0.8f, true, -0.7f, -0.5f, frame, 1);
            swing(neck, 0.4f, 0.3f, false, 0, 0, frame, 1);
            swing(head1, 0.4f, 0.3f, false, 0, 0, frame, 1);
            tongue2.xRot += Math.PI;
            tongue3.xRot += Math.PI;
            tongue4.xRot += Math.PI;
            tongue5.xRot += Math.PI;
            armleft1.xRot -= 1.2;
        } else {
            chainWave(tongue, 0.2f, -0.3f, -3, frame, 1);
            walk(neck, 0.2f, 0.05f, true, 2, 0, frame, 1);
            walk(head1, 0.2f, 0.05f, true, 1, 0, frame, 1);
            if (input.deathTicks() > 0) {
                Random rnd = new Random();
                rnd.setSeed(input.deathTicks());
                double rot = Math.min((input.deathTicks()) / 80.0F, (Math.PI * 2.0F) / 7.0F);
                head1.xRot += rot;
                head1.yRot += rot;
                tongue1.zRot -= rot;
            }
            walk(jaw, 0.2f, 0.2f, true, 0, 0.2f, frame, 1);
            walk(armleft1, 0.15f, 0.2f, true, 2, 0, frame, 1);
            walk(armleft2, 0.15f, 0.2f, true, 1, 0, frame, 1);
        }
    }
}

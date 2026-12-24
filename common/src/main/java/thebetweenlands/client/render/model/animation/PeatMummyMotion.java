package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class PeatMummyMotion extends ModelMotion {
    private final ModelPart modelBase;
    private final ModelPart armleft2;
    private final ModelPart neck;
    private final ModelPart jaw;
    private final ModelPart shoulderBase;
    private final ModelPart legrightJoint;
    private final ModelPart body_base;
    private final ModelPart armleftJoint;
    private final ModelPart cheecktissueright;
    private final ModelPart cheecktissue2;
    private final ModelPart legright2;
    private final ModelPart armright2;
    private final ModelPart sexybutt;
    private final ModelPart legleftJoint;
    private final ModelPart legleft2;
    private final ModelPart armrightJoint;

    PeatMummyMotion(ModelPart tree) {
        super(tree);
        modelBase = tree.getChild("modelBase");
        armleft2 = tree.getChild("modelBase").getChild("body_base").getChild("shoulderJoint").getChild("shoulderBase").getChild("armleftJoint").getChild("armleft").getChild("armleft2");
        neck = tree.getChild("modelBase").getChild("body_base").getChild("shoulderJoint").getChild("shoulderBase").getChild("neck");
        jaw = tree.getChild("modelBase").getChild("body_base").getChild("shoulderJoint").getChild("shoulderBase").getChild("neck").getChild("head1").getChild("jaw");
        shoulderBase = tree.getChild("modelBase").getChild("body_base").getChild("shoulderJoint").getChild("shoulderBase");
        legrightJoint = tree.getChild("modelBase").getChild("body_base").getChild("buttJoint").getChild("sexybutt").getChild("legrightJoint");
        body_base = modelBase.getChild("body_base");
        armleftJoint = shoulderBase.getChild("armleftJoint");
        cheecktissueright = jaw.getChild("cheecktissueright");
        cheecktissue2 = jaw.getChild("cheecktissue2");
        legright2 = tree.getChild("modelBase").getChild("body_base").getChild("buttJoint").getChild("sexybutt").getChild("legrightJoint").getChild("legright").getChild("legright2");
        armright2 = tree.getChild("modelBase").getChild("body_base").getChild("shoulderJoint").getChild("shoulderBase").getChild("armrightJoint").getChild("armright").getChild("armright2");
        sexybutt = tree.getChild("modelBase").getChild("body_base").getChild("buttJoint").getChild("sexybutt");
        legleftJoint = sexybutt.getChild("legleftJoint");
        legleft2 = tree.getChild("modelBase").getChild("body_base").getChild("buttJoint").getChild("sexybutt").getChild("legleftJoint").getChild("legleft").getChild("legleft2");
        armrightJoint = shoulderBase.getChild("armrightJoint");
    }

    @Override
    protected void animate(MotionInput input) {
        living(input);
        float f = input.speed();
        float f1 = input.age();
        float f3 = input.pitch();
        float f4 = 0.0625F;
        float heady = 0F + Mth.sin((f3/ (180F / (float) Math.PI)));
        float headx = 0.9105382707654417F + Mth.sin((f4 / (180F / (float) Math.PI)));
        neck.yRot = heady;
        neck.xRot = headx;
        float newf1 = f1;
        if (newf1 > 0.4) newf1 = 0.4f;
        float newf12 = f1;
        if (newf12 > 0.7) newf12 = 0.7f;
        float globalDegree = 1.5f;
        float wiggleDegree = 1.5f;
        float globalSpeed = 0.6f;
        float globalHeight = 1.5f;
        body_base.x -= wiggleDegree * globalDegree * newf1 * 3f * Math.cos(globalSpeed * f);
        swing(sexybutt, globalSpeed, 0.2f * globalDegree * wiggleDegree, true, -1.6f, 0, f, newf1);
        swing(body_base, globalSpeed, 0.3f * globalDegree * wiggleDegree, true, -0.8f, 0, f, newf1);
        swing(shoulderBase, globalSpeed, 0.4f * globalDegree * wiggleDegree, true, 0, 0, f, newf1);
        swing(neck, globalSpeed, 0.6f * globalDegree * wiggleDegree, false, -0.5f, 0, f, newf1);
        walk(body_base, 2 * globalSpeed, 0.1f * globalHeight, true, -1.5f, 0.1f, f, f1);
        walk(neck, 2 * globalSpeed, 0.1f * globalHeight, false, -1f, -0.1f, f, f1);
        walk(jaw, 2 * globalSpeed, 0.1f * globalHeight, false, -0.7f, -0.1f, f, f1);
        bob(body_base, 2 * globalSpeed, 0.5f * globalHeight, false, f, f1);
        flap(legleftJoint, 1 * globalSpeed, 0.3f * globalDegree, false, 0- 0.8f, -0.3f, f, newf12);
        walk(legleftJoint, 1 * globalSpeed, 0.3f * globalDegree, false, 0- 0.8f, -0.5f, f, newf12);
        walk(legleft2, 1 * globalSpeed, 0.3f * globalDegree, false, -1.5f - 0.8f, 0.3f, f, newf12);
        swing(legleft2, 1 * globalSpeed, 0.3f * globalDegree, false, -1.5f - 0.8f, 0.3f, f, newf12);
        flap(legrightJoint, 1 * globalSpeed, 0.3f * globalDegree, false, 0 - 0.8f, 0.3f, f, newf12);
        walk(legrightJoint, 1 * globalSpeed, 0.3f * globalDegree, true, 0- 0.8f, -0.5f, f, newf12);
        walk(legright2, 1 * globalSpeed, 0.3f * globalDegree, true, -1.5f- 0.8f, 0.3f, f, newf12);
        swing(legright2, 1 * globalSpeed, 0.3f * globalDegree, false, -1.5f- 0.8f, -0.3f, f, newf12);
        walk(armleftJoint, 1 * globalSpeed, 0.5f * globalDegree, true, -1.6f - 0.4f, 0.3f, f, newf12);
        walk(armleft2, 1 * globalSpeed, 0.3f * globalDegree, true, -0.1f - 0.4f, -0.4f, f, newf12);
        swing(armleft2, 1 * globalSpeed, 0.3f * globalDegree, true, -0.1f - 0.4f, -0.4f, f, newf12);
        walk(armrightJoint, 1 * globalSpeed, 0.5f * globalDegree, false, -1.6f - 0.4f, 0.3f, f, newf12);
        walk(armright2, 1 * globalSpeed, 0.3f * globalDegree, false, -0.1f - 0.4f, -0.4f, f, newf12);
        swing(armright2, 1 * globalSpeed, 0.3f * globalDegree, true, -0.1f - 0.4f, 0.4f, f, newf12);
    }

    private void living(MotionInput input) {
        float spawningProgress = input.value("Spawn", 1F);
        body_base.xRot -= 1 - spawningProgress;
        armleftJoint.xRot -= 1.5 * (1 - spawningProgress);
        armrightJoint.xRot -= 1.5 * (1 - spawningProgress);
        modelBase.z += 20 * (1 - spawningProgress);
        modelBase.y += 10 * (1 - spawningProgress);
        float globalDegree = 1.5f;
        float wiggleDegree = 1.5f;
        float globalSpeed = 1.3f;
        float globalHeight = 1.5f;
        float f = spawningProgress * 10;
        float f1 = (float) (0.6f * (1/(1+Math.pow(2, 100*(spawningProgress-0.9)))));
        if (spawningProgress != 1) {
            body_base.x -= wiggleDegree * globalDegree * f1 * 3f * Math.cos(globalSpeed * f);
            swing(sexybutt, globalSpeed, 0.2f * globalDegree * wiggleDegree, true, -1.6f, 0, f, f1);
            swing(body_base, globalSpeed, 0.3f * globalDegree * wiggleDegree, true, -0.8f, 0, f, f1);
            swing(shoulderBase, globalSpeed, 0.4f * globalDegree * wiggleDegree, true, 0, 0, f, f1);
            swing(neck, globalSpeed, 0.6f * globalDegree * wiggleDegree, false, -0.5f, 0, f, f1);
            walk(body_base, 2 * globalSpeed, 0.1f * globalHeight, true, -1.5f, 0.1f, f, f1);
            walk(neck, 2 * globalSpeed, 0.1f * globalHeight, false, -1f, -0.1f, f, f1);
            walk(jaw, 2 * globalSpeed, 0.1f * globalHeight, false, -0.7f, -0.1f, f, f1);
            bob(body_base, 2 * globalSpeed, 0.5f * globalHeight, false, f, f1);
            flap(legleftJoint, 1 * globalSpeed, 0.3f * globalDegree, false, 0 - 0.8f, -0.3f, f, f1);
            walk(legleftJoint, 1 * globalSpeed, 0.3f * globalDegree, false, 0 - 0.8f, -0.5f, f, f1);
            walk(legleft2, 1 * globalSpeed, 0.3f * globalDegree, false, -1.5f - 0.8f, 0.3f, f, f1);
            swing(legleft2, 1 * globalSpeed, 0.3f * globalDegree, false, -1.5f - 0.8f, 0.3f, f, f1);
            flap(legrightJoint, 1 * globalSpeed, 0.3f * globalDegree, false, 0 - 0.8f, 0.3f, f, f1);
            walk(legrightJoint, 1 * globalSpeed, 0.3f * globalDegree, true, 0 - 0.8f, -0.5f, f, f1);
            walk(legright2, 1 * globalSpeed, 0.3f * globalDegree, true, -1.5f - 0.8f, 0.3f, f, f1);
            swing(legright2, 1 * globalSpeed, 0.3f * globalDegree, false, -1.5f - 0.8f, -0.3f, f, f1);
            walk(armleftJoint, 1 * globalSpeed, 0.5f * globalDegree, true, -1.6f - 0.4f, 0.3f, f, f1);
            walk(armleft2, 1 * globalSpeed, 0.3f * globalDegree, true, -0.1f - 0.4f, -0.4f, f, f1);
            swing(armleft2, 1 * globalSpeed, 0.3f * globalDegree, true, -0.1f - 0.4f, -0.4f, f, f1);
            walk(armrightJoint, 1 * globalSpeed, 0.5f * globalDegree, false, -1.6f - 0.4f, 0.3f, f, f1);
            walk(armright2, 1 * globalSpeed, 0.3f * globalDegree, false, -0.1f - 0.4f, -0.4f, f, f1);
            swing(armright2, 1 * globalSpeed, 0.3f * globalDegree, true, -0.1f - 0.4f, 0.4f, f, f1);
        }
        float screamProgress = input.value("Scream", 0F);
        if (screamProgress != 0) {
            if (screamProgress > 1) screamProgress = 1;
            float controller = 40 * (float) (-screamProgress * (screamProgress - 1) * (screamProgress - 0.1));
            if (controller > 0.2f) controller = 0.2f;
            float controller2 = controller;
            if (controller2 < 0) controller2 = 0;
            body_base.xRot -= 1.6f * controller;
            body_base.y -= 1.6f * controller;
            body_base.z -= 1.6f * controller;
            legleftJoint.xRot += 1.6f * controller;
            legrightJoint.xRot += 1.6f * controller;
            armleftJoint.xRot += 1.6f * controller;
            armrightJoint.xRot += 1.6f * controller;
            armleftJoint.y += 10 * controller;
            armrightJoint.y += 10 * controller;
            armleftJoint.z += 5 * controller;
            armrightJoint.z += 5 * controller;
            armleftJoint.zRot += 0.5 * controller;
            armrightJoint.zRot -= 0.5 * controller;
            armleft2.xRot += 1 * controller;
            armright2.xRot += 1 * controller;
            jaw.xRot += 2.4 * controller + controller2 * 0.5 * Math.cos(4 * (input.age()));
            cheecktissue2.xRot -= 2.4 * controller + controller2 * 0.5 * Math.cos(4 * (input.age()));
            cheecktissue2.y += 10 * controller;
            cheecktissueright.xRot -= 2.4 * controller + controller2 * 0.5 * Math.cos(4 * (input.age()));
            cheecktissueright.y += 10 * controller;
        }
    }
}

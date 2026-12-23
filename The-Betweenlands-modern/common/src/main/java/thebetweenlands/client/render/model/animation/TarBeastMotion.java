package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;

final class TarBeastMotion extends ModelMotion {
    private final ModelPart waist;
    private final ModelPart chestpiece_invisible;
    private final ModelPart body_base;
    private final ModelPart shoulder_right;
    private final ModelPart legleft1;
    private final ModelPart legleft2;
    private final ModelPart legright1;
    private final ModelPart headbase;
    private final ModelPart waistJoint;
    private final ModelPart headJoint;
    private final ModelPart jaw;
    private final ModelPart drippingtar1_keepstraight;
    private final ModelPart armright_2;
    private final ModelPart legright2;
    private final ModelPart drippingtar2_keepstraight;
    private final ModelPart shoulder_left;
    private final ModelPart neckJoint;
    private final ModelPart armleft_2;
    private final ModelPart teeth_keepstraight;

    TarBeastMotion(ModelPart tree) {
        super(tree);
        waist = tree.getChild("waistJoint").getChild("waist");
        chestpiece_invisible = tree.getChild("waistJoint").getChild("waist").getChild("body_base").getChild("chestpiece_invisible");
        body_base = waist.getChild("body_base");
        shoulder_right = tree.getChild("waistJoint").getChild("waist").getChild("body_base").getChild("chestpiece_invisible").getChild("chestpiece_right").getChild("shoulder_right");
        legleft1 = tree.getChild("waistJoint").getChild("legleft1");
        legleft2 = legleft1.getChild("legleft2");
        legright1 = tree.getChild("waistJoint").getChild("legright1");
        headbase = tree.getChild("waistJoint").getChild("waist").getChild("body_base").getChild("chestpiece_invisible").getChild("neckJoint").getChild("neck").getChild("headJoint").getChild("headbase");
        waistJoint = tree.getChild("waistJoint");
        headJoint = tree.getChild("waistJoint").getChild("waist").getChild("body_base").getChild("chestpiece_invisible").getChild("neckJoint").getChild("neck").getChild("headJoint");
        jaw = tree.getChild("waistJoint").getChild("waist").getChild("body_base").getChild("chestpiece_invisible").getChild("neckJoint").getChild("neck").getChild("headJoint").getChild("headbase").getChild("headconnection").getChild("jaw");
        drippingtar1_keepstraight = jaw.getChild("drippingtar1_keepstraight");
        armright_2 = tree.getChild("waistJoint").getChild("waist").getChild("body_base").getChild("chestpiece_invisible").getChild("chestpiece_right").getChild("shoulder_right").getChild("armright_1").getChild("armright_2");
        legright2 = legright1.getChild("legright2");
        drippingtar2_keepstraight = waist.getChild("drippingtar2_keepstraight");
        shoulder_left = tree.getChild("waistJoint").getChild("waist").getChild("body_base").getChild("chestpiece_invisible").getChild("chestpiece_left").getChild("shoulder_left");
        neckJoint = chestpiece_invisible.getChild("neckJoint");
        armleft_2 = tree.getChild("waistJoint").getChild("waist").getChild("body_base").getChild("chestpiece_invisible").getChild("chestpiece_left").getChild("shoulder_left").getChild("armleft_1").getChild("armleft_2");
        teeth_keepstraight = headbase.getChild("teeth_keepstraight");
    }

    @Override
    protected void animate(MotionInput input) {
        float f = input.swing();
        float f1 = input.speed();
        float f3 = input.yaw();
        float f4 = input.pitch();
        float globalSpeed = 0.6f;
        float globalDegree = 1.8f;
        float globalHeight = 1.8f;
        headbase.yRot += (f3 / (180f / (float) Math.PI));
        headbase.xRot += (f4 / (180f / (float) Math.PI));
        waistJoint.y += 5 * f1;
        bob(waistJoint, 1 * globalSpeed, 1.5f* globalHeight, false, f, f1);
        walk(waist, 1 * globalSpeed, 0.1f * globalHeight, false, 0.75f, 0.1f, f, f1);
        walk(body_base, 1 * globalSpeed, 0.1f * globalHeight, false, 0.75f, 0.05f, f, f1);
        walk(chestpiece_invisible, 1 * globalSpeed, 0.05f * globalHeight, false, 0.75f, 0.05f, f, f1);
        walk(neckJoint, 1 * globalSpeed, 0.15f * globalHeight, true, 0.5f + 0.75f, -0.1f, f, f1);
        walk(headJoint, 1 * globalSpeed, 0.15f * globalHeight, true, 0.5f + 0.75f, -0.1f, f, f1);
        walk(shoulder_right, 1 * globalSpeed, 0.25f * globalHeight, true, 0.75f, -0.25f, f, f1);
        walk(legleft1, 1f * globalSpeed, 1.3f * globalDegree, false, 0 + 0.7f, 0.1f, f, f1);
        walk(legright1, 1f * globalSpeed, 1.3f * globalDegree, false, 0, 0.1f, f, f1);
        walk(legleft2, 1f * globalSpeed, 1.2f * globalDegree, true, 0.5f + 0.7f, 0.5f, f, f1);
        walk(legright2, 1f * globalSpeed, 1.2f * globalDegree, true, 0.5f, 0.5f, f, f1);
        walk(shoulder_right, 1 * globalSpeed, 0.4f * globalDegree, true, 0.75f, 0.2f, f, f1);
        walk(armright_2, 1 * globalSpeed, 0.5f * globalDegree, true, 1.5f + 0.75f, -0.7f, f, f1);
        flap(shoulder_left, 1 * globalSpeed, 0.2f * globalHeight, true, 1, -0.8f, f, f1);
        flap(armleft_2, 1 * globalSpeed, 0.2f * globalHeight, true, 0, 0.3f, f, f1);
        walk(jaw, 1 * globalSpeed, 0.3f * globalHeight, true, 1, 0f, f, f1);
        walk(drippingtar1_keepstraight, 1 * globalSpeed, 0.3f * globalHeight, false, 1, 0f, f, f1);
        walk(drippingtar2_keepstraight, 1 * globalSpeed, 0.2f * globalHeight, true, 0.75f + 1, 0.2f, f, f1);
        walk(teeth_keepstraight, 1 * globalSpeed, 0.4f * globalHeight, true, 0.75f + 1, 0.2f, f, f1);
        walk(drippingtar1_keepstraight, 1 * globalSpeed, 0.4f * globalHeight, true, 0.75f + 0, 0.2f, f, f1);
    }
}

package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class PyradMotion extends ModelMotion {
    private final ModelPart plate_left1;
    private final ModelPart plate_right1;
    private final ModelPart leaf_headleft1;
    private final ModelPart staffleaf1;
    private final ModelPart headbase;
    private final ModelPart plate_back1;
    private final ModelPart leaf_headright1;

    PyradMotion(ModelPart tree) {
        super(tree);
        plate_left1 = tree.getChild("bodybase").getChild("chestpiece_left").getChild("plate_left1");
        plate_right1 = tree.getChild("bodybase").getChild("chestpiece_right").getChild("plate_right1");
        leaf_headleft1 = tree.getChild("bodybase").getChild("headbase").getChild("leaf_headleft1");
        staffleaf1 = tree.getChild("bodybase").getChild("staff1").getChild("staff2").getChild("staff3").getChild("staff4").getChild("staffleaf1");
        headbase = tree.getChild("bodybase").getChild("headbase");
        plate_back1 = tree.getChild("bodybase").getChild("plate_back1");
        leaf_headright1 = headbase.getChild("leaf_headright1");
    }

    @Override
    protected void animate(MotionInput input) {
        living(input);
        float rotationYaw = input.yaw();
        headbase.yRot = rotationYaw / (180F / (float) Math.PI);
    }

    private void living(MotionInput input) {
        float flap = Mth.sin((input.age()) * 0.05F) * 0.5F * input.value("ActiveTicks", 60F) / 60.0F - 0.4F * (1F - input.value("ActiveTicks", 60F) / 60.0F);
        plate_back1.xRot = 0.22759093446006054F + flap;
        plate_right1.zRot = 0.36425021489121656F + flap;
        plate_left1.zRot = -0.36425021489121656F - flap;
        plate_left1.x += 16 * (-0.1F * (1F - input.value("ActiveTicks", 60F) / 60.0F));
        plate_right1.x += 16 * (0.1F * (1F - input.value("ActiveTicks", 60F) / 60.0F));
        plate_back1.z += 16 * (-0.05F * (1F - input.value("ActiveTicks", 60F) / 60.0F));
        headbase.y += 16 * (0.125F * (1F - input.value("ActiveTicks", 60F) / 60.0F));
        leaf_headleft1.visible = (input.value("ActiveTicks", 60) > 0);
        leaf_headright1.visible = (input.value("ActiveTicks", 60) > 0);
        staffleaf1.visible = (input.value("ActiveTicks", 60) > 0);
    }
}

package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class SwarmMotion extends ModelMotion {
    private final ModelPart elytra_right;
    private final ModelPart elytra_left;
    private final ModelPart leg_right_m1a;
    private final ModelPart wing_right;
    private final ModelPart leg_left_f1a;
    private final ModelPart wing_left;
    private final ModelPart leg_left_m1a;
    private final ModelPart leg_right_b1a;
    private final ModelPart leg_right_f1a;
    private final ModelPart mandible_right1a;
    private final ModelPart antenna_left1a;
    private final ModelPart leg_left_b1a;
    private final ModelPart mandible_left1a;
    private final ModelPart antenna_right1a;

    SwarmMotion(ModelPart tree) {
        super(tree);
        elytra_right = tree.getChild("base").getChild("elytra_right");
        elytra_left = tree.getChild("base").getChild("elytra_left");
        leg_right_m1a = tree.getChild("base").getChild("leg_right_m1a");
        wing_right = tree.getChild("base").getChild("wing_right");
        leg_left_f1a = tree.getChild("base").getChild("leg_left_f1a");
        wing_left = tree.getChild("base").getChild("wing_left");
        leg_left_m1a = tree.getChild("base").getChild("leg_left_m1a");
        leg_right_b1a = tree.getChild("base").getChild("leg_right_b1a");
        leg_right_f1a = tree.getChild("base").getChild("leg_right_f1a");
        mandible_right1a = tree.getChild("base").getChild("head").getChild("mandible_right1a");
        antenna_left1a = tree.getChild("base").getChild("head").getChild("antenna_left1a");
        leg_left_b1a = tree.getChild("base").getChild("leg_left_b1a");
        mandible_left1a = tree.getChild("base").getChild("head").getChild("mandible_left1a");
        antenna_right1a = tree.getChild("base").getChild("head").getChild("antenna_right1a");
    }

    @Override
    protected void animate(MotionInput input) {
        float ageInTicks = input.age();
        float speed = 2.5f;
        float flap = Mth.sin(ageInTicks * speed);
        float flap2 = Mth.sin(ageInTicks * speed - 1.72f);
        wing_right.xRot = 0.136659280431156F + 0.05f + flap2 * 0.4f;
        wing_right.zRot = -0.091106186954104F + flap * 0.2f;
        wing_left.xRot = 0.136659280431156F + 0.05f + flap2 * 0.4f;
        wing_left.zRot = 0.091106186954104F - flap * 0.2f;
        float crunch = (float) Math.pow(Mth.sin(ageInTicks * speed * 0.19f), 12);
        mandible_left1a.yRot = -0.36425021489121656F + 0.1f + crunch * 0.15f;
        mandible_left1a.zRot = 0.091106186954104F - 0.2f + crunch * 0.15f;
        mandible_right1a.yRot = 0.36425021489121656F - 0.1f - crunch * 0.15f;
        mandible_right1a.zRot = 0.091106186954104F + 0.2f - crunch * 0.15f;
        float flop = Mth.sin(ageInTicks * speed * 0.12f);
        elytra_left.zRot = -0.9105382707654417F + flop * 0.05f;
        elytra_right.zRot = 0.9105382707654417F - flop * 0.05f;
        antenna_left1a.zRot = flop * 0.05f;
        antenna_right1a.zRot = -flop * 0.05f;
        leg_left_f1a.zRot = -1.2292353921796064F - flop * 0.05f;
        leg_left_m1a.zRot = 0.091106186954104F - flop * 0.05f;
        leg_left_b1a.xRot = 0.8651597102135892F + flop * 0.05f;
        leg_right_f1a.zRot = 1.2292353921796064F + flop * 0.05f;
        leg_right_m1a.zRot = 0.091106186954104F + flop * 0.05f;
        leg_right_b1a.xRot = 0.8651597102135892F + flop * 0.05f;
    }
}

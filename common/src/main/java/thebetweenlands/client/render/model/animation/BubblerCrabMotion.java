package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class BubblerCrabMotion extends ModelMotion {
    private final ModelPart leg_right_mid1a;
    private final ModelPart arm_right1a;
    private final ModelPart claw_right_top1a;
    private final ModelPart leg_left_back1a;
    private final ModelPart claw_right_bottom1a;
    private final ModelPart leg_left_mid1a;
    private final ModelPart claw_left_bottom1a;
    private final ModelPart leg_left_front1a;
    private final ModelPart claw_left_top1a;
    private final ModelPart leg_right_back1a;
    private final ModelPart arm_left1a;
    private final ModelPart leg_right_front1a;

    BubblerCrabMotion(ModelPart tree) {
        super(tree);
        leg_right_mid1a = tree.getChild("body_base").getChild("body_main").getChild("leg_right_mid1a");
        arm_right1a = tree.getChild("body_base").getChild("body_main").getChild("arm_right1a");
        claw_right_top1a = tree.getChild("body_base").getChild("body_main").getChild("arm_right1a").getChild("arm_right1b").getChild("claw_right_top1a");
        leg_left_back1a = tree.getChild("body_base").getChild("body_main").getChild("leg_left_back1a");
        claw_right_bottom1a = claw_right_top1a.getChild("claw_right_bottom1a");
        leg_left_mid1a = tree.getChild("body_base").getChild("body_main").getChild("leg_left_mid1a");
        claw_left_bottom1a = tree.getChild("body_base").getChild("body_main").getChild("arm_left1a").getChild("arm_left1b").getChild("claw_left_top1a").getChild("claw_left_bottom1a");
        leg_left_front1a = tree.getChild("body_base").getChild("body_main").getChild("leg_left_front1a");
        claw_left_top1a = tree.getChild("body_base").getChild("body_main").getChild("arm_left1a").getChild("arm_left1b").getChild("claw_left_top1a");
        leg_right_back1a = tree.getChild("body_base").getChild("body_main").getChild("leg_right_back1a");
        arm_left1a = tree.getChild("body_base").getChild("body_main").getChild("arm_left1a");
        leg_right_front1a = tree.getChild("body_base").getChild("body_main").getChild("leg_right_front1a");
    }

    @Override
    protected void animate(MotionInput input) {
        if (input.flag("Eating")) {
            eating(input);
            return;
        }
        float limbSwing = input.swing();
        float limbSwingAngle = input.speed();
        float movement = Mth.cos(limbSwing * 1.5F + (float) Math.PI) * 1.5F * limbSwingAngle *0.5F;
        arm_right1a.xRot = -movement * 0.2F -0.9105382707654417F;
        arm_left1a.xRot = movement * 0.2F -0.9105382707654417F;
        leg_right_front1a.zRot = movement + 1.6845917940249266F;
        leg_right_mid1a.zRot = -movement + 1.4570008595648662F;
        leg_right_back1a.zRot = movement + 1.0016444577195458F;
        leg_left_front1a.zRot = movement -1.6845917940249266F;
        leg_left_mid1a.zRot = -movement -1.4570008595648662F;
        leg_left_back1a.zRot = movement -1.0016444577195458F;
        claw_right_bottom1a.yRot = 0.36425021489121656F;;
        claw_left_bottom1a.yRot = - 0.36425021489121656F;
        claw_right_top1a.yRot = 0.36425021489121656F;
        claw_left_top1a.yRot = - 0.36425021489121656F;
    }

    private void eating(MotionInput input) {
        float animationTick = input.swing();
        float flap2 = Mth.sin((animationTick) * 0.15F) * 0.6F;
        float flap = Mth.cos((animationTick) * 0.15F) * 0.6F;
        arm_right1a.xRot = flap * 0.5F - 0.9105382707654417F;
        arm_left1a.xRot = flap2 * 0.5F - 0.9105382707654417F;
        claw_right_bottom1a.yRot = -flap * 0.5F;
        claw_left_bottom1a.yRot = - flap2 * 0.5F;
        claw_right_top1a.yRot = 0.36425021489121656F * 0.5F  + flap * 0.5F;
        claw_left_top1a.yRot = - 0.36425021489121656F * 0.5F  - flap2 * 0.5F;
    }
}

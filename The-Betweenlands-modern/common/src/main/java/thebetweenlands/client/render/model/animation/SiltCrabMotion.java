package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class SiltCrabMotion extends ModelMotion {
    private final ModelPart legleft_b1;
    private final ModelPart clawbase2;
    private final ModelPart legright_m1;
    private final ModelPart legright_b1;
    private final ModelPart clawtop1;
    private final ModelPart clawtop2;
    private final ModelPart armleft1;
    private final ModelPart legleft_f1;
    private final ModelPart armright1;
    private final ModelPart clawbase1;
    private final ModelPart legleft_m1;
    private final ModelPart legright_f1;

    SiltCrabMotion(ModelPart tree) {
        super(tree);
        legleft_b1 = tree.getChild("legleft_b1");
        clawbase2 = tree.getChild("armright1").getChild("clawbase2");
        legright_m1 = tree.getChild("legright_m1");
        legright_b1 = tree.getChild("legright_b1");
        clawtop1 = tree.getChild("armleft1").getChild("clawbase1").getChild("clawtop1");
        clawtop2 = clawbase2.getChild("clawtop2");
        armleft1 = tree.getChild("armleft1");
        legleft_f1 = tree.getChild("legleft_f1");
        armright1 = tree.getChild("armright1");
        clawbase1 = armleft1.getChild("clawbase1");
        legleft_m1 = tree.getChild("legleft_m1");
        legright_f1 = tree.getChild("legright_f1");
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
        armright1.xRot = -movement * 0.2F -1.5025539530419183F;
        armleft1.xRot = movement * 0.2F -1.5025539530419183F;
        legright_f1.zRot = movement;
        legright_m1.zRot = -movement;
        legright_b1.zRot = movement;
        legleft_f1.zRot = movement;
        legleft_m1.zRot = -movement;
        legleft_b1.zRot = movement;
        clawtop1.zRot = -0.045553093477052F;
        clawtop2.zRot = 0.045553093477052F;
        clawbase1.zRot = 0.40980330836826856F;
        clawbase2.zRot = -0.40980330836826856F;
    }

    private void eating(MotionInput input) {
        float animationTick = input.swing();
        float flap = Mth.sin((animationTick) * 0.15F) * 0.6F;
        float flap2 = Mth.cos((animationTick) * 0.15F) * 0.6F;
        armright1.zRot = flap * 0.5F + 0.4553564018453205F;
        armleft1.zRot = flap2 * 0.5F -0.4553564018453205F;
        clawtop1.zRot = -0.045553093477052F * 5F + flap * 0.5F;
        clawtop2.zRot = 0.045553093477052F * 5F + flap2 * 0.5F;
        clawbase1.zRot = 0.40980330836826856F * 4F + flap * 1.5F;
        clawbase2.zRot = -0.40980330836826856F* 4F + flap2 * 1.5F;
    }
}

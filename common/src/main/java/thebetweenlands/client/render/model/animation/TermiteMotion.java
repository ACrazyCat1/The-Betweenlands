package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class TermiteMotion extends ModelMotion {
    private final ModelPart body1;
    private final ModelPart body4;
    private final ModelPart body3;
    private final ModelPart legleft_b1;
    private final ModelPart tail1;
    private final ModelPart jawmid;
    private final ModelPart legleft_m1;
    private final ModelPart legright_f1;
    private final ModelPart body2;
    private final ModelPart jawleft;
    private final ModelPart jawright;
    private final ModelPart legright_b1;
    private final ModelPart legleft_f1;
    private final ModelPart legright_m1;
    private final ModelPart[] tail;

    TermiteMotion(ModelPart tree) {
        super(tree);
        body1 = tree.getChild("body_base").getChild("body1");
        body4 = tree.getChild("body_base").getChild("body1").getChild("body2").getChild("body3").getChild("body4");
        body3 = tree.getChild("body_base").getChild("body1").getChild("body2").getChild("body3");
        legleft_b1 = tree.getChild("legleft_b1");
        tail1 = body4.getChild("tail1");
        jawmid = tree.getChild("head").getChild("jawmid");
        legleft_m1 = tree.getChild("legleft_m1");
        legright_f1 = tree.getChild("legright_f1");
        body2 = body1.getChild("body2");
        jawleft = tree.getChild("head").getChild("jawleft");
        jawright = tree.getChild("head").getChild("jawright");
        legright_b1 = tree.getChild("legright_b1");
        legleft_f1 = tree.getChild("legleft_f1");
        legright_m1 = tree.getChild("legright_m1");
        tail = new ModelPart[]{tail1, body4, body3, body2, body1};
    }

    @Override
    protected void animate(MotionInput input) {
        living(input);
        float limbSwing = input.swing();
        float limbSwingAngle = input.speed();
        float movement = Mth.cos(limbSwing * 1.25F + (float) Math.PI) * 2F * limbSwingAngle *0.5F;
        legright_f1.zRot = movement + 1.95F;
        legright_m1.zRot = -movement + 1.95F;
        legright_b1.zRot = movement + 1.95F;
        legleft_f1.zRot = movement - 1.95F;
        legleft_m1.zRot = -movement - 1.95F;
        legleft_b1.zRot = movement - 1.95F;
        legright_f1.yRot = movement;
        legright_m1.yRot = -movement;
        legright_b1.yRot = movement;
        legleft_f1.yRot = movement;
        legleft_m1.yRot = -movement;
        legleft_b1.yRot = movement;
    }

    private void living(MotionInput input) {
        float frame = input.age();
        float mandibleControl = (float) ((Math.sin(0.1 * frame - Math.cos(0.1 * frame)) + 1) / 2);
        chainWave(tail, 0.4f, 0.1f, 0, frame, 1);
        chainSwing(tail, 0.2f, 0.2f, 1, frame, 1);
        jawleft.yRot -= 1 * mandibleControl * Math.cos(2 * frame);
        jawright.yRot += 1 * mandibleControl * Math.cos(2 * frame);
        jawmid.xRot -= 1 * mandibleControl * Math.cos(2 * frame);
    }
}

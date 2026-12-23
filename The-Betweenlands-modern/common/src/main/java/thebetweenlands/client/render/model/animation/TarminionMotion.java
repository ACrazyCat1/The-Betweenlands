package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class TarminionMotion extends ModelMotion {
    private final ModelPart legleft2;
    private final ModelPart legright2;
    private final ModelPart armleft;
    private final ModelPart armright;

    TarminionMotion(ModelPart tree) {
        super(tree);
        legleft2 = tree.getChild("legleft2");
        legright2 = tree.getChild("legright2");
        armleft = tree.getChild("armleft");
        armright = tree.getChild("armright");
    }

    @Override
    protected void animate(MotionInput input) {
        float limbSwing = input.swing();
        float prevLimbSwing = input.speed();
        armleft.xRot = Mth.cos(limbSwing * 1.5F + (float) Math.PI) * 2.0F * prevLimbSwing * 0.5F;
        armright.xRot = Mth.cos(limbSwing * 1.5F) * 2.0F * prevLimbSwing * 0.5F;
        legleft2.xRot = Mth.cos(limbSwing * 1.5F) * 1.4F * prevLimbSwing;
        legright2.xRot = Mth.cos(limbSwing * 1.5F + (float) Math.PI) * 1.4F * prevLimbSwing;
    }
}

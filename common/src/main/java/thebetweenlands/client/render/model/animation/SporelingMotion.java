package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class SporelingMotion extends ModelMotion {
    private final ModelPart legleft2;
    private final ModelPart legright2;
    private final ModelPart armleft;
    private final ModelPart armright;

    SporelingMotion(ModelPart tree) {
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
        float entityTickTime = input.age();
        armleft.xRot = Mth.cos(limbSwing * 1.5F + (float) Math.PI) * 2.0F * prevLimbSwing * 0.5F - (Mth.cos(entityTickTime / 10.0F) + 0.7F) / 2.0F * 0.3F;
        armright.xRot = Mth.cos(limbSwing * 1.5F) * 2.0F * prevLimbSwing * 0.5F - (Mth.cos(entityTickTime / 11.0F) + 0.7F) / 2.0F * 0.3F;
        if (!input.riding()) {
            legleft2.xRot = Mth.cos(limbSwing * 1.5F) * 1.4F * prevLimbSwing;
            legright2.xRot = Mth.cos(limbSwing * 1.5F + (float) Math.PI) * 1.4F * prevLimbSwing;
        } else {
            legleft2.xRot = -80 / 360.0F * (float)Math.PI * 2;
            legright2.xRot = -80 / 360.0F * (float)Math.PI * 2;
        }
    }
}

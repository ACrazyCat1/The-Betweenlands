package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class WightMotion extends ModelMotion {
    private final ModelPart neck;
    private final ModelPart armleft;
    private final ModelPart jaw;
    private final ModelPart legright;
    private final ModelPart legleft;
    private final ModelPart armright;

    WightMotion(ModelPart tree) {
        super(tree);
        neck = tree.getChild("neck");
        armleft = tree.getChild("body_base").getChild("armleft");
        jaw = neck.getChild("jaw");
        legright = tree.getChild("body_base").getChild("legright");
        legleft = tree.getChild("body_base").getChild("legleft");
        armright = tree.getChild("body_base").getChild("armright");
    }

    @Override
    protected void animate(MotionInput input) {
        float limbSwing = input.swing();
        float limbSwingAngle = input.speed();
        if (input.skin().startsWith("wight")) {
            neck.xRot = 0.4F + input.value("Hiding", 0F);
            jaw.xRot = -0.4F + 1F - input.value("Hiding", 0F);
        } else {
            neck.xRot = 0.4F;
            jaw.xRot = -0.4F + 1;
        }
        armright.xRot = Mth.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAngle;
        armleft.xRot = -Mth.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAngle;
        legleft.xRot = Mth.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAngle;
        legright.xRot = -Mth.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAngle;
    }
}

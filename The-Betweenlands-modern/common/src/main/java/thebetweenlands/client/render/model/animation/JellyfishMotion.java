package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class JellyfishMotion extends ModelMotion {
    private final ModelPart tentacles_right1a;
    private final ModelPart tentacles_left1b;
    private final ModelPart tentacles_left1a;
    private final ModelPart tentacles_front1a;
    private final ModelPart tentacles_back1a;
    private final ModelPart tentacles_front1b;
    private final ModelPart tentacles_back1b;
    private final ModelPart tentacles_right1b;

    JellyfishMotion(ModelPart tree) {
        super(tree);
        tentacles_right1a = tree.getChild("main").getChild("mesogloea_base").getChild("tentacles_right1a");
        tentacles_left1b = tree.getChild("main").getChild("mesogloea_base").getChild("tentacles_left1a").getChild("tentacles_left1b");
        tentacles_left1a = tree.getChild("main").getChild("mesogloea_base").getChild("tentacles_left1a");
        tentacles_front1a = tree.getChild("main").getChild("mesogloea_base").getChild("tentacles_front1a");
        tentacles_back1a = tree.getChild("main").getChild("mesogloea_base").getChild("tentacles_back1a");
        tentacles_front1b = tentacles_front1a.getChild("tentacles_front1b");
        tentacles_back1b = tentacles_back1a.getChild("tentacles_back1b");
        tentacles_right1b = tentacles_right1a.getChild("tentacles_right1b");
    }

    @Override
    protected void animate(MotionInput input) {
        float limbSwing = input.swing();
        float limbSwingAmount = input.speed();
        float adjustedLimbSwingAmount = Math.min(limbSwingAmount, 0.2f);
        tentacles_left1a.zRot = -0.091106186954104F * 2F + Mth.cos(limbSwing * 1.0F) * adjustedLimbSwingAmount * 1F;
        tentacles_right1a.zRot = 0.091106186954104F * 2F - Mth.cos(limbSwing * 1.0F) * adjustedLimbSwingAmount * 1F;
        tentacles_front1a.xRot = -0.091106186954104F * 2F + Mth.cos(limbSwing * 1.0F) * adjustedLimbSwingAmount * 1F;
        tentacles_back1a.xRot = 0.091106186954104F * 2F - Mth.cos(limbSwing * 1.0F) * adjustedLimbSwingAmount* 1F;
        tentacles_left1b.zRot = 0.136659280431156F + Mth.sin(limbSwing * 1.0F) * adjustedLimbSwingAmount * 1F;
        tentacles_right1b.zRot = -0.136659280431156F - Mth.sin(limbSwing * 1.0F) * adjustedLimbSwingAmount * 1F;
        tentacles_front1b.xRot = 0.136659280431156F + Mth.sin(limbSwing * 1.0F) * adjustedLimbSwingAmount * 1F;
        tentacles_back1b.xRot = -0.136659280431156F - Mth.sin(limbSwing * 1.0F) * adjustedLimbSwingAmount * 1F;
    }
}

package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class BloodSnailMotion extends ModelMotion {
    private final ModelPart sensorright1;
    private final ModelPart sensorleft1;
    private final ModelPart sensorleft2;
    private final ModelPart sensorright2;

    BloodSnailMotion(ModelPart tree) {
        super(tree);
        sensorright1 = tree.getChild("body_base").getChild("head").getChild("sensorright1");
        sensorleft1 = tree.getChild("body_base").getChild("head").getChild("sensorleft1");
        sensorleft2 = tree.getChild("body_base").getChild("head").getChild("snout_i_guess").getChild("sensorleft2");
        sensorright2 = tree.getChild("body_base").getChild("head").getChild("snout_i_guess").getChild("sensorright2");
    }

    @Override
    protected void animate(MotionInput input) {
        float limbSwing = input.swing();
        float limbSwingAngle = input.speed();
        sensorleft1.xRot = sensorleft2.xRot = Mth.cos(limbSwing * 1F + (float) Math.PI) * 1.5F * limbSwingAngle + 0.5F;
        sensorright1.xRot = sensorright2.xRot = Mth.cos(limbSwing * 1F) * 1.5F * limbSwingAngle + 0.5F;
        sensorleft1.yRot = sensorleft2.yRot = Mth.cos(limbSwing * 1F + (float) Math.PI) * 1.5F * limbSwingAngle + 0.2F;
        sensorright1.yRot = sensorright2.yRot = Mth.cos(limbSwing * 1F) * 1.5F * limbSwingAngle - 0.2F;
    }
}

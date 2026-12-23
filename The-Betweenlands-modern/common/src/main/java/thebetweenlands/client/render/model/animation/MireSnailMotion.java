package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class MireSnailMotion extends ModelMotion {
    private final ModelPart sensor1;
    private final ModelPart sensor2;

    MireSnailMotion(ModelPart tree) {
        super(tree);
        sensor1 = tree.getChild("sensor1");
        sensor2 = tree.getChild("sensor2");
    }

    @Override
    protected void animate(MotionInput input) {
        float limbSwing = input.swing();
        float limbSwingAngle = input.speed();
        sensor1.xRot = Mth.cos(limbSwing * 1F + (float) Math.PI) * 1.5F * limbSwingAngle + 0.5F;
        sensor2.xRot = Mth.cos(limbSwing * 1F) * 1.5F * limbSwingAngle + 0.5F;
        sensor1.yRot = Mth.cos(limbSwing * 1F + (float) Math.PI) * 1.5F * limbSwingAngle - 0.2F;
        sensor2.yRot = Mth.cos(limbSwing * 1F) * 1.5F * limbSwingAngle + 0.2F;
    }
}

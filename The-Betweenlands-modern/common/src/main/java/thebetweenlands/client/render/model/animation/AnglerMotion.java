package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class AnglerMotion extends ModelMotion {
    private final ModelPart pectoralFinL;
    private final ModelPart midSection;
    private final ModelPart dorsalFin;
    private final ModelPart jaw;
    private final ModelPart tail;
    private final ModelPart pectoralFinR;
    private final ModelPart bottomTeeth;
    private final ModelPart tailFin;

    AnglerMotion(ModelPart tree) {
        super(tree);
        pectoralFinL = tree.getChild("pectoralFinL");
        midSection = tree.getChild("midSection");
        dorsalFin = tree.getChild("dorsalFin");
        jaw = tree.getChild("jaw");
        tail = midSection.getChild("tail");
        pectoralFinR = tree.getChild("pectoralFinR");
        bottomTeeth = tree.getChild("bottomTeeth");
        tailFin = midSection.getChild("tailFin");
    }

    @Override
    protected void animate(MotionInput input) {
        float flap = Mth.sin((input.age()) * 0.5F) * 0.6F;
        if (input.grounded()) {
            flap = Mth.sin((input.age()) * 1.5F) * 0.6F;
        }
        jaw.xRot = 1.5F + flap*0.5F;
        bottomTeeth.xRot = 1.5F + flap*0.5F;
        dorsalFin.yRot = midSection.yRot = -0.05F + flap * 0.2F;
        pectoralFinR.yRot = 0.5F - flap;
        pectoralFinL.yRot = -0.5F + flap;
        tail.yRot = midSection.yRot * 1.2F;
        tail.yRot = midSection.yRot * 1.4F;
        tailFin.yRot = midSection.yRot * 1.6F;
    }
}

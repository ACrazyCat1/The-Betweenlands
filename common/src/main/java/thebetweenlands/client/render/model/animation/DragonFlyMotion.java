package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class DragonFlyMotion extends ModelMotion {
    private final ModelPart wingleft1;
    private final ModelPart wingleft2;
    private final ModelPart wingright1;
    private final ModelPart wingright2;
    private final ModelPart rightback2;
    private final ModelPart leftback2;
    private final ModelPart rightmid2;
    private final ModelPart leftmid2;
    private final ModelPart rightfront2;
    private final ModelPart leftfront2;
    private final ModelPart tail1;
    private final ModelPart tail2;
    private final ModelPart tail3;
    private final ModelPart tail4;
    private final ModelPart stinger;

    DragonFlyMotion(ModelPart tree) {
        super(tree);
        wingleft1 = tree.getChild("wingleft1");
        wingleft2 = tree.getChild("wingleft2");
        wingright1 = tree.getChild("wingright1");
        wingright2 = tree.getChild("wingright2");
        rightback2 = tree.getChild("rightback2");
        leftback2 = tree.getChild("leftback2");
        rightmid2 = tree.getChild("rightmid2");
        leftmid2 = tree.getChild("leftmid2");
        rightfront2 = tree.getChild("rightfront2");
        leftfront2 = tree.getChild("leftfront2");
        tail1 = tree.getChild("tail1");
        tail2 = tail1.getChild("tail2");
        tail3 = tail2.getChild("tail3");
        tail4 = tail3.getChild("tail4");
        stinger = tail4.getChild("stinger");
    }

    @Override
    protected void animate(MotionInput input) {
        float frame = input.age();
        wingright1.xRot = 0.1745329F;
        wingleft1.xRot = 0.1745329F;
        wingright2.xRot = -0.1745329F;
        wingleft2.xRot = -0.1745329F;
        if (input.grounded()) {
            float flap = Mth.sin((input.age()) * 0.08F) * 0.05F;
            wingright1.zRot = -1.570796F - flap;
            wingleft1.zRot = 1.570796F + flap;
            wingright2.zRot = -1.570796F - flap;
            wingleft2.zRot = 1.570796F + flap;
        }
        if ((!input.grounded() && !input.flag("Resting"))) {
            float flap = Mth.sin((input.age()) * 1.6F) * 0.3F;
            wingright1.zRot = -1.570796F - flap;
            wingleft1.zRot = 1.570796F + flap;
            wingright2.zRot = -1.570796F - flap;
            wingleft2.zRot = 1.570796F + flap;
        }
        walk(tail1, 0.1f, -0.05f, false, 1.8f, 0, frame, 1);
        walk(tail2, 0.1f, -0.05f, false, 1.8f, 0, frame, 1);
        walk(tail3, 0.1f, -0.05f, false, 1.8f, 0, frame, 1);
        walk(tail4, 0.1f, -0.05f, false, 1.8f, 0, frame, 1);
        walk(stinger, 0.1f, -0.05f, false, 1.8f, 0, frame, 1);
        swing(tail1, 0.03f, -0.08f, false, 1.8f, 0, frame, 1);
        swing(tail2, 0.04f, -0.08f, false, 1.8f, 0, frame, 1);
        swing(tail3, 0.05f, -0.08f, false, 1.8f, 0, frame, 1);
        swing(tail4, 0.06f, -0.08f, false, 1.8f, 0, frame, 1);
        float legFlapSpeed = input.grounded() ? 0.08F : 0.4F;
        float legFlatDegree = input.grounded() ? -0.05F : -0.1F;
        flap(rightback2, legFlapSpeed, legFlatDegree, true, 0.0f, 0, frame, 1);
        flap(leftback2, legFlapSpeed, legFlatDegree, false, 0.4f, 0, frame, 1);
        flap(rightmid2, legFlapSpeed, legFlatDegree, true, 0.8f, 0, frame, 1);
        flap(leftmid2, legFlapSpeed, legFlatDegree, false, 1.2f, 0, frame, 1);
        flap(rightfront2, legFlapSpeed, legFlatDegree, true, 1.6f, 0, frame, 1);
        flap(leftfront2, legFlapSpeed, legFlatDegree, false, 2.0f, 0, frame, 1);
    }
}

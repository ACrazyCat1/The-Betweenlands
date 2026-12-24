package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class FireflyMotion extends ModelMotion {
    private final ModelPart head;
    private final ModelPart thorax;
    private final ModelPart wing_left;
    private final ModelPart wing_right;

    FireflyMotion(ModelPart tree) {
        super(tree);
        head = tree.getChild("thorax").getChild("dekschild").getChild("head");
        thorax = tree.getChild("thorax");
        wing_left = tree.getChild("thorax").getChild("dekschild").getChild("wing_left");
        wing_right = tree.getChild("thorax").getChild("dekschild").getChild("wing_right");
    }

    @Override
    protected void animate(MotionInput input) {
        float ageInTicks = input.age();
        float flap = Mth.sin(ageInTicks * 2.0F) * 0.6F;
        wing_left.zRot = -0.5F - flap;
        wing_right.zRot = 0.5F + flap;
        float swing = Mth.cos(ageInTicks * 0.1F) * 0.15F + 0.1F;
        thorax.xRot = 0.40980330836826856F + swing;
        head.xRot = 0.6373942428283291F - swing;
    }
}

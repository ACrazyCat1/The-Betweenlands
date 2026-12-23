package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;

final class CaveFishMotion extends ModelMotion {
    private final ModelPart ventral_fin_right;
    private final ModelPart tail_fin;
    private final ModelPart ventral_fin_left;
    private final ModelPart head_1;
    private final ModelPart pectoral_fin_right;
    private final ModelPart tail;
    private final ModelPart pectoral_fin_left;

    CaveFishMotion(ModelPart tree) {
        super(tree);
        ventral_fin_right = tree.getChild("body").getChild("ventral_fin_right");
        tail_fin = tree.getChild("body").getChild("body_2").getChild("body_3").getChild("body_4").getChild("tail").getChild("tail_fin");
        ventral_fin_left = tree.getChild("body").getChild("ventral_fin_left");
        head_1 = tree.getChild("head").getChild("head_1");
        pectoral_fin_right = tree.getChild("body").getChild("pectoral_fin_right");
        tail = tree.getChild("body").getChild("body_2").getChild("body_3").getChild("body_4").getChild("tail");
        pectoral_fin_left = tree.getChild("body").getChild("pectoral_fin_left");
    }

    @Override
    protected void animate(MotionInput input) {
        float speed = input.speed();
        float frame = input.age();
        walk(head_1, 0.25F, 0.35F, false, 0.0F, 0F, frame, 1F - speed);
        flap(tail, 0.75F, 0.5F, false, 0.0F, 0F, frame, 0.0625F + speed);
        flap(tail_fin, 0.75F, 0.5F, false, 1.0F, 0F, frame, 0.0625F + speed);
        swing(ventral_fin_left, 0.75F, 0.5F, false, 2.0F, 0F, frame, 0.125F + speed);
        swing(ventral_fin_right, 0.75F, 0.5F, true, 2.0F, 0F, frame, 0.125F + speed);
        swing(pectoral_fin_left, 0.5F, 0.75F, true, 1.0F, 0F, frame, 0.125F + speed);
        swing(pectoral_fin_right, 0.5F, 0.75F, false, 1.0F, 0F, frame, 0.125F + speed);
        walk(pectoral_fin_left, 0.5F, 0.75F, false, 0.0F, 0F, frame, 0.125F + speed);
        walk(pectoral_fin_right, 0.5F, 0.75F, false, 0.0F, 0F, frame, 0.125F + speed);
        flap(pectoral_fin_left, 0.5F, 0.75F, false, 0.0F, 0F, frame, 0.125F + speed);
        flap(pectoral_fin_right, 0.5F, 0.75F, true, 0.0F, 0F, frame, 0.125F + speed);
    }
}

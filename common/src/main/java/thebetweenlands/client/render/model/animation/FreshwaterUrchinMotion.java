package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class FreshwaterUrchinMotion extends ModelMotion {
    private final ModelPart spike_b1;
    private final ModelPart spike_r3;
    private final ModelPart spike_r1;
    private final ModelPart spike_f1;
    private final ModelPart spike_r2;
    private final ModelPart spike_f2;
    private final ModelPart spike_l1;
    private final ModelPart spike_b3;
    private final ModelPart spike_l5;
    private final ModelPart spike_r5;
    private final ModelPart spike_b5;
    private final ModelPart spike_f4;
    private final ModelPart spike_r4;
    private final ModelPart spike_f5;
    private final ModelPart spike_l2;
    private final ModelPart spike_f3;
    private final ModelPart spike_b4;
    private final ModelPart spike_b2;
    private final ModelPart spike_l4;
    private final ModelPart spike_l3;

    private final ModelPart sac;
    private final ModelPart spikes;

    FreshwaterUrchinMotion(ModelPart tree) {
        super(tree);
        sac = tree.getChild("base").getChild("anal_sac");
        spikes = tree.getChild("base").getChild("spike_rotationpoint");
        spike_b1 = tree.getChild("base").getChild("spike_rotationpoint").getChild("spike_b1");
        spike_r3 = tree.getChild("base").getChild("spike_rotationpoint").getChild("spike_r3");
        spike_r1 = tree.getChild("base").getChild("spike_rotationpoint").getChild("spike_r1");
        spike_f1 = tree.getChild("base").getChild("spike_rotationpoint").getChild("spike_f1");
        spike_r2 = tree.getChild("base").getChild("spike_r2");
        spike_f2 = tree.getChild("base").getChild("spike_f2");
        spike_l1 = tree.getChild("base").getChild("spike_rotationpoint").getChild("spike_l1");
        spike_b3 = tree.getChild("base").getChild("spike_rotationpoint").getChild("spike_b3");
        spike_l5 = tree.getChild("base").getChild("spike_rotationpoint").getChild("spike_l5");
        spike_r5 = tree.getChild("base").getChild("spike_rotationpoint").getChild("spike_r5");
        spike_b5 = tree.getChild("base").getChild("spike_rotationpoint").getChild("spike_b5");
        spike_f4 = tree.getChild("base").getChild("spike_f4");
        spike_r4 = tree.getChild("base").getChild("spike_r4");
        spike_f5 = tree.getChild("base").getChild("spike_rotationpoint").getChild("spike_f5");
        spike_l2 = tree.getChild("base").getChild("spike_l2");
        spike_f3 = tree.getChild("base").getChild("spike_rotationpoint").getChild("spike_f3");
        spike_b4 = tree.getChild("base").getChild("spike_b4");
        spike_b2 = tree.getChild("base").getChild("spike_b2");
        spike_l4 = tree.getChild("base").getChild("spike_l4");
        spike_l3 = tree.getChild("base").getChild("spike_rotationpoint").getChild("spike_l3");
    }

    @Override
    protected void animate(MotionInput input) {
        float breath = Mth.sin(input.age() * 0.0625F) * 0.125F;
        sac.xScale = sac.zScale = 0.75F + breath;
        sac.yScale = 1 + breath * 0.25F;
        scale(spikes, input.value("SpikeTicks", 80) / 80F);
        float pulse = Mth.sin((input.age()) * 0.125F) * 0.03125F;
        spike_f2.yRot += pulse;
        spike_l2.yRot += pulse;
        spike_r2.yRot += pulse;
        spike_b2.yRot += pulse;
        spike_f4.yRot += pulse;
        spike_l4.yRot += pulse;
        spike_r4.yRot += pulse;
        spike_b4.yRot += pulse;
        spike_f1.yRot += pulse;
        spike_l1.yRot += pulse;
        spike_r1.yRot += pulse;
        spike_b1.yRot += pulse;
        spike_f3.yRot += pulse;
        spike_l3.yRot += pulse;
        spike_r3.yRot += pulse;
        spike_b3.yRot += pulse;
        spike_f5.yRot += pulse;
        spike_l5.yRot += pulse;
        spike_r5.yRot += pulse;
        spike_b5.yRot += pulse;
        spike_f2.xRot += pulse;
        spike_l2.xRot += pulse;
        spike_r2.xRot += pulse;
        spike_b2.xRot += pulse;
        spike_f4.xRot += pulse;
        spike_l4.xRot += pulse;
        spike_r4.xRot += pulse;
        spike_b4.xRot += pulse;
        spike_f1.xRot += pulse;
        spike_l1.xRot += pulse;
        spike_r1.xRot += pulse;
        spike_b1.xRot += pulse;
        spike_f3.xRot += pulse;
        spike_l3.xRot += pulse;
        spike_r3.xRot += pulse;
        spike_b3.xRot += pulse;
        spike_f5.xRot += pulse;
        spike_l5.xRot += pulse;
        spike_r5.xRot += pulse;
        spike_b5.xRot += pulse;
    }
}

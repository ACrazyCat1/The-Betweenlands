package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;

final class GreeblingMotion extends ModelMotion {
    private final ModelPart legright1_0;
    private final ModelPart strokestick_0;
    private final ModelPart legleft1_0;
    private final ModelPart head1_0;
    private final ModelPart armright1_0;
    private final ModelPart chest_0;
    private final ModelPart body_base_0;
    private final ModelPart legleft1_1;
    private final ModelPart legright1_1;
    private final ModelPart chest_1;
    private final ModelPart head1_1;
    private final ModelPart body_base_1;

    GreeblingMotion(ModelPart tree) {
        super(tree);
        legright1_0 = tree.getChild("root_0").getChild("body_base_0").getChild("legright1_0");
        strokestick_0 = tree.getChild("root_0").getChild("body_base_0").getChild("chest_0").getChild("armright1_0").getChild("armright2_0").getChild("strokestick_0");
        legleft1_0 = tree.getChild("root_0").getChild("body_base_0").getChild("legleft1_0");
        head1_0 = tree.getChild("root_0").getChild("body_base_0").getChild("chest_0").getChild("head1_0");
        armright1_0 = tree.getChild("root_0").getChild("body_base_0").getChild("chest_0").getChild("armright1_0");
        chest_0 = tree.getChild("root_0").getChild("body_base_0").getChild("chest_0");
        body_base_0 = tree.getChild("root_0").getChild("body_base_0");
        legleft1_1 = tree.getChild("root_1").getChild("body_base_1").getChild("legleft1_1");
        legright1_1 = tree.getChild("root_1").getChild("body_base_1").getChild("legright1_1");
        chest_1 = tree.getChild("root_1").getChild("body_base_1").getChild("chest_1");
        head1_1 = chest_1.getChild("head1_1");
        body_base_1 = tree.getChild("root_1").getChild("body_base_1");
    }

    @Override
    protected void animate(MotionInput input) {
        float partialRenderTicks = input.partial();
        float frame = input.age();
        float swaySpeed = 0.06f;
        float strokeSpeed = swaySpeed * 0.33f;
        flap(body_base_1, swaySpeed, 0.15f, false, 0, 0, frame, 1f);
        flap(legleft1_1, swaySpeed, 0.15f, true, 0, 0, frame, 1f);
        flap(legright1_1, swaySpeed, 0.15f, true, 0, 0, frame, 1f);
        chest_1.y += Math.sin((frame - 3) * swaySpeed * 2) * 0.25;
        flap(head1_1, swaySpeed * 4, 0.075f, false, 0, 0, frame, 1f);
        flap(body_base_0, swaySpeed, 0.15f, false, 0, 0, frame, 1f);
        flap(legleft1_0, swaySpeed, 0.15f, true, 0, 0, frame, 1f);
        flap(legright1_0, swaySpeed, 0.15f, true, 0, 0, frame, 1f);
        chest_0.y += Math.sin((frame - 3) * swaySpeed * 2) * 0.25;
        flap(head1_0, swaySpeed * 4, 0.075f, false, 0, 0, frame, 1f);
        swing(armright1_0, strokeSpeed * 4, 0.3f, false, 0, 0, frame, 1f);
        walk(strokestick_0, strokeSpeed * 4, 0.2f, false, 0, 0, frame, 1f);
        flap(strokestick_0, strokeSpeed * 4, 0.4f, true, 0, 0, frame, 1f);
        float disappearFrame = input.value("DisappearTicks", 0F) > 0 ? input.value("DisappearTicks", 0F) + partialRenderTicks : 0;
        body_base_1.y -= 16 * Math.pow(disappearFrame/8f, 1.5);
        body_base_1.yRot += Math.pow(5* disappearFrame/8f, 1.4);
        body_base_0.y -= 16 * Math.pow(disappearFrame/8f, 1.5);
        body_base_0.yRot += Math.pow(5* disappearFrame/8f, 1.4);
    }
}

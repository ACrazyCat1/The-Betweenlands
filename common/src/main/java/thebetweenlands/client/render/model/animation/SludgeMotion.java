package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;

final class SludgeMotion extends ModelMotion {
    private final ModelPart head2;
    private final ModelPart jaw;
    private final ModelPart spine;
    private final ModelPart spinepiece;

    SludgeMotion(ModelPart tree) {
        super(tree);
        head2 = tree.getChild("head2");
        jaw = head2.getChild("jaw");
        spine = head2.getChild("spine");
        spinepiece = spine.getChild("spinepiece");
    }

    @Override
    protected void animate(MotionInput input) {
        float frame = input.age();
        ModelPart[] spineParts = new ModelPart[]{spine, spinepiece};
        float controller = (float) (0.5 * Math.sin(frame * 0.1f) * Math.sin(frame * 0.1f)) + 0.5f;
        head2.y += 1.5f;
        walk(jaw, 1f, 0.3f * controller, false, 0, -0.2f * controller, frame, 1f);
        bob(head2, 0.5f, 1f * controller, false, frame, 1f);
        chainWave(spineParts, 0.5f, 0.2f * controller, -2, frame, 1f);
        chainFlap(spineParts, 0.25f, 0.4f * controller, -2, frame, 1f);
        head2.x += 2 * Math.sin(frame * 0.25) * controller;
        flap(head2, 0.25f, 0.2f * controller, false, 0, 0, frame, 1f);
    }
}

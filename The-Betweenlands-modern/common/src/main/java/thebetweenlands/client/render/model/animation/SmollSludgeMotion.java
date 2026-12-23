package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;

final class SmollSludgeMotion extends ModelMotion {
    private final ModelPart skullbase;
    private final ModelPart jaw;

    SmollSludgeMotion(ModelPart tree) {
        super(tree);
        skullbase = tree.getChild("skullbase");
        jaw = tree.getChild("skullbase").getChild("skull2").getChild("jaw");
    }

    @Override
    protected void animate(MotionInput input) {
        float frame = input.age();
        float controller = (float) (0.5 * Math.sin(frame * 0.1f) * Math.sin(frame * 0.1f)) + 0.5f;
        skullbase.y += 1.5f;
        walk(jaw, 1f, 0.3f * controller, false, 0, -0.2f * controller, frame, 1f);
        bob(skullbase, 0.25f, 1f * controller, false, frame, 1f);
        skullbase.x += 1.25F * Math.sin(frame * 0.25) * controller;
        flap(skullbase, 0.25f, 0.2f * controller, false, 0, 0, frame, 1f);
        skullbase.zRot += 0.15f;
    }
}

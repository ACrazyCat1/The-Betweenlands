package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class WormMotion extends ModelMotion {
    private final ModelPart root;
    private final String name;
    private final int segment;

    WormMotion(ModelPart root, String name, int segment) {
        super(root);
        this.root = root;
        this.name = name;
        this.segment = segment;
    }

    @Override
    protected void animate(MotionInput input) {
        float time = input.age() + segment;
        float jaw = Mth.sin(1 + time * 0.5F) * 0.5F;
        if (name.equals("large_sludge_worm")) {
            large(time, jaw);
            return;
        }
        float wave = Mth.sin(1 + time * 0.25F) * 0.125F * input.value("Wibble", 1);
        boolean tiny = name.startsWith("tiny");
        if (name.endsWith("_body")) {
            ModelPart body = root.getChild(tiny ? "dat_detailed_hot_bod" : "body1");
            body.y -= (tiny ? 2 : 0) + 16 * wave;
            body.z -= 32 * wave;
            body.xScale = 1 + wave * 2;
            body.yScale = 1 + wave;
            body.zScale = 1.25F - wave * 1.5F;
        } else if (name.endsWith("_tail")) {
            ModelPart tail = root.getChild(tiny ? "cute_lil_butt" : "butt");
            tail.y -= 1 + 8 * wave;
            tail.z += -1 + 32 * wave;
        } else {
            ModelPart head = root.getChild(tiny ? "head" : "head1");
            head.xRot = input.pitch() * Mth.DEG_TO_RAD;
            head.y -= 1 + 8 * wave;
            head.z += 32 * wave;
            if (tiny) {
                head.getChild("beak_left").yRot = -jaw;
                head.getChild("beak_right").yRot = jaw;
            } else {
                head.getChild("jaw_bottom_left").yRot = -jaw;
                head.getChild("jaw_bottom_right").yRot = jaw;
                head.getChild("mouth_bottom").yRot = -jaw;
                head.getChild("mouth_left").yRot = jaw;
            }
        }
    }

    private void large(float time, float left) {
        float right = Mth.sin(1.1F + time * 0.5F) * 0.5F;
        ModelPart spine = root.getChild("body_base").getChild("spine1");
        ModelPart head = spine.getChild("spine3").getChild("head1");
        ModelPart jaw = head.getChild("head2");
        head.xRot = -0.045553093F - left * 0.1F;
        jaw.getChild("lowerjaw_left").xRot = 0.39184115F + left * 0.8F;
        jaw.getChild("lowerjaw_left").yRot = -0.18203784F - right * 0.2F;
        jaw.getChild("lowerjaw_right").xRot = 0.39184115F + right * 0.8F;
        jaw.getChild("lowerjaw_right").yRot = 0.18203784F + right * 0.2F;
        ModelPart heart = spine.getChild("artery1").getChild("artery2").getChild("artery3").getChild("heart1");
        scale(heart, heartbeat(time));
        scale(heart.getChild("heart2"), heartbeat(time + 15));
    }

    private static float heartbeat(float time) {
        float x = time * 0.15F;
        x -= (float) Math.ceil(x / 2.8F - 0.5F) * 2.8F;
        return 1 + (float) (0.03F * (Math.exp(-(x + 1.4F) * (x + 1.4F) / 0.02F)
                + Math.exp(-(x - 1.4F) * (x - 1.4F) / 0.02F)
                + (3.5F - Math.abs(x / 0.035F) - x) * Math.exp(-(7 * x) * (7 * x) / 2)));
    }
}

package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;

final class GreeblingCoracleMotion extends ModelMotion {
    private final ModelPart leg_left1a;
    private final ModelPart arm_left1a;
    private final ModelPart net_netting1;
    private final ModelPart head_connect;
    private final ModelPart side_rope1;
    private final ModelPart body_base;
    private final ModelPart cloth1b;
    private final ModelPart netrope1b;
    private final ModelPart ear_right;
    private final ModelPart leg_right1a;
    private final ModelPart hook_front;
    private final ModelPart coracle_base;
    private final ModelPart arm_right1b;
    private final ModelPart hook_left;
    private final ModelPart chest;
    private final ModelPart paddle_main;
    private final ModelPart arm_left1b;
    private final ModelPart arm_right1a;
    private final ModelPart net_weightline;
    private final ModelPart net_netting2;
    private final ModelPart jaw;
    private final ModelPart ear_left;
    private final ModelPart net_netting3;
    private final ModelPart netrope1a;
    private final ModelPart cloth1a;

    GreeblingCoracleMotion(ModelPart tree) {
        super(tree);
        leg_left1a = tree.getChild("coracle_base").getChild("body_base").getChild("leg_left1a");
        arm_left1a = tree.getChild("coracle_base").getChild("body_base").getChild("chest").getChild("arm_left1a");
        net_netting1 = tree.getChild("coracle_base").getChild("netrope1a").getChild("netrope1b").getChild("net_ring1").getChild("net_netting1");
        head_connect = tree.getChild("coracle_base").getChild("body_base").getChild("chest").getChild("head_connect");
        side_rope1 = tree.getChild("coracle_base").getChild("side_left").getChild("top_left").getChild("side_rope1");
        body_base = tree.getChild("coracle_base").getChild("body_base");
        cloth1b = tree.getChild("coracle_base").getChild("body_base").getChild("chest").getChild("head_connect").getChild("head_main").getChild("cloth1a").getChild("cloth1b");
        netrope1b = tree.getChild("coracle_base").getChild("netrope1a").getChild("netrope1b");
        ear_right = tree.getChild("coracle_base").getChild("body_base").getChild("chest").getChild("head_connect").getChild("head_main").getChild("ear_right");
        leg_right1a = body_base.getChild("leg_right1a");
        hook_front = tree.getChild("coracle_base").getChild("corner_front_left1a").getChild("rope_fl1").getChild("hook_front");
        coracle_base = tree.getChild("coracle_base");
        arm_right1b = tree.getChild("coracle_base").getChild("body_base").getChild("chest").getChild("arm_right1a").getChild("arm_right1b");
        hook_left = tree.getChild("coracle_base").getChild("corner_back_left1a").getChild("rope_br1").getChild("hook_left");
        chest = body_base.getChild("chest");
        paddle_main = tree.getChild("coracle_base").getChild("body_base").getChild("chest").getChild("arm_left1a").getChild("arm_left1b").getChild("paddle_main");
        arm_left1b = arm_left1a.getChild("arm_left1b");
        arm_right1a = chest.getChild("arm_right1a");
        net_weightline = tree.getChild("coracle_base").getChild("netrope1a").getChild("netrope1b").getChild("net_ring1").getChild("net_weightline");
        net_netting2 = net_netting1.getChild("net_netting2");
        jaw = head_connect.getChild("jaw");
        ear_left = tree.getChild("coracle_base").getChild("body_base").getChild("chest").getChild("head_connect").getChild("head_main").getChild("ear_left");
        net_netting3 = net_netting2.getChild("net_netting3");
        netrope1a = coracle_base.getChild("netrope1a");
        cloth1a = tree.getChild("coracle_base").getChild("body_base").getChild("chest").getChild("head_connect").getChild("head_main").getChild("cloth1a");
    }

    @Override
    protected void animate(MotionInput input) {
        living(input);
        float rotationYaw = input.yaw();
        float rotationPitch = input.pitch();
        faceTarget(head_connect, 1, rotationYaw, rotationPitch);
    }

    private void living(MotionInput input) {
        float swing = input.swing();
        float speed = input.speed();
        float frame = input.age();
        if (input.value("SinkTicks", 0F) > 10) {
            body_base.visible = false;
        }
        else {
            body_base.visible = true;
        }
        if ((!input.flag("Submerged"))) {
            bob(coracle_base, 0.1f, 0.2f, false, frame, 1f);
            walk(coracle_base, 0.06f, 0.05f, false, 0, 0, frame, 1f);
            swing(coracle_base, 0.08f, 0.05f, false, 0.3f, 0, frame, 1f);
            flap(coracle_base, 0.04f, 0.05f, false, 1.2f, 0, frame, 1f);
            walk(netrope1a, 0.06f, 0.05f, true, 0, -0.025f, frame, 1f);
            swing(netrope1a, 0.08f, 0.05f, true, 0.3f, 0, frame, 1f);
            flap(netrope1a, 0.04f, 0.05f, true, 1.2f, 0, frame, 1f);
            walk(body_base, 0.06f, 0.05f, true, 0, 0, frame, 1f);
            swing(body_base, 0.08f, 0.05f, true, 0.3f, 0, frame, 1f);
            flap(body_base, 0.04f, 0.05f, true, 1.2f, 0, frame, 1f);
            ModelPart netting[] = {netrope1a, netrope1b, net_netting1, net_netting2, net_netting3};
            float offsetAmount = 1.2f;
            for (int i = 0; i < netting.length; i++) {
                walk(netting[i], 0.08f, 0.05f, false, 2 - offsetAmount * i, 0, frame, 1f);
                swing(netting[i], 0.06f, 0.05f, false, 1.8f - offsetAmount * i, 0, frame, 1f);
                flap(netting[i], 0.05f, 0.05f, false, 1.3f - offsetAmount * i, 0, frame, 1f);
            }
            walk(net_weightline, 0.08f, 0.15f, false, 2 - offsetAmount * 2, 0, frame, 1f);
            swing(net_weightline, 0.06f, 0.15f, false, 1.8f - offsetAmount * 2, 0, frame, 1f);
            flap(net_weightline, 0.05f, 0.15f, false, 1.3f - offsetAmount * 2, 0, frame, 1f);
            walk(hook_front, 0.16f, 0.1f + (float) Math.sin(frame * 0.04f) * 0.1f, false, 0, 0, frame, 1f);
            walk(hook_left, 0.16f, 0.1f + (float) Math.sin(frame * 0.04f + 0.6) * 0.1f, false, 1.7f, 0, frame, 1f);
            flap(side_rope1, 0.08f, 0.15f, false, 2.3f, 0, frame, 1f);
            walk(chest, 0.1f, 0.05f, false, 1, 0, frame, 1f);
            walk(head_connect, 0.1f, 0.05f, true, 1, 0, frame, 1f);
            walk(jaw, 0.1f, 0.05f, true, 1, -0.2f, frame, 1f);
            walk(cloth1a, 0.1f, 0.05f, false, 1.5f, 0.025f, frame, 1f);
            walk(cloth1b, 0.1f, 0.05f, false, 1f, 0.025f, frame, 1f);
            float globalDegree = 0.6f;
            float globalSpeed = 1.4f;
            walk(body_base, 0.15f * globalSpeed, 0.3f * globalDegree, false, 0, 0.9f, swing, speed);
            walk(leg_left1a, 0.15f * globalSpeed, 0.3f * globalDegree, true, 0, -0.2f, swing, speed);
            walk(leg_right1a, 0.15f * globalSpeed, 0.3f * globalDegree, true, 0, -0.2f, swing, speed);
            walk(arm_left1a, 0.15f * globalSpeed, 0.3f * globalDegree, true, 0, -0.2f, swing, speed);
            walk(arm_right1a, 0.15f * globalSpeed, 0.3f * globalDegree, true, 0, -0.2f, swing, speed);
            walk(head_connect, 0.15f * globalSpeed, 0.25f * globalDegree, true, 0, -0.2f, swing, speed);
            walk(chest, 0.15f * globalSpeed, 0.3f * globalDegree, false, -1f, 0, swing, speed);
            walk(arm_right1a, 0.15f * globalSpeed, 0.3f * globalDegree, true, -1f, 0, swing, speed);
            walk(arm_left1a, 0.15f * globalSpeed, 0.3f * globalDegree, true, -1f, 0, swing, speed);
            walk(head_connect, 0.15f * globalSpeed, 0.25f * globalDegree, true, -1f, 0, swing, speed);
            walk(arm_left1a, 0.15f * globalSpeed, 0.8f * globalDegree, false, 2.5f, 0.4f, swing, speed);
            walk(arm_left1b, 0.15f * globalSpeed, 0.8f * globalDegree, true, 2.5f - 0.8f, 0.2f, swing, speed);
            float paddleDelay = -0.4f;
            flap(paddle_main, 0.15f * globalSpeed, 0.45f * globalDegree, false, 2.5f - 0.8f + paddleDelay, -0.1f, swing, speed);
            flap(arm_left1a, 0.15f * globalSpeed, 0.4f * globalDegree, false, 2.5f - 0.8f + paddleDelay, 0.3f, swing, speed);
            flap(chest, 0.15f * globalSpeed, 0.4f * globalDegree, false, 2.5f - 1.3f + paddleDelay, 0f, swing, speed);
            flap(head_connect, 0.15f * globalSpeed, 0.4f * globalDegree, true, 2.5f - 1.3f + paddleDelay, 0f, swing, speed);
            swing(paddle_main, 0.15f * globalSpeed, 0.2f * globalDegree, true, -0.5f + paddleDelay, -0.2f, swing, speed);
            swing(chest, 0.15f * globalSpeed, 0.6f * globalDegree, false, 2.5f + paddleDelay, -0.2f, swing, speed);
            swing(head_connect, 0.15f * globalSpeed, 0.6f * globalDegree, true, 2.5f + paddleDelay, -0.2f, swing, speed);
            flap(body_base, 0.15f * globalSpeed, 0.1f * globalDegree, false, 2.5f + paddleDelay, -0.7f, swing, speed);
            flap(chest, 0.15f * globalSpeed, 0.1f * globalDegree, false, 2.5f + paddleDelay, 0.4f, swing, speed);
            flap(leg_left1a, 0.15f * globalSpeed, 0.1f * globalDegree, true, 2.5f + paddleDelay, 0.4f, swing, speed);
            flap(leg_right1a, 0.15f * globalSpeed, 0.1f * globalDegree, true, 2.5f + paddleDelay, 0.4f, swing, speed);
            walk(arm_right1a, 0.15f * globalSpeed, 0.7f * globalDegree, false, 2.5f + paddleDelay, 0.25f, swing, speed);
            walk(arm_right1b, 0.15f * globalSpeed, 1.0f * globalDegree, true, 2.5f - 0.9f + paddleDelay, -0.2f, swing, speed);
            walk(arm_right1b, 0.15f * globalSpeed, 0.3f * globalDegree, false, 2.5f + paddleDelay, 0f, swing, speed);
            swing(arm_right1a, 0.15f * globalSpeed, 0.5f * globalDegree, true, 2.5f + paddleDelay, 0.4f, swing, speed);
            flap(arm_right1a, 0.15f * globalSpeed, 0.6f * globalDegree, false, 2.5f - 0.8f + paddleDelay, 0f, swing, speed);
            flap(arm_right1b, 0.15f * globalSpeed, 0.4f * globalDegree, true, 2.5f + paddleDelay, -0.2f, swing, speed);
            arm_right1a.z += (float) Math.cos((swing + 2.5f + 0.8f + paddleDelay) * 0.15 * globalSpeed) * globalDegree * speed + 0.2f;
            walk(cloth1a, 0.15f * globalSpeed, 0.3f * globalDegree, false, 2.5f + paddleDelay, 0.3f, swing, speed);
            walk(cloth1b, 0.15f * globalSpeed, 0.3f * globalDegree, false, 2.5f - 1f + paddleDelay, 0.25f, swing, speed);
            flap(ear_left, 0.3f * globalSpeed, 0.1f * globalDegree, false, 2.5f - 1f + paddleDelay, 0f, swing, speed);
            flap(ear_right, 0.3f * globalSpeed, 0.1f * globalDegree, true, 2.5f - 1f + paddleDelay, 0f, swing, speed);
            body_base.z -= 1 * speed;
        }
    }
}

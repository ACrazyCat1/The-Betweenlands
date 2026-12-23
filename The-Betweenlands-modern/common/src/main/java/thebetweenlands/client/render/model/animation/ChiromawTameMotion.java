package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import thebetweenlands.common.entity.mobs.EntityChiromawTame;

final class ChiromawTameMotion extends ModelMotion {
    private final ModelPart leg_left1;
    private final ModelPart head_base;
    private final ModelPart lil_tail2;
    private final ModelPart body_base;
    private final ModelPart lil_tail3;
    private final ModelPart head_jaw1;
    private final ModelPart lil_tail1;
    private final ModelPart leg_right2;
    private final ModelPart leg_left2;
    private final ModelPart leg_right1;
    private final ModelPart arm_right1;
    private final ModelPart arm_right2;
    private final ModelPart arm_left1;
    private final ModelPart arm_left2;

    ChiromawTameMotion(ModelPart tree) {
        super(tree);
        leg_left1 = tree.getChild("body_base").getChild("body_buttpart").getChild("leg_left1");
        head_base = tree.getChild("body_base").getChild("neck").getChild("head_base");
        lil_tail2 = tree.getChild("body_base").getChild("body_buttpart").getChild("lil_tail1").getChild("lil_tail2");
        body_base = tree.getChild("body_base");
        lil_tail3 = lil_tail2.getChild("lil_tail3");
        head_jaw1 = head_base.getChild("head_jaw1");
        lil_tail1 = tree.getChild("body_base").getChild("body_buttpart").getChild("lil_tail1");
        leg_right2 = tree.getChild("body_base").getChild("body_buttpart").getChild("leg_right1").getChild("leg_right2");
        leg_left2 = leg_left1.getChild("leg_left2");
        leg_right1 = tree.getChild("body_base").getChild("body_buttpart").getChild("leg_right1");
        arm_right1 = body_base.getChild("arm_right1");
        arm_right2 = arm_right1.getChild("arm_right2");
        arm_left1 = body_base.getChild("arm_left1");
        arm_left2 = arm_left1.getChild("arm_left2");
    }

    @Override
    protected void animate(MotionInput input) {
        float flap = Mth.sin((input.age()) * 0.5F) * 0.6F;
        float flapSlower = Mth.sin((input.age()) * 0.125F) * 0.1F;
        if (input.flag("Sitting") || input.riding()) {
            float wingRaised = (input.entity() instanceof EntityChiromawTame pet
                    ? pet.raisedWings(input.partial()) : input.value("RaisedWings", 0F)) / 2.5F;
            float wingFlapRaised = wingRaised;
            float wingFlapTicks = input.entity() instanceof EntityChiromawTame pet
                    ? pet.wingTicks(input.partial()) : input.value("WingTicks", 0F);
            if (wingFlapTicks > 1) {
                float wingSwing = (20 - wingFlapTicks) / 5.0f;
                wingSwing = 1.0f / (1.0f + (float)Math.exp(3 - wingSwing * 6));
                wingFlapRaised = Math.max(0.0f, wingRaised - wingSwing);
            } else if (wingFlapTicks == 1) {
                wingFlapRaised = 0.0f;
            }
            arm_right1.zRot = 0.5462880558742251F;
            arm_right2.zRot = 0F;
            arm_left1.zRot = -0.5462880558742251F;
            arm_left2.zRot = 0;
            arm_right1.yRot = 0.9091106186954104F;
            arm_right2.yRot = 0F;
            arm_left1.yRot = -0.9091106186954104F;
            arm_left2.yRot = 0;
            float globalSpeed = 1F;
            float globalDegree = 1F;
            float frame = wingFlapRaised * 6;
            swing(arm_right1, globalSpeed * 0.5f, globalDegree * 1.1f, false, 2.8f, 0.5f, frame, 1F);
            flap(arm_right2, globalSpeed * 0.5f, globalDegree * 0.8f, false, 2.0f, 0f, frame, 1F);
            swing(arm_left1, globalSpeed * 0.5f, globalDegree * 1.1f, true, 2.8f, -0.5f, frame, 1F);
            flap(arm_left2, globalSpeed * 0.5f, globalDegree * 0.8f, true, 2.0f, 0f, frame, 1F);
            walk(arm_right1, globalSpeed * 0.5f, globalDegree * 0.6f * 0.7f, true, 1.2f, 0.15f, frame, 1F);
            walk(arm_right2, globalSpeed * 0.5f, globalDegree * 1.2f * 0.7f, false, 1.2f, -0.9f, frame, 1F);
            walk(arm_left1, globalSpeed * 0.5f, globalDegree * 0.6f * 0.7f, true, 1.2f, 0.15f, frame, 1F);
            walk(arm_left2, globalSpeed * 0.5f, globalDegree * 1.2f * 0.7f, false, 1.2f, -0.9f, frame, 1F);
            globalSpeed = 0.1f;
            globalDegree = 0.1f;
            frame = input.age();
            swing(arm_right1, globalSpeed * 0.5f, globalDegree * 1.1f, false, 2.8f, 0, frame, 1F);
            flap(arm_right2, globalSpeed * 0.5f, globalDegree * 0.8f, false, 2.0f, 0, frame, 1F);
            swing(arm_left1, globalSpeed * 0.5f, globalDegree * 1.1f, true, 2.8f, 0, frame, 1F);
            flap(arm_left2, globalSpeed * 0.5f, globalDegree * 0.8f, true, 2.0f, 0, frame, 1F);
            leg_right1.xRot = -2.276432943376204F;
            leg_left1.xRot = -2.276432943376204F;
            lil_tail1.xRot = 0.27314402793711257F;
            lil_tail2.xRot = 0.36425021489121656F;
            lil_tail3.xRot = 0.40980330836826856F;
            lil_tail1.xRot = 0.27314402793711257F;
            lil_tail2.xRot = 0.36425021489121656F;
            lil_tail3.xRot = 0.40980330836826856F;
            head_jaw1.xRot = 0.9560913642424937F - flapSlower;
            head_base.xRot = 0.091106186954104F;
            float stance = wingRaised * 0.6f;
            leg_right2.zRot -= stance * 2;
            leg_left2.zRot += stance * 2;
            leg_right2.xRot -= stance * 1.5f;
            leg_left2.xRot -= stance * 1.5f;
            leg_right2.yRot -= stance * 0.15f;
            leg_left2.yRot += stance * 0.15f;
            head_base.xRot -= stance;
            body_base.xRot += stance;
            body_base.y += stance * 3;
            body_base.z -= stance * 3 + 3;
        } else {
            arm_right1.zRot = 0.5462880558742251F;
            arm_right2.zRot = 0F;
            arm_left1.zRot = -0.5462880558742251F;
            arm_left2.zRot = 0;
            arm_right1.yRot = 0.9091106186954104F;
            arm_right2.yRot = 0F;
            arm_left1.yRot = -0.9091106186954104F;
            arm_left2.yRot = 0;
            float globalSpeed = 1F;
            float globalDegree = 1F;
            float frame = input.age();
            swing(arm_right1, globalSpeed * 0.5f, globalDegree * 1.1f, false, 2.8f, 0.5f, frame, 1F);
            flap(arm_right2, globalSpeed * 0.5f, globalDegree * 0.8f, false, 2.0f, 0f, frame, 1F);
            swing(arm_left1, globalSpeed * 0.5f, globalDegree * 1.1f, true, 2.8f, -0.5f, frame, 1F);
            flap(arm_left2, globalSpeed * 0.5f, globalDegree * 0.8f, true, 2.0f, 0f, frame, 1F);
            walk(arm_right1, globalSpeed * 0.5f, globalDegree * 0.6f * 0.7f, true, 1.2f, 0.15f, frame, 1F);
            walk(arm_right2, globalSpeed * 0.5f, globalDegree * 1.2f * 0.7f, false, 1.2f, -0.9f, frame, 1F);
            walk(arm_left1, globalSpeed * 0.5f, globalDegree * 0.6f * 0.7f, true, 1.2f, 0.15f, frame, 1F);
            walk(arm_left2, globalSpeed * 0.5f, globalDegree * 1.2f * 0.7f, false, 1.2f, -0.9f, frame, 1F);
            leg_right1.xRot = -2.276432943376204F + flap * 0.5F;
            leg_left1.xRot = -2.276432943376204F + flap * 0.5F;
            lil_tail1.xRot = 0.27314402793711257F + flap * 0.5F;
            lil_tail2.xRot = 0.36425021489121656F + flap * 0.25F;
            lil_tail3.xRot = 0.40980330836826856F + flap * 0.125F;
            head_jaw1.xRot = 0.9560913642424937F - flap * 0.5F;
            head_base.xRot = -0.698132F;
        }
    }
}

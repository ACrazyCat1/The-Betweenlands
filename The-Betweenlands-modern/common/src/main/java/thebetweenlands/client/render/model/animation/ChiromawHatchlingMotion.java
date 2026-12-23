package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import thebetweenlands.common.entity.mobs.EntityChiromawHatchling;

final class ChiromawHatchlingMotion extends ModelMotion {
    private final ModelPart arm_right2;
    private final ModelPart neck;
    private final ModelPart arm_left2;
    private final ModelPart head1;
    private final ModelPart jaw;
    private final ModelPart arm_left1;
    private final ModelPart arm_right1;
    private final ModelPart chiromaw_base;

    ChiromawHatchlingMotion(ModelPart tree) {
        super(tree);
        arm_right2 = tree.getChild("chiromaw_base").getChild("chiromaw_body").getChild("arm_right1").getChild("arm_right2");
        neck = tree.getChild("chiromaw_base").getChild("chiromaw_body").getChild("neck");
        arm_left2 = tree.getChild("chiromaw_base").getChild("chiromaw_body").getChild("arm_left1").getChild("arm_left2");
        head1 = neck.getChild("head1");
        jaw = tree.getChild("chiromaw_base").getChild("chiromaw_body").getChild("neck").getChild("head1").getChild("head2").getChild("jaw");
        arm_left1 = tree.getChild("chiromaw_base").getChild("chiromaw_body").getChild("arm_left1");
        arm_right1 = tree.getChild("chiromaw_base").getChild("chiromaw_body").getChild("arm_right1");
        chiromaw_base = tree.getChild("chiromaw_base");
    }

    @Override
    protected void animate(MotionInput input) {
        float globalSpeed = 1F;
        float globalDegree = 0.5F;
        float frame = input.age();
        float flap = Mth.sin((frame) * 0.5F) * 0.6F;
        float smoother = input.value("Rise", 40F);
        float smootherFeed = input.value("FeedYaw", 0F);
        float smootherHead = input.pitch();
        chiromaw_base.yRot = convertDegtoRad(smootherFeed);
        if (!input.flag("Transforming")) {
            head1.xRot = convertDegtoRad(-43.5F + smootherHead * 1.5F);
            jaw.xRot = convertDegtoRad(4F + smoother * 1.5F);
            arm_right1.xRot = convertDegtoRad(-23.5F + smoother);
            arm_left1.xRot = convertDegtoRad(-23.5F + smoother);
            arm_right2.xRot = convertDegtoRad(-92F + smoother);
            arm_left2.xRot = convertDegtoRad(-92F + smoother);
            arm_right1.yRot = convertDegtoRad(-20F - smootherHead * 1.5F);
            arm_left1.yRot = convertDegtoRad(20F + smootherHead * 1.5F);
            arm_right2.yRot = convertDegtoRad(60F - smootherHead * 1.5F);
            arm_left2.yRot = convertDegtoRad(-60F + smootherHead * 1.5F);
            float armTicks = input.value("ArmTicks", input.entity() instanceof EntityChiromawHatchling mob ? mob.armTicks() : 0);
            if (armTicks > 0 || input.flag("FlapArms")) {
                flap(arm_right2, globalSpeed, globalDegree * 0.25f, false, 2.0f, 0f, armTicks, 1F);
                flap(arm_left2, globalSpeed, globalDegree * 0.25f, true, 2.0f, 0f, armTicks, 1F);
                flap(arm_right1, globalSpeed, globalDegree * 0.25f, false, 2.0f, 0f, armTicks, 1F);
                flap(arm_left1, globalSpeed, globalDegree * 0.25f, true, 2.0f, 0f, armTicks, 1F);
            }
            if (input.value("Rise", 40F) >= 40 - 20 && input.flag("Hungry")) {
                neck.yRot = 0F + flap;
                walk(arm_right2, globalSpeed * 0.5f, globalDegree * 0.5f, false, 2.0f, 0f, frame, 1F);
                walk(arm_left2, globalSpeed * 0.5f, globalDegree * 0.5f, false, 2.0f, 0f, frame, 1F);
            } else {
                neck.yRot = 0F;
            }
            if (input.flag("Chewing")) {
                swing(jaw, globalSpeed * 0.75f, globalDegree * 0.5f, false, 2.0f, 0f, frame / ((float) Math.PI), 1F);
                walk(jaw, globalSpeed * 0.5f, globalDegree * 0.5f, false, 2.0f, -0.75f, frame, 1F);
            } else if (!input.flag("Hungry") && input.value("Rise", 40F) >= 40)
            walk(jaw, globalSpeed * 0.125f, globalDegree * 0.5f, false, 2.0f, -0.75f, frame, 1F);
        }
        if (input.flag("Transforming")) {
            flap(arm_right1, globalSpeed * 0.5f, globalDegree * 1f, false, 2.0f, 0f, frame, 1F);
            flap(arm_left1, globalSpeed * 0.5f, globalDegree * 1f, true, 2.0f, 0f, frame, 1F);
            flap(arm_right2, globalSpeed * 0.5f, globalDegree * 1f, false, 2.0f, 0f, frame, 1F);
            flap(arm_left2, globalSpeed * 0.5f, globalDegree * 1f, true, 2.0f, 0f, frame, 1F);
            swing(arm_right1, globalSpeed * 0.5f, globalDegree * 1.1f, false, 2.8f, 0.5f, frame, 1F);
            swing(arm_left1, globalSpeed * 0.5f, globalDegree * 1.1f, true, 2.8f, -0.5f, frame, 1F);
            walk(jaw, globalSpeed * 0.125f, globalDegree * 0.5f, false, 2.0f, 0f, frame, 1F);
        }
    }
}

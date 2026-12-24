package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class OlmMotion extends ModelMotion {
    private final ModelPart leg_back_right1a;
    private final ModelPart head2;
    private final ModelPart tail2_fin;
    private final ModelPart tail3_fin;
    private final ModelPart leg_front_left1b;
    private final ModelPart tail3;
    private final ModelPart snout;
    private final ModelPart tail2;
    private final ModelPart tail4_fin;
    private final ModelPart leg_back_right1b;
    private final ModelPart body2;
    private final ModelPart body4;
    private final ModelPart gills_left1a;
    private final ModelPart leg_back_left1a;
    private final ModelPart body3;
    private final ModelPart gills_top;
    private final ModelPart gills_left1b;
    private final ModelPart leg_front_right1b;
    private final ModelPart leg_front_right1a;
    private final ModelPart tail4;
    private final ModelPart body_main;
    private final ModelPart tail1;
    private final ModelPart leg_front_left1a;
    private final ModelPart gills_right1b;
    private final ModelPart leg_back_left1b;
    private final ModelPart head1;
    private final ModelPart gills_right1a;
    private final ModelPart[] parts;

    OlmMotion(ModelPart tree) {
        super(tree);
        leg_back_right1a = tree.getChild("body_main").getChild("leg_back_right1a");
        head2 = tree.getChild("body_main").getChild("body2").getChild("body3").getChild("body4").getChild("head1").getChild("head2");
        tail2_fin = tree.getChild("body_main").getChild("tail1").getChild("tail2").getChild("tail2_fin");
        tail3_fin = tree.getChild("body_main").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail3_fin");
        leg_front_left1b = tree.getChild("body_main").getChild("body2").getChild("body3").getChild("body4").getChild("leg_front_left1a").getChild("leg_front_left1b");
        tail3 = tree.getChild("body_main").getChild("tail1").getChild("tail2").getChild("tail3");
        snout = head2.getChild("snout");
        tail2 = tree.getChild("body_main").getChild("tail1").getChild("tail2");
        tail4_fin = tree.getChild("body_main").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4").getChild("tail4_fin");
        leg_back_right1b = leg_back_right1a.getChild("leg_back_right1b");
        body2 = tree.getChild("body_main").getChild("body2");
        body4 = tree.getChild("body_main").getChild("body2").getChild("body3").getChild("body4");
        gills_left1a = tree.getChild("body_main").getChild("body2").getChild("body3").getChild("body4").getChild("head1").getChild("gills_left1a");
        leg_back_left1a = tree.getChild("body_main").getChild("leg_back_left1a");
        body3 = body2.getChild("body3");
        gills_top = head2.getChild("gills_top");
        gills_left1b = gills_left1a.getChild("gills_left1b");
        leg_front_right1b = tree.getChild("body_main").getChild("body2").getChild("body3").getChild("body4").getChild("leg_front_right1a").getChild("leg_front_right1b");
        leg_front_right1a = body4.getChild("leg_front_right1a");
        tail4 = tail3.getChild("tail4");
        body_main = tree.getChild("body_main");
        tail1 = body_main.getChild("tail1");
        leg_front_left1a = body4.getChild("leg_front_left1a");
        gills_right1b = tree.getChild("body_main").getChild("body2").getChild("body3").getChild("body4").getChild("head1").getChild("gills_right1a").getChild("gills_right1b");
        leg_back_left1b = leg_back_left1a.getChild("leg_back_left1b");
        head1 = body4.getChild("head1");
        gills_right1a = head1.getChild("gills_right1a");
        parts = new ModelPart[]{body_main, body2, tail1, leg_back_left1a, leg_back_right1a, body3, body4, head1, leg_front_left1a, leg_front_right1a, head2, gills_left1a, gills_right1a, snout, gills_top, gills_left1b, gills_right1b, leg_front_left1b, leg_front_right1b, tail2, tail3, tail2_fin, tail4, tail3_fin, tail4_fin, leg_back_left1b, leg_back_right1b};
    }

    @Override
    protected void animate(MotionInput input) {
        living(input);
        float headPitch = input.pitch();
        head1.xRot = (float)Mth.clamp(Math.toRadians(headPitch), -5, 5);
    }

    private void living(MotionInput input) {
        float swing = input.swing();
        float speed = input.speed();
        float globalDegree = -0.5F;
        float rippleSpeed = -1F;
        float frame = input.age();
        swing(gills_left1a, rippleSpeed * 0.125F, globalDegree * 0.5F, true, 0F, 0F, frame, 1F);
        swing(gills_right1a, rippleSpeed * 0.125F, globalDegree * 0.5F, false, 0F, 0F, frame, 1F);
        walk(gills_top, rippleSpeed * 0.125F, globalDegree * 0.5F, false, 0F, 0F, frame, 1F);
        chainSwing(parts, rippleSpeed * 0.5F, globalDegree, 1.5F, swing, speed);
        chainFlap(parts, rippleSpeed, -globalDegree * 0.25F, 1.5F,  swing, speed);
        swing(leg_back_left1a, rippleSpeed, globalDegree * 3F, true, 1F, 0F, swing, speed);
        swing(leg_back_right1a, rippleSpeed, globalDegree * 3F, true, 1F, 0F, swing, speed);
        swing(leg_front_left1a, rippleSpeed, globalDegree * 3F, false, 1F, 0F, swing, speed);
        swing(leg_front_right1a, rippleSpeed, globalDegree * 3F, false, 1F, 0F, swing, speed);
    }
}

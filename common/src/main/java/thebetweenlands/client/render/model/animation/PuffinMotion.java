package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class PuffinMotion extends ModelMotion {
    private final ModelPart leg_left1;
    private final ModelPart leg_right2;
    private final ModelPart leg_right1;
    private final ModelPart tailfeather_right1;
    private final ModelPart beak1a;
    private final ModelPart cutehead;
    private final ModelPart body3;
    private final ModelPart tail1;
    private final ModelPart leg_left2;
    private final ModelPart tailfeather_left2;
    private final ModelPart body2;
    private final ModelPart wingright1;
    private final ModelPart beak2;
    private final ModelPart body1;
    private final ModelPart neck;
    private final ModelPart beak1b;
    private final ModelPart wingleft1;
    private final ModelPart wingright2;
    private final ModelPart tailfeather_left1;
    private final ModelPart wingleft2;
    private final ModelPart tailfeather_right2;

    PuffinMotion(ModelPart tree) {
        super(tree);
        leg_left1 = tree.getChild("body1").getChild("body2").getChild("leg_left1");
        leg_right2 = tree.getChild("body1").getChild("body2").getChild("leg_right1").getChild("leg_right2");
        leg_right1 = tree.getChild("body1").getChild("body2").getChild("leg_right1");
        tailfeather_right1 = tree.getChild("body1").getChild("body2").getChild("body3").getChild("tailfeather_right1");
        beak1a = tree.getChild("body1").getChild("neck").getChild("cutehead").getChild("beak1a");
        cutehead = tree.getChild("body1").getChild("neck").getChild("cutehead");
        body3 = tree.getChild("body1").getChild("body2").getChild("body3");
        tail1 = body3.getChild("tail1");
        leg_left2 = leg_left1.getChild("leg_left2");
        tailfeather_left2 = tree.getChild("body1").getChild("body2").getChild("body3").getChild("tailfeather_left1").getChild("tailfeather_left2");
        body2 = tree.getChild("body1").getChild("body2");
        wingright1 = tree.getChild("body1").getChild("wingright").getChild("wingright1");
        beak2 = cutehead.getChild("beak2");
        body1 = tree.getChild("body1");
        neck = body1.getChild("neck");
        beak1b = beak1a.getChild("beak1b");
        wingleft1 = tree.getChild("body1").getChild("wingleft").getChild("wingleft1");
        wingright2 = wingright1.getChild("wingright2");
        tailfeather_left1 = body3.getChild("tailfeather_left1");
        wingleft2 = wingleft1.getChild("wingleft2");
        tailfeather_right2 = tailfeather_right1.getChild("tailfeather_right2");
    }

    @Override
    protected void animate(MotionInput input) {
        living(input);
        float limbSwing = input.swing();
        float limbSwingAngle = input.speed();
        if (!(!input.grounded())) {
            body1.xRot = 0.4553564018453205F + Mth.cos(limbSwing + (float) Math.PI) * 0.5F * limbSwingAngle;
            neck.xRot = -0.8651597102135892F - Mth.cos(limbSwing + (float) Math.PI) * 0.5F * limbSwingAngle;
            leg_left1.xRot = -0.7740535232594852F + Mth.sin(limbSwing + (float) Math.PI) * 1F * limbSwingAngle;
            leg_right1.xRot = -0.7740535232594852F + Mth.sin(limbSwing + (float) Math.PI) * 1F * limbSwingAngle;
            leg_left2.xRot = 0 + Mth.sin(limbSwing + (float) Math.PI) * 1F * limbSwingAngle;
            leg_right2.xRot = 0 + Mth.sin(limbSwing + (float) Math.PI) * 1F * limbSwingAngle;
            tail1.xRot = 0 + Mth.cos(limbSwing + (float) Math.PI) * 0.5F * limbSwingAngle;
            tailfeather_left1.xRot = 0 + Mth.cos(limbSwing + (float) Math.PI) * 0.5F * limbSwingAngle;
            tailfeather_right1.xRot = 0 + Mth.cos(limbSwing + (float) Math.PI) * 0.5F * limbSwingAngle;
        }
    }

    private void living(MotionInput input) {
        float globalSpeed = 1F;
        float globalDegree = 0.5F;
        float rippleSpeed = 1F;
        float flapFrame = input.age();
        beginBlend();
        float landingPercent = input.value("Landing", 0F);
        float divingPercent = input.value("Diving", 0F);
        float flyingPercent = Math.max(0, 1.0f - divingPercent- landingPercent);
        class FlyingPose {
            public void apply(float globalSpeed, float globalDegree, float rippleSpeed) {
                body1.setRotation(1.0471975511965976F, 0.0F, 0.0F);
                body2.setRotation(0.31869712141416456F, 0.0F, 0.0F);
                body3.setRotation(0F, 0.0F, 0.0F);
                tailfeather_right1.setRotation(0.045553093477052F, 0.0F, 0.08726646259971647F);
                leg_right2.setRotation(1.0471975511965976F, 0.0F, 0.0F);
                wingright2.setRotation(-0.136659280431156F, 0.0F, 0.0F);
                tailfeather_right2.setRotation(0.136659280431156F, 0.0F, 0.0F);
                beak1b.setRotation(-0.22759093446006054F, 0.0F, 0.0F);
                neck.setRotation(-0.8651597102135892F, 0.0F, 0.0F);
                wingleft2.setRotation(-0.136659280431156F, 0.0F, 0.0F);
                leg_left2.setRotation(1.0471975511965976F, 0.0F, 0.0F);
                beak1a.setRotation(0.22759093446006054F, 0.0F, 0.0F);
                beak2.setRotation(0.045553093477052F, 0.0F, 0.0F);
                leg_right1.setRotation(-0.5235987755982988F, 0.18203784098300857F, -0.18203784098300857F);
                wingleft1.setRotation(-1.2217304763960306F, -1.5707963267948966F, -0.3490658503988659F);
                wingright1.setRotation(-1.2217304763960306F, 1.5707963267948966F, 0.3490658503988659F);
                leg_left1.setRotation(-0.5235987755982988F, -0.18203784098300857F, 0.18203784098300857F);
                tailfeather_left2.setRotation(0.136659280431156F, 0.0F, 0.0F);
                cutehead.setRotation(0.40980330836826856F, 0.0F, 0.0F);
                tailfeather_left1.setRotation(0.045553093477052F, 0.0F, -0.08726646259971647F);
                swing(wingright1, input.value("FlapSpeed", 0.5F), globalDegree * 1.2f, false, 2.0f, 0f, flapFrame, 1F);
                swing(wingleft1, input.value("FlapSpeed", 0.5F), globalDegree * 1.2f, true, 2.0f, 0f, flapFrame, 1F);
            }
        }
        class DivingPose {
            public void apply(float globalSpeed, float globalDegree, float rippleSpeed) {
                wingleft2.setRotation(-0.136659280431156F, 0.0F, 0.0F);
                tailfeather_right2.setRotation(0.136659280431156F, 0.0F, 0.0F);
                leg_right1.setRotation(-0.5235987755982988F, 0.18203784098300857F, -0.18203784098300857F);
                body2.setRotation(0.31869712141416456F, 0.0F, 0.0F);
                tailfeather_right1.setRotation(0.045553093477052F, 0.0F, 0.091106186954104F);
                beak1b.setRotation(-0.22759093446006054F, 0.0F, 0.0F);
                cutehead.setRotation(0.091106186954104F, 0.0F, 0.0F);
                leg_left1.setRotation(-0.5235987755982988F, -0.18203784098300857F, 0.18203784098300857F);
                tailfeather_left2.setRotation(0.136659280431156F, 0.0F, 0.0F);
                beak1a.setRotation(0.22759093446006054F, 0.0F, 0.0F);
                beak2.setRotation(0.045553093477052F, 0.0F, 0.0F);
                body1.setRotation(2.276432943376204F, 0.0F, 0.0F);
                tailfeather_left1.setRotation(0.045553093477052F, 0.0F, -0.091106186954104F);
                leg_right2.setRotation(1.0471975511965976F, 0.0F, 0.0F);
                leg_left2.setRotation(1.0471975511965976F, 0.0F, 0.0F);
                wingleft1.setRotation(0.4363323129985824F, -0.13962634015954636F, 0.0F);
                neck.setRotation(-1.0471975511965976F, 0.0F, 0.0F);
                wingright1.setRotation(0.4363323129985824F, 0.13962634015954636F, 0.0F);
                wingright2.setRotation(-0.136659280431156F, 0.0F, 0.0F);
            }
        }
        FlyingPose flyingPose = new FlyingPose();
        DivingPose divingPose = new DivingPose();
        blend(() -> {
            reset();
        }, landingPercent);
        blend(() -> {
            reset();
            flyingPose.apply(globalSpeed, globalDegree, rippleSpeed);
        }, flyingPercent);
        blend(() -> {
            reset();
            divingPose.apply(1.5f, 0.25f, 0);
        }, divingPercent);
        finishBlend();
    }
}

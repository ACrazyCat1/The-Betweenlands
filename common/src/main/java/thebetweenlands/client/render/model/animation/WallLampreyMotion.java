package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;

final class WallLampreyMotion extends ModelMotion {
    private final ModelPart nostril_right1;
    private final ModelPart teeth4;
    private final ModelPart head_front;
    private final ModelPart fancyflap_right1;
    private final ModelPart nostril_left1;
    private final ModelPart teeth1;
    private final ModelPart head_mid;
    private final ModelPart body_base;
    private final ModelPart teeth2;
    private final ModelPart head_base;
    private final ModelPart teeth3;
    private final ModelPart fancyflap_left1;

    WallLampreyMotion(ModelPart tree) {
        super(tree);
        nostril_right1 = tree.getChild("body_base").getChild("head_base").getChild("head_mid").getChild("head_front").getChild("nostril_right1");
        teeth4 = tree.getChild("body_base").getChild("head_base").getChild("head_mid").getChild("head_front").getChild("teeth4");
        head_front = tree.getChild("body_base").getChild("head_base").getChild("head_mid").getChild("head_front");
        fancyflap_right1 = tree.getChild("body_base").getChild("head_base").getChild("head_mid").getChild("fancyflap_right1");
        nostril_left1 = head_front.getChild("nostril_left1");
        teeth1 = tree.getChild("body_base").getChild("head_base").getChild("head_mid").getChild("head_front").getChild("mouthpart_top").getChild("teeth1");
        head_mid = tree.getChild("body_base").getChild("head_base").getChild("head_mid");
        body_base = tree.getChild("body_base");
        teeth2 = tree.getChild("body_base").getChild("head_base").getChild("head_mid").getChild("head_front").getChild("mouthpart_top").getChild("teeth2");
        head_base = body_base.getChild("head_base");
        teeth3 = tree.getChild("body_base").getChild("head_base").getChild("head_mid").getChild("head_front").getChild("mouthpart_top").getChild("teeth3");
        fancyflap_left1 = head_mid.getChild("fancyflap_left1");
    }

    @Override
    protected void animate(MotionInput input) {
        float limbSwing = input.swing();
        float limbSwingAmount = input.speed();
        float hidePercent = input.value("Hidden", 0F);
        float[] relHeadLook = new float[]{input.yaw(), input.pitch()};
        double relYaw = Math.toRadians(relHeadLook[0]) * (1 - hidePercent);
        double relPitch = Math.toRadians(relHeadLook[1]) * (1 - hidePercent);
        relYaw = easeOutCubic(Math.min(Math.PI * 0.7F, Math.abs(relYaw)) / (Math.PI * 0.7F)) * 0.61F * Math.signum(relYaw) / 4.0F;
        relPitch = easeOutCubic(Math.min(Math.PI * 0.7F, Math.abs(relPitch)) / (Math.PI * 0.7F)) * 0.61F * Math.signum(relPitch) / 4.0F;
        body_base.yRot += relYaw;
        head_base.yRot += relYaw;
        head_mid.yRot += relYaw;
        head_front.yRot += relYaw;
        body_base.xRot += relPitch;
        head_base.xRot += relPitch;
        head_mid.xRot += relPitch;
        head_front.xRot += relPitch;
        float frame = input.age();
        bob(body_base, 0.07f, 0.1f, false, frame, 1);
        float walkDrive = frame * 0.15F + limbSwing * limbSwingAmount * 0.25F;
        float walkDegree = 0.05F * (1 - hidePercent);
        float swingDrive = walkDrive * 0.9F + (float)Math.PI / 2.0F;
        float swingDegree = walkDegree * (1 - hidePercent);
        swing(body_base, 1, swingDegree, false, swingDrive, 0, 0, 1);
        swing(head_base, 1, swingDegree, false, swingDrive, 0, 0, 1);
        swing(head_mid, 1, swingDegree, false, swingDrive, 0, 0, 1);
        swing(head_front, 1, swingDegree, false, swingDrive, 0, 0, 1);
        walk(body_base, 1, walkDegree, false, walkDrive, 0, 0, 1);
        walk(head_base, 1, walkDegree, false, walkDrive, 0, 0, 1);
        walk(head_mid, 1, walkDegree, false, walkDrive, 0, 0, 1);
        walk(head_front, 1, walkDegree, false, walkDrive, 0, 0, 1);
        float flapDrive = frame * 0.15F * 3;
        float flapDegree = 0.1F * (1 - hidePercent);
        flap(fancyflap_left1, 1, flapDegree, false, flapDrive, 0, 0, 1);
        flap(fancyflap_right1, 1, flapDegree, true, flapDrive, 0, 0, 1);
        flap(nostril_left1, 1, flapDegree, false, flapDrive + 1.1F, 0, 0, 1);
        flap(nostril_right1, 1, flapDegree, true, flapDrive + 1.1F, 0, 0, 1);
        walk(body_base, 1, (float)Math.pow(hidePercent, 0.9F) * -(float)Math.PI / 2.0F, false, 0, 0, 0, 1);
        body_base.y += Math.pow(hidePercent, 1.5F) * 16;
        teeth1.z += Math.sin(frame) * 0.1F;
        teeth2.z += Math.sin(frame + 0.8F) * 0.1F;
        teeth3.z += Math.sin(frame + 1.6F) * 0.1F;
        teeth4.z += Math.sin(frame + 2.4F) * 0.1F;
    }

    private double easeOutCubic(double t) {
        t -= 1;
        return (t * t * t + 1);
    }
}

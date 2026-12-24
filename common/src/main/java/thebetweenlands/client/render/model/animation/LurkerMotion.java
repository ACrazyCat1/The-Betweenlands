package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class LurkerMotion extends ModelMotion {
    private final ModelPart trunk;
    private final ModelPart head;
    private final ModelPart mandable;
    private final ModelPart lumbarVertebrae;
    private final ModelPart tailFirst;
    private final ModelPart tailSecond;
    private final ModelPart tailThird;
    private final ModelPart forefinLeftProximal;
    private final ModelPart forefinRightProximal;
    private final ModelPart forefinLeftDistal;
    private final ModelPart forefinRightDistal;
    private final ModelPart hindfinLeft;
    private final ModelPart hindfinRight;
    private final ModelPart[] tail;

    LurkerMotion(ModelPart tree) {
        super(tree);
        trunk = tree.getChild("trunk");
        head = trunk.getChild("head");
        mandable = head.getChild("mandable");
        lumbarVertebrae = trunk.getChild("lumbarVertebrae");
        tailFirst = lumbarVertebrae.getChild("tailFirst");
        tailSecond = tailFirst.getChild("tailSecond");
        tailThird = tailSecond.getChild("tailThird");
        forefinLeftProximal = trunk.getChild("forefinLeftProximal");
        forefinRightProximal = trunk.getChild("forefinRightProximal");
        forefinLeftDistal = forefinLeftProximal.getChild("forefinLeftDistal");
        forefinRightDistal = forefinRightProximal.getChild("forefinRightDistal");
        hindfinLeft = trunk.getChild("hindfinLeft");
        hindfinRight = trunk.getChild("hindfinRight");
        tail = new ModelPart[]{lumbarVertebrae, tailFirst, tailSecond, tailThird};
    }

    @Override
    protected void animate(MotionInput input) {
        float swing = input.swing();
        float speed = input.speed();
        float mouthOpen = input.value("Mouth", 0F);
        float yaw = input.value("TailYaw", 0F) * Mth.DEG_TO_RAD * 0.2F;
        float pitch = input.value("TailPitch", 0F) * Mth.DEG_TO_RAD * 0.2F;
        forefinLeftProximal.xRot = Mth.cos(swing * 0.8F - Mth.PI / 8) * speed * 1.5F - 0.2602503F;
        forefinLeftProximal.yRot = Mth.cos(swing * 0.8F) * speed * 1.7F + 0.2230717F;
        forefinLeftProximal.zRot = Mth.sin(swing * 0.8F) * speed * 0.7F + 0.4461433F - speed * 0.7F;
        forefinLeftDistal.yRot = Mth.sin(swing * 0.8F + Mth.PI / 4) * speed * 0.7F + 0.2F;
        hindfinLeft.xRot = Mth.cos(swing * 0.8F - Mth.PI / 2) * speed * 1.0F - 0.260246F + speed * 0.8F;
        hindfinLeft.yRot = Mth.sin(swing * 0.8F - Mth.PI / 2) * speed * 1.2F + 0.4461411F;
        forefinRightProximal.xRot = Mth.cos(swing * 0.8F - Mth.PI / 8) * speed * 1.5F + 0.2602503F;
        forefinRightProximal.yRot = Mth.cos(swing * 0.8F) * speed * 1.7F + 2.918522F;
        forefinRightProximal.zRot = Mth.sin(swing * 0.8F) * speed * 0.7F - 0.4461433F + speed * 0.7F;
        forefinRightDistal.yRot = Mth.sin(swing * 0.8F + Mth.PI / 4) * speed * 0.7F - 0.2F + Mth.PI;
        hindfinRight.xRot = Mth.sin(swing * 0.8F + Mth.PI / 2) * speed * 1.0F - 0.260246F + speed * 0.8F;
        hindfinRight.yRot = Mth.cos(swing * 0.8F + Mth.PI / 2) * speed * 1.2F - 0.4461411F;
        trunk.zRot = Mth.sin(swing * 0.8F) * speed * 0.1F;
        head.zRot = -trunk.zRot;
        head.xRot = -mouthOpen * 0.4F + 0.0743572F;
        mandable.xRot = mouthOpen * 0.4F;
        for (int i = 0; i < tail.length; i++) {
            ModelPart segment = tail[i];
            segment.xRot = tail[i].getInitialPose().xRot + pitch;
            segment.yRot = yaw + Mth.sin(swing * 0.4F - i * 1.6F) * speed * ((i / (float) tail.length * 2 + 0.1F)) * 0.6F;
            segment.zRot = -trunk.zRot / tail.length;
        }
    }
}

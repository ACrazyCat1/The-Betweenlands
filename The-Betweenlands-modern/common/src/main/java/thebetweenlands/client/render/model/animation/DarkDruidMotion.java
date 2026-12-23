package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class DarkDruidMotion extends ModelMotion {
    private final ModelPart rightArm;
    private final ModelPart rightCuff;
    private final ModelPart leftArm;
    private final ModelPart leftCuff;

    DarkDruidMotion(ModelPart tree) {
        super(tree);
        rightArm = tree.getChild("rightArm");
        rightCuff = tree.getChild("rightCuff");
        leftArm = tree.getChild("leftArm");
        leftCuff = tree.getChild("leftCuff");
    }

    @Override
    protected void animate(MotionInput input) {
        float swing = input.swing();
        float speed = input.speed();
        float attackAnimationTime = input.attack();
        float pitch = -Mth.PI / 2 + (input.pitch()) * Mth.DEG_TO_RAD;
        float ticksExisted = input.age();
        rightCuff.xRot = rightArm.xRot = pitch * attackAnimationTime + Mth.cos(swing * 0.6662F + Mth.PI) * 2 * speed * 0.5F * (1 - attackAnimationTime);
        leftCuff.xRot = leftArm.xRot = pitch * attackAnimationTime + Mth.cos(swing * 0.6662F) * 2.0F * speed * 0.5F * (1 - attackAnimationTime);
        rightCuff.xRot = rightArm.xRot += Mth.sin(ticksExisted * 0.4F) * 0.1F * attackAnimationTime;
        leftCuff.xRot = leftArm.xRot += Mth.cos(ticksExisted * 0.4F) * 0.1F * attackAnimationTime;
        rightCuff.zRot = rightArm.zRot = -Mth.sin(ticksExisted * 0.2F) * 0.1F * attackAnimationTime;
        leftCuff.zRot = leftArm.zRot = Mth.cos(ticksExisted * 0.2F) * 0.1F * attackAnimationTime;
    }
}

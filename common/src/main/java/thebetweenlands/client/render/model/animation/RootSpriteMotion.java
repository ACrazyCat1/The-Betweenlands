package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class RootSpriteMotion extends ModelMotion {
    private final ModelPart footright;
    private final ModelPart head;
    private final ModelPart footleft;
    private final ModelPart wobbly_body_base;

    RootSpriteMotion(ModelPart tree) {
        super(tree);
        footright = tree.getChild("wobbly_body_base").getChild("footright");
        head = tree.getChild("wobbly_body_base").getChild("wobbly_body_top").getChild("head");
        footleft = tree.getChild("wobbly_body_base").getChild("footleft");
        wobbly_body_base = tree.getChild("wobbly_body_base");
    }

    @Override
    protected void animate(MotionInput input) {
        float limbSwing = input.swing();
        float limbSwingAmount = input.speed();
        float ageInTicks = input.age();
        float netHeadYaw = input.yaw();
        head.yRot = (float)Math.toRadians(netHeadYaw);
        float wobbleX = Mth.cos(ageInTicks / 11.0F) * 0.08F;
        float wobbleZ = Mth.cos(ageInTicks / 12.0F) * 0.08F;
        footleft.xRot = Mth.cos(limbSwing * 2F) * 1.4F * limbSwingAmount * 0.5F + 0.1F - wobbleX;
        footright.xRot = Mth.cos(limbSwing * 2F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F + 0.1F - wobbleX;
        footleft.zRot = -wobbleZ;
        footright.zRot = -wobbleZ;
        head.xRot = -0.18203784098300857F + wobbleX*2;
        head.zRot = 0.091106186954104F + wobbleZ*2;
        wobbly_body_base.xRot = -0.091106186954104F + wobbleX;
        wobbly_body_base.zRot = wobbleZ;
    }
}

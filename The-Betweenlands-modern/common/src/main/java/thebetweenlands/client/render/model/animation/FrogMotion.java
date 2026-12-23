package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;

final class FrogMotion extends ModelMotion {
    private final ModelPart head;
    private final ModelPart legfrontleft2;
    private final ModelPart torso;
    private final ModelPart legbackleft1;
    private final ModelPart legbackleft2;
    private final ModelPart legbackright2;
    private final ModelPart legbackright1;
    private final ModelPart legfrontright2;
    private final ModelPart legfrontright1;
    private final ModelPart legfrontleft1;

    FrogMotion(ModelPart tree) {
        super(tree);
        head = tree.getChild("head");
        legfrontleft2 = tree.getChild("legfrontleft2");
        torso = tree.getChild("torso");
        legbackleft1 = tree.getChild("legbackleft1");
        legbackleft2 = legbackleft1.getChild("legbackleft2");
        legbackright2 = tree.getChild("legbackright1").getChild("legbackright2");
        legbackright1 = tree.getChild("legbackright1");
        legfrontright2 = tree.getChild("legfrontright2");
        legfrontright1 = tree.getChild("legfrontright1");
        legfrontleft1 = tree.getChild("legfrontleft1");
    }

    @Override
    protected void animate(MotionInput input) {
        living(input);
        float entityTickTime = input.age();
        float rotationYaw = input.yaw();
        float rotationPitch = input.pitch();
        head.yRot = rotationYaw / (180F / (float) Math.PI);
        head.xRot = rotationPitch / (180F / (float) Math.PI) - 0.07435719668865202F + (float) Math.sin(entityTickTime / 8.0F) / 15.0F;
    }

    private void living(MotionInput input) {
        float leapProgress = input.jumpFrame();
        legbackleft1.xRot = -0.296705972839036F;
        legbackright1.xRot = -0.296705972839036F;
        legbackleft2.xRot = 0.45378560551852565F;
        legbackright2.xRot = 0.45378560551852565F;
        legfrontleft1.zRot = -0.3717860877513886F;
        legfrontright1.zRot = 0.37178999185562134F;
        legfrontleft2.zRot = 0.5948578119277954F;
        legfrontright2.zRot = -0.5948606133460999F;
        if (!input.water()) {
            torso.xRot = -0.55F - (float) (Math.sin((input.age()) / 10.0F) + 1) / 35.0F;
            torso.y = 19 + (float) Math.sin((input.age()) / 8.0F) / 15.0F;
            legbackleft1.y = 22;
            legbackright1.y = 22;
            head.y = 19;
            legfrontleft1.y = 20;
            legfrontleft2.y = 20;
            legfrontright1.y = 20;
            legfrontright2.y = 20;
            legbackleft2.xRot = 0.5F;
            legbackright2.xRot = 0.5F;
            if (input.grounded()) {
                legbackleft1.xRot = -0.296705972839036F;
                legbackright1.xRot = -0.296705972839036F;
                legbackleft2.xRot = 0.45378560551852565F;
                legbackright2.xRot = 0.45378560551852565F;
                legfrontleft1.zRot = -0.3717860877513886F;
                legfrontright1.zRot = 0.37178999185562134F;
                legfrontleft2.zRot = 0.5948578119277954F;
                legfrontright2.zRot = -0.5948606133460999F;
            }
        } else {
            torso.xRot = -0.1F - (float) (Math.sin((input.age()) / 10.0F) + 1) / 35.0F;
            torso.y = 19 + (float) Math.sin((input.age()) / 8.0F) / 2.0F;
            legbackleft1.y = 21 + (float) Math.sin((input.age()) / 8.0F) / 2.0F;
            legbackright1.y = 21 + (float) Math.sin((input.age()) / 8.0F) / 2.0F;
            head.y = 19 + (float) Math.sin((input.age()) / 8.0F) / 2.0F;
            legfrontleft1.y = 20 + (float) Math.sin((input.age()) / 8.0F) / 2.0F;
            legfrontleft2.y = 20 + (float) Math.sin((input.age()) / 8.0F) / 2.0F;
            legfrontright1.y = 20 + (float) Math.sin((input.age()) / 8.0F) / 2.0F;
            legfrontright2.y = 20 + (float) Math.sin((input.age()) / 8.0F) / 2.0F;
            legbackleft2.xRot = 0.5F + 0.6F;
            legbackright2.xRot = 0.5F + 0.6F;
        }
        if (!input.grounded() || input.jumpFrame() > 0) {
            if (input.jumpFrame() > 0 && input.jumpFrame() <= 7) {
                legbackleft1.xRot = -0.296705972839036F + 0.15F * leapProgress;
                legbackright1.xRot = -0.296705972839036F + 0.15F * leapProgress;
                legbackleft2.xRot = 0.45378560551852565F + 0.2F * leapProgress;
                legbackright2.xRot = 0.45378560551852565F + 0.2F * leapProgress;
                legfrontleft1.zRot = -0.3717860877513886F - 0.15F * leapProgress;
                legfrontright1.zRot = 0.37178999185562134F + 0.15F * leapProgress;
                legfrontleft2.zRot = 0.5948578119277954F - 0.15F * leapProgress;
                legfrontright2.zRot = -0.5948606133460999F + 0.15F * leapProgress;
            }
            if (input.jumpFrame() > 7 && input.jumpFrame() <= 14) {
                legbackleft1.xRot = -0.296705972839036F + 1.05F - 0.075F * leapProgress;
                legbackright1.xRot = -0.296705972839036F + 1.05F - 0.075F * leapProgress;
                legbackleft2.xRot = 0.45378560551852565F + 1.4F - 0.1F * leapProgress;
                legbackright2.xRot = 0.45378560551852565F + 1.4F - 0.1F * leapProgress;
                legfrontleft1.zRot = -0.3717860877513886F - 1.05F + 0.075F * leapProgress;
                legfrontright1.zRot = 0.37178999185562134F + 1.05F - 0.075F * leapProgress;
                legfrontleft2.zRot = 0.5948578119277954F - 1.05F + 0.075F * leapProgress;
                legfrontright2.zRot = -0.5948606133460999F + 1.05F - 0.075F * leapProgress;
            }
        }
    }
}

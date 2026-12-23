package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;

final class MummyArmMotion extends ModelMotion {
    private final ModelPart armleft2;
    private final ModelPart armleft;

    MummyArmMotion(ModelPart tree) {
        super(tree);
        armleft2 = tree.getChild("armleft").getChild("armleft2");
        armleft = tree.getChild("armleft");
    }

    @Override
    protected void animate(MotionInput input) {
        float yaw = input.swing();
        float partialTicks = input.partial();
        armleft.yRot = (float) Math.toRadians(yaw);
        armleft.xRot = 3.4416F;
        armleft.zRot = -0.1F;
        float offset = 0.0F;
        if (input.value("AttackTicks", 0F) > 0) {
            walk(armleft, 1, -0.4F, false, offset, 0, ((float)Math.abs(input.value("AttackTicks", 0F)-10)/2.0F+Math.signum(input.value("AttackTicks", 0F)-10)*-1*partialTicks/2.0F), 1);
            walk(armleft2, 1, -0.6F, false, offset, 0, ((float)Math.abs(input.value("AttackTicks", 0F)-10)/2.0F+Math.signum(input.value("AttackTicks", 0F)-10)*-1*partialTicks/2.0F), 1);
        }
        if (input.hurtTicks() > 0) {
            bob(armleft, 0.5F, -10, true, (input.hurtTicks()-partialTicks) / 5.0F, 1);
        }
        swing(armleft, 1, 0.4f, false, offset, 0, (input.age()) / 10.0F, 1);
        walk(armleft2, 1, 0.4f, false, offset, 0, (input.age()) / 8.0F, 1);
        swing(armleft2, 1, 0.1f, false, offset, 0, (input.age()) / 4.0F, 1);
        walk(armleft, 1, 0.1F, false, offset, 0, (input.age()) / 10.0F, 1);
        walk(armleft, 2, 0.3F, false, offset, 0, (input.age()) / 15.0F, 1);
        bob(armleft, 2, 1.8F, false, (input.age()) / 15.0F, 1);
    }
}

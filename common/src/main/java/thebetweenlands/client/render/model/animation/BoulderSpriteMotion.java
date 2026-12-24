package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;

final class BoulderSpriteMotion extends ModelMotion {
    private final ModelPart leg_right;
    private final ModelPart block_main;
    private final ModelPart leg_left;

    BoulderSpriteMotion(ModelPart tree) {
        super(tree);
        leg_right = tree.getChild("block_main").getChild("leg_right");
        block_main = tree.getChild("block_main");
        leg_left = block_main.getChild("leg_left");
    }

    @Override
    protected void animate(MotionInput input) {
        float limbSwing = input.swing();
        float limbSwingAngle = input.speed();
        float globalSpeed = 2.0f;
        float globalDegree = 0.8F;
        float legDegree = 0.8f;
        walk(leg_left, 0.5F * globalSpeed, 0.8F * legDegree, false, -2f, 0.6F * legDegree, limbSwing, limbSwingAngle);
        walk(leg_right, 0.5F * globalSpeed, 0.8F * legDegree, true, -2f, 0.6F * legDegree, limbSwing, limbSwingAngle);
        bob(block_main, 0.5F * globalSpeed, 2, true, limbSwing, limbSwingAngle);
        swing(block_main, globalSpeed * 0.5f, globalDegree * 0.6f, false, 2.8f, 0.0f, limbSwing + 1.5F, limbSwingAngle);
        flap(block_main, globalSpeed * 0.5f, globalDegree * 0.3f, false, 2.8f, 0.0f, limbSwing - 1.25F, limbSwingAngle);
        walk(block_main, globalSpeed * 0.5f, globalDegree * 0.15f, false, 0.2f, 0.0f, limbSwing * 1.1F, limbSwingAngle);
        float rollAnimationWeight = input.value("RollWeight", 0F);
        float bobWeight = rollAnimationWeight * (1.0F - input.value("AirWeight", 0F));
        float rollAnimation = 0.415F + input.value("Roll", 0F);
        block_main.y += 16 * ((-(float)Math.abs(Math.sin((rollAnimation + 0.6F) * Math.PI)) * 0.8F + 0.3F) * bobWeight);
        float rollRotX = (float)((rollAnimation + ((Math.sin((rollAnimation + 0.5F) * Math.PI * 2) + 1) * 0.05F + 0.5F) * 1.1F) * Math.PI * 2) % ((float)Math.PI * 2);
        block_main.xRot = rollRotX - 0.045553093477052F * (1 - bobWeight);
    }
}

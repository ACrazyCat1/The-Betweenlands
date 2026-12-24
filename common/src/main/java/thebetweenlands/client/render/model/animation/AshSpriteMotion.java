package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class AshSpriteMotion extends ModelMotion {
    private final ModelPart cloth_left_front2;
    private final ModelPart cloth_left_front1;
    private final ModelPart cloth_right_front1;
    private final ModelPart jaw_lower;
    private final ModelPart cloth_right_back1;
    private final ModelPart cloth_left_back2;
    private final ModelPart cloth_right_back3;
    private final ModelPart cloth_left_back1;
    private final ModelPart cloth_right_back2;
    private final ModelPart cloth_left_back3;
    private final ModelPart cloth_right_front2;

    AshSpriteMotion(ModelPart tree) {
        super(tree);
        cloth_left_front2 = tree.getChild("head_base").getChild("cloth_left_front1").getChild("cloth_left_front2");
        cloth_left_front1 = tree.getChild("head_base").getChild("cloth_left_front1");
        cloth_right_front1 = tree.getChild("head_base").getChild("cloth_right_front1");
        jaw_lower = tree.getChild("head_base").getChild("head_connection").getChild("jaw_lower");
        cloth_right_back1 = tree.getChild("head_base").getChild("maskplate_mid1").getChild("maskplate_right1").getChild("maskplate_right2").getChild("cloth_right_back1");
        cloth_left_back2 = tree.getChild("head_base").getChild("maskplate_mid1").getChild("maskplate_left1").getChild("maskplate_left2").getChild("cloth_left_back1").getChild("cloth_left_back2");
        cloth_right_back3 = tree.getChild("head_base").getChild("maskplate_mid1").getChild("maskplate_right1").getChild("maskplate_right2").getChild("cloth_right_back1").getChild("cloth_right_back2").getChild("cloth_right_back3");
        cloth_left_back1 = tree.getChild("head_base").getChild("maskplate_mid1").getChild("maskplate_left1").getChild("maskplate_left2").getChild("cloth_left_back1");
        cloth_right_back2 = cloth_right_back1.getChild("cloth_right_back2");
        cloth_left_back3 = cloth_left_back2.getChild("cloth_left_back3");
        cloth_right_front2 = cloth_right_front1.getChild("cloth_right_front2");
    }

    @Override
    protected void animate(MotionInput input) {
        float flap = Mth.sin((input.age()) * 0.6F) * 0.8F;
        float flapJaw = Mth.sin((input.age()) * 0.4F) * 0.75F;
        jaw_lower.xRot = convertDegtoRad(26F) - flapJaw * 0.5F;
        cloth_left_back1.zRot = convertDegtoRad(0F) - flap * 0.0625F;
        cloth_left_back2.zRot = convertDegtoRad(-13F) + flap * 0.25F;
        cloth_left_back3.zRot = convertDegtoRad(-13F) - flap * 0.5F;
        cloth_right_back1.zRot = convertDegtoRad(0F) + flap * 0.0625F;
        cloth_right_back2.zRot = convertDegtoRad(13F) - flap * 0.25F;
        cloth_right_back3.zRot = convertDegtoRad(13F) + flap * 0.5F;
        cloth_left_front1.zRot = convertDegtoRad(-16F) - flap * 0.0625F;
        cloth_left_front2.zRot = convertDegtoRad(16F) + flap * 0.25F;
        cloth_right_front1.zRot = convertDegtoRad(16F) + flap * 0.0625F;
        cloth_right_front2.zRot = convertDegtoRad(-16F) - flap * 0.25F;
        if (input.verticalSpeed() < 0) {
            cloth_left_back1.zRot = (float) (convertDegtoRad(0F) - flap * 0.0625F + input.verticalSpeed() * 4F);
            cloth_right_back1.zRot = (float) (convertDegtoRad(0F) + flap * 0.0625F - input.verticalSpeed() * 4F);
            cloth_left_front1.zRot = (float) (convertDegtoRad(-16F) - flap * 0.0625F + input.verticalSpeed() * 4F);
            cloth_right_front1.zRot = (float) (convertDegtoRad(16F) + flap * 0.0625F + input.verticalSpeed() * 4F);
        }
    }
}

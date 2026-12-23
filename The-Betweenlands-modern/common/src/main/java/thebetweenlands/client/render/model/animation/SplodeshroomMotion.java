package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;

final class SplodeshroomMotion extends ModelMotion {
    private final ModelPart hat;
    private final RandomSource random = RandomSource.create();

    SplodeshroomMotion(ModelPart root) {
        super(root);
        hat = root.getChild("hat_main");
    }

    @Override
    protected void animate(MotionInput input) {
        float swell = input.value("SwellCount", 0) * 0.02F;
        float shake = (random.nextFloat() - random.nextFloat() * 0.5F) * swell * 10 * Mth.DEG_TO_RAD;
        hat.xRot += shake;
        hat.yRot += shake;
        hat.zRot += shake;
        hat.y -= swell * 4;
        hat.xScale = hat.zScale = 1 + swell;
        hat.yScale = 1 + swell * 0.25F;
    }
}

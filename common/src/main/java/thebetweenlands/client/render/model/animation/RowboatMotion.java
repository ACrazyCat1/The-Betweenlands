package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** EntityWeedwoodRowboat uses one stroke per 2 pi / 28 units of row progress. */
final class RowboatMotion extends ModelMotion {
    private final ModelPart starboard;
    private final ModelPart port;
    private final ModelPart mount;

    RowboatMotion(ModelPart root) {
        super(root);
        starboard = root.getChild("hullGunwaleRight").getChild("oarlockLeft").getChild("oarLoomLeft");
        port = root.getChild("hullGunwaleLeft").getChild("oarlockRight").getChild("oarLoomRight");
        mount = root.getChild("keel").getChild("fillupback1").getChild("backrim1")
                .getChild("backrim2").getChild("lanternMount");
    }

    @Override
    protected void animate(MotionInput input) {
        float rest = Mth.TWO_PI / 28 * 0.05F;
        float progress = rest + (input.entity() == null ? input.swing() : input.age() * input.value("RowForce", 0)) * 0.017F;
        oar(starboard, input.value("StarboardProgress", progress), false,
                input.value("StarboardPullX", 0), input.value("StarboardPullZ", 0));
        oar(port, input.value("PortProgress", progress), true, input.value("PortPullX", 0), input.value("PortPullZ", 0));
        mount.visible = input.flag("Lantern");
    }

    private static void oar(ModelPart oar, float progress, boolean port, float pullX, float pullZ) {
        float theta = progress * -28;
        oar.xRot = Mth.sin(theta) * 0.6F + pullX;
        float y = (1 - Mth.sin(theta + Mth.HALF_PI)) * Mth.PI / 4;
        float z = Mth.cos(theta) * 0.45F - Mth.PI / 2.5F + pullZ;
        oar.yRot = port ? Mth.PI - y : y;
        oar.zRot = port ? -z : z;
    }
}

package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;

final class RockSnotGrabberMotion extends ModelMotion {
    private final ModelPart grabber1b;
    private final ModelPart grabber3a;
    private final ModelPart grabber2a;
    private final ModelPart grabber2b;
    private final ModelPart grabber4b;
    private final ModelPart grabber1a;
    private final ModelPart grabber3b;
    private final ModelPart grabber4a;

    RockSnotGrabberMotion(ModelPart tree) {
        super(tree);
        grabber1b = tree.getChild("grabbybit_base").getChild("grabber1a").getChild("grabber1b");
        grabber3a = tree.getChild("grabbybit_base").getChild("grabber3a");
        grabber2a = tree.getChild("grabbybit_base").getChild("grabber2a");
        grabber2b = grabber2a.getChild("grabber2b");
        grabber4b = tree.getChild("grabbybit_base").getChild("grabber4a").getChild("grabber4b");
        grabber1a = tree.getChild("grabbybit_base").getChild("grabber1a");
        grabber3b = grabber3a.getChild("grabber3b");
        grabber4a = tree.getChild("grabbybit_base").getChild("grabber4a");
    }

    @Override
    protected void animate(MotionInput input) {
        grabber1a.xRot = 0.5462880558742251F + ((!input.flag("Retracting")) ? convertDegtoRad(((int) input.age()) * 4F) : convertDegtoRad(80F));
        grabber2a.zRot = 0.5462880558742251F + ((!input.flag("Retracting")) ? convertDegtoRad(((int) input.age()) * 4F) : convertDegtoRad(80F));
        grabber3a.zRot = -0.5462880558742251F - ((!input.flag("Retracting")) ? convertDegtoRad(((int) input.age()) * 4F) : convertDegtoRad(80F));
        grabber4a.xRot = -0.5462880558742251F - ((!input.flag("Retracting")) ? convertDegtoRad(((int) input.age()) * 4F) : convertDegtoRad(80F));
        grabber1b.xRot = -0.8196066167365371F + ((!input.flag("Retracting")) ? convertDegtoRad(((int) input.age()) * 2F) : convertDegtoRad(40F));
        grabber2b.zRot = -0.8196066167365371F + ((!input.flag("Retracting")) ? convertDegtoRad(((int) input.age()) * 2F) : convertDegtoRad(40F));
        grabber3b.zRot = 0.8196066167365371F - ((!input.flag("Retracting")) ? convertDegtoRad(((int) input.age()) * 2F) : convertDegtoRad(40F));
        grabber4b.xRot = 0.8196066167365371F - ((!input.flag("Retracting")) ? convertDegtoRad(((int) input.age()) * 2F) : convertDegtoRad(40F));
    }
}

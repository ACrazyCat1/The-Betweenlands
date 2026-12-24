package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Original Mowzie rotations, in radians. One animator owns one baked tree. */
public abstract class ModelMotion {
    private final ModelPart[] joints;
    private final boolean[] visibility;

    ModelMotion(ModelPart root) {
        joints = root.getAllParts().toArray(ModelPart[]::new);
        visibility = new boolean[joints.length];
        for (int i = 0; i < joints.length; i++) {
            visibility[i] = joints[i].visible;
        }
    }

    public final void apply(MotionInput input) {
        reset();
        animate(input);
    }

    protected abstract void animate(MotionInput input);

    final void reset() {
        for (int i = 0; i < joints.length; i++) {
            joints[i].resetPose();
            joints[i].visible = visibility[i];
        }
    }

    private float[] blendAngles;

    final void beginBlend() {
        if (blendAngles == null) {
            blendAngles = new float[joints.length * 3];
        } else {
            java.util.Arrays.fill(blendAngles, 0);
        }
    }

    final void blend(Runnable pose, float weight) {
        if (weight <= 0) {
            return;
        }
        pose.run();
        for (int i = 0; i < joints.length; i++) {
            blendAngles[3 * i] += joints[i].xRot * weight;
            blendAngles[3 * i + 1] += joints[i].yRot * weight;
            blendAngles[3 * i + 2] += joints[i].zRot * weight;
        }
    }

    final void finishBlend() {
        for (int i = 0; i < joints.length; i++) {
            joints[i].setRotation(blendAngles[i * 3], blendAngles[i * 3 + 1], blendAngles[i * 3 + 2]);
        }
    }

    static void faceTarget(ModelPart part, float divisor, float yaw, float pitch) {
        part.yRot += yaw * Mth.DEG_TO_RAD / divisor;
        part.xRot += pitch * Mth.DEG_TO_RAD / divisor;
    }

    static float rotateBox(float speed, float degree, boolean invert, float offset, float weight, float time, float amount) {
        return Mth.cos(time * speed + offset) * degree * (invert ? -1 : 1) * amount + weight * amount;
    }

    static void walk(ModelPart part, float speed, float degree, boolean invert, float offset, float weight, float time, float amount) {
        part.xRot += rotateBox(speed, degree, invert, offset, weight, time, amount);
    }

    static void swing(ModelPart part, float speed, float degree, boolean invert, float offset, float weight, float time, float amount) {
        part.yRot += rotateBox(speed, degree, invert, offset, weight, time, amount);
    }

    static void flap(ModelPart part, float speed, float degree, boolean invert, float offset, float weight, float time, float amount) {
        part.zRot += rotateBox(speed, degree, invert, offset, weight, time, amount);
    }

    static void bob(ModelPart part, float speed, float degree, boolean bounce, float time, float amount) {
        double motion = Math.sin(time * speed) * amount * degree;
        part.y += (float) (bounce ? -Math.abs(motion) : motion - amount * degree);
    }

    static void chainWave(ModelPart[] chain, float speed, float degree, double rootOffset, float time, float amount) {
        float phase = (float) (rootOffset * Math.PI / (2 * chain.length));
        for (int i = 0; i < chain.length; i++) {
            chain[i].xRot += Mth.cos(time * speed + phase * i) * amount * degree;
        }
    }

    static void chainSwing(ModelPart[] chain, float speed, float degree, double rootOffset, float time, float amount) {
        float phase = (float) (rootOffset * Math.PI / (2 * chain.length));
        for (int i = 0; i < chain.length; i++) {
            chain[i].yRot += Mth.cos(time * speed + phase * i) * amount * degree;
        }
    }

    static void chainFlap(ModelPart[] chain, float speed, float degree, double rootOffset, float time, float amount) {
        float phase = (float) (rootOffset * Math.PI / (2 * chain.length));
        for (int i = 0; i < chain.length; i++) {
            chain[i].zRot += Mth.cos(time * speed + phase * i) * amount * degree;
        }
    }

    static void scale(ModelPart part, float value) {
        part.xScale = part.yScale = part.zScale = value;
    }

    static float convertDegtoRad(float degrees) {
        return degrees * Mth.DEG_TO_RAD;
    }
}

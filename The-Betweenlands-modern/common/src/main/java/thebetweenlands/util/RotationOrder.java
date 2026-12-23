package thebetweenlands.util;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.core.Direction.Axis;

public enum RotationOrder {
    XYZ(Axis.X, Axis.Y, Axis.Z),
    XZY(Axis.X, Axis.Z, Axis.Y),
    YXZ(Axis.Y, Axis.X, Axis.Z),
    YZX(Axis.Y, Axis.Z, Axis.X),
    ZXY(Axis.Z, Axis.X, Axis.Y),
    ZYX(Axis.Z, Axis.Y, Axis.X);

    private Axis[] order;

    RotationOrder(Axis... order) {
        this.order = order;
    }

    public void rotate(PoseStack poses, float x, float y, float z) {
        for (Axis anOrder : order) {
            switch (anOrder) {
                case X:
                    if (x != 0) {
                        poses.mulPose(com.mojang.math.Axis.XP.rotationDegrees(x));
                    }
                    break;
                case Y:
                    if (y != 0) {
                        poses.mulPose(com.mojang.math.Axis.YP.rotationDegrees(y));
                    }
                    break;
                case Z:
                    if (z != 0) {
                        poses.mulPose(com.mojang.math.Axis.ZP.rotationDegrees(z));
                    }
                    break;
            }
        }
    }
}

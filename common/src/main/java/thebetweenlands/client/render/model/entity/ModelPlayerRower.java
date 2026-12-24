package thebetweenlands.client.render.model.entity;

import java.util.EnumSet;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.core.Direction;

/** Rower pivots at the hips. The arm and sleeve share an elbow without internal end caps. */
public final class ModelPlayerRower {
    private ModelPlayerRower() {
    }

    public static LayerDefinition createLayer(boolean slim) {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(16, 16).addBox(-4, -12, -2, 8, 12, 4)
                .texOffs(16, 32).addBox(-4, -12, -2, 8, 12, 4, new CubeDeformation(0.25F)),
                PartPose.offset(0, 12, 0));
        body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4, -8, -4, 8, 8, 8, new CubeDeformation(0.025F))
                .texOffs(32, 0).addBox(-4, -8, -4, 8, 8, 8, new CubeDeformation(0.5F)),
                PartPose.offset(0, -12, 0));
        arm(body, "left_arm", 6, slim, 32, 48, 48, 48);
        arm(body, "right_arm", slim ? -5 : -6, slim, 40, 16, 40, 32);
        root.addOrReplaceChild("left_leg", CubeListBuilder.create().mirror()
                .texOffs(16, 48).addBox(-2, 0, -2, 4, 12, 4)
                .texOffs(0, 48).addBox(-2, 0, -2, 4, 12, 4, new CubeDeformation(0.25F)),
                PartPose.offsetAndRotation(1.9F, 12, 0, -1.25F, -0.314F, 0));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(0, 16).addBox(-2, 0, -2, 4, 12, 4)
                .texOffs(0, 32).addBox(-2, 0, -2, 4, 12, 4, new CubeDeformation(0.25F)),
                PartPose.offsetAndRotation(-1.9F, 12, 0, -1.25F, 0.314F, 0));
        return LayerDefinition.create(mesh, 64, 64);
    }

    private static void arm(PartDefinition body, String name, int x, boolean slim, int u, int v, int su, int sv) {
        int width = slim ? 3 : 4;
        var upper = EnumSet.complementOf(EnumSet.of(Direction.DOWN));
        var lower = EnumSet.complementOf(EnumSet.of(Direction.UP));
        PartDefinition arm = body.addOrReplaceChild(name, CubeListBuilder.create()
                .texOffs(u, v).addBox(-2, -2, -2, width, 6, 4, upper)
                .texOffs(su, sv).addBox(-2.125F, -2.125F, -2.125F, width + 0.25F, 6.125F, 4.25F, upper),
                PartPose.offset(x, -10, 0));
        arm.addOrReplaceChild("forearm", CubeListBuilder.create()
                .texOffs(u, v + 6).addBox(-2, 0, -2, width, 6, 4, lower)
                .texOffs(su, sv + 6).addBox(-2.125F, 0, -2.125F, width + 0.25F, 6.125F, 4.25F, lower),
                PartPose.offset(0, 4, 0));
    }
}

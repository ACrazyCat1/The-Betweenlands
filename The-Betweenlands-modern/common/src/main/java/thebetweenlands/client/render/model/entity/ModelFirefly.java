package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelFirefly<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelFirefly(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part2 = root.addOrReplaceChild("thorax", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.40980330836826856F, 0.0F, 0.0F));
        part2.addOrReplaceChild("leg_right2", CubeListBuilder.create()
                .texOffs(11, 13).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 3F, 0F),
                PartPose.offsetAndRotation(-1.0F, 0.8F, 0.0F, -0.5009094953223726F, -0.091106186954104F, 0.0F));
        part2.addOrReplaceChild("leg_left3", CubeListBuilder.create()
                .texOffs(11, 17).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 3F, 0F),
                PartPose.offsetAndRotation(1.0F, 1.3F, 0.0F, -0.40980330836826856F, -0.091106186954104F, 0.22759093446006054F));
        var part9 = part2.addOrReplaceChild("leg_right1", CubeListBuilder.create()
                .texOffs(11, 8).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 1F, 0F),
                PartPose.offsetAndRotation(-1.0F, 0.4F, 0.0F, -1.0471975511965976F, 0.22759093446006054F, 0.045553093477052F));
        part9.addOrReplaceChild("leg_right1b", CubeListBuilder.create()
                .texOffs(11, 10).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 2F, 0F),
                PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.7740535232594852F, 0.0F, 0.0F));
        part2.addOrReplaceChild("leg_right3", CubeListBuilder.create()
                .texOffs(11, 17).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 3F, 0F),
                PartPose.offsetAndRotation(-1.0F, 1.3F, 0.0F, -0.40980330836826856F, 0.091106186954104F, -0.22759093446006054F));
        var part11 = part2.addOrReplaceChild("thorax2", CubeListBuilder.create()
                .texOffs(0, 5).mirror(false).addBox(-1.51F, 0.0F, -2.0F, 3F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 2.0F, -0.27314402793711257F, 0.0F, 0.0F));
        part11.addOrReplaceChild("thorax3", CubeListBuilder.create()
                .texOffs(0, 10).mirror(false).addBox(-1.0F, 0.0F, -2.0F, 2F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, -0.136659280431156F, 0.0F, 0.0F));
        var part13 = part2.addOrReplaceChild("dekschild", CubeListBuilder.create()
                .texOffs(0, 13).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, -0.0F, 2.0F, -1.1838568316277536F, 0.0F, 0.0F));
        var part0 = part13.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 17).mirror(false).addBox(-1.01F, 0.0F, -2.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.6373942428283291F, 0.0F, 0.0F));
        part0.addOrReplaceChild("antenna_left", CubeListBuilder.create()
                .texOffs(8, 0).mirror(false).addBox(0.0F, 0.0F, -3.0F, 2F, 0F, 3F),
                PartPose.offsetAndRotation(0.1F, 0.0F, -2.0F, -0.31869712141416456F, -0.36425021489121656F, 0.091106186954104F));
        part0.addOrReplaceChild("antenna_right", CubeListBuilder.create()
                .texOffs(8, 4).mirror(false).addBox(-2.0F, 0.0F, -3.0F, 2F, 0F, 3F),
                PartPose.offsetAndRotation(-0.1F, 0.0F, -2.0F, -0.31869712141416456F, 0.36425021489121656F, -0.091106186954104F));
        part13.addOrReplaceChild("wing_left", CubeListBuilder.create()
                .texOffs(16, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 5F, 2F, 0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5025539530419183F, 0.31869712141416456F, -0.136659280431156F));
        part13.addOrReplaceChild("wing_right", CubeListBuilder.create()
                .texOffs(16, 3).mirror(false).addBox(-5.0F, 0.0F, 0.0F, 5F, 2F, 0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5025539530419183F, -0.31869712141416456F, 0.136659280431156F));
        var part14 = part2.addOrReplaceChild("leg_left1", CubeListBuilder.create()
                .texOffs(11, 8).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 1F, 0F),
                PartPose.offsetAndRotation(1.0F, 0.4F, 0.0F, -1.0471975511965976F, -0.22759093446006054F, -0.045553093477052F));
        part14.addOrReplaceChild("leg_left1b", CubeListBuilder.create()
                .texOffs(11, 10).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 2F, 0F),
                PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.7740535232594852F, 0.0F, 0.0F));
        part2.addOrReplaceChild("leg_left2", CubeListBuilder.create()
                .texOffs(11, 13).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 3F, 0F),
                PartPose.offsetAndRotation(1.0F, 0.8F, 0.0F, -0.5009094953223726F, 0.091106186954104F, 0.0F));
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}

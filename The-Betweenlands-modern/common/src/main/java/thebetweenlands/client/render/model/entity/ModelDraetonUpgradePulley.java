package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelDraetonUpgradePulley<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelDraetonUpgradePulley(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part13 = root.addOrReplaceChild("pulley_main", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-2.0F, -3.0F, -2.0F, 4F, 3F, 5F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.045553093477052F, 0.0F, 0.0F));
        part13.addOrReplaceChild("sideconnection_right", CubeListBuilder.create()
                .texOffs(11, 24).mirror(false).addBox(-2.0F, -4.0F, -1.0F, 2F, 4F, 3F),
                PartPose.offsetAndRotation(-4.0F, -10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part10 = part13.addOrReplaceChild("rotatingbeam", CubeListBuilder.create()
                .texOffs(0, 9).mirror(false).addBox(-4.0F, -1.0F, -1.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, -12.0F, 0.5F, 0.0F, 0.0F, 0.0F));
        part10.addOrReplaceChild("rope1", CubeListBuilder.create()
                .texOffs(0, 14).mirror(false).addBox(-2.0F, -1.5F, -1.5F, 4F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.091106186954104F, 0.0F, 0.0F));
        var part17 = part10.addOrReplaceChild("handle1a", CubeListBuilder.create()
                .texOffs(19, 0).mirror(false).addBox(-1.0F, 0.88F, -0.5F, 2F, 2F, 1F),
                PartPose.offsetAndRotation(3.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part0 = part17.addOrReplaceChild("handle1b", CubeListBuilder.create()
                .texOffs(26, 0).mirror(false).addBox(0.0F, -1.0F, -1.0F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(-1.0F, 1.88F, -0.5F, -0.5235987755982988F, 0.0F, 0.0F));
        var part7 = part0.addOrReplaceChild("handle1c", CubeListBuilder.create()
                .texOffs(19, 4).mirror(false).addBox(0.0F, -1.0F, -1.0F, 2F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part6 = part7.addOrReplaceChild("handle1d", CubeListBuilder.create()
                .texOffs(26, 3).mirror(false).addBox(0.0F, -1.0F, -1.0F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part3 = part6.addOrReplaceChild("handle1e", CubeListBuilder.create()
                .texOffs(19, 8).mirror(false).addBox(0.0F, -1.0F, -1.0F, 2F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part8 = part3.addOrReplaceChild("handle1f", CubeListBuilder.create()
                .texOffs(26, 6).mirror(false).addBox(0.0F, -1.0F, -1.0F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part11 = part8.addOrReplaceChild("handle1g", CubeListBuilder.create()
                .texOffs(19, 12).mirror(false).addBox(0.0F, -1.0F, -1.0F, 2F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part9 = part11.addOrReplaceChild("handle1h", CubeListBuilder.create()
                .texOffs(26, 9).mirror(false).addBox(0.0F, -1.0F, -1.0F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part15 = part9.addOrReplaceChild("handle1i", CubeListBuilder.create()
                .texOffs(19, 16).mirror(false).addBox(0.0F, -1.0F, -1.0F, 2F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part5 = part15.addOrReplaceChild("handle1j", CubeListBuilder.create()
                .texOffs(26, 12).mirror(false).addBox(0.0F, -1.0F, -1.0F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part4 = part5.addOrReplaceChild("handle1k", CubeListBuilder.create()
                .texOffs(19, 20).mirror(false).addBox(0.0F, -1.0F, -1.0F, 2F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, -0.5235987755982988F, 0.0F, 0.0F));
        part4.addOrReplaceChild("handle1l", CubeListBuilder.create()
                .texOffs(26, 15).mirror(false).addBox(0.0F, -1.0F, -1.0F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, -0.5235987755982988F, 0.0F, 0.0F));
        part13.addOrReplaceChild("guidingedge", CubeListBuilder.create()
                .texOffs(0, 21).mirror(false).addBox(-2.0F, -1.0F, 0.0F, 4F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 2.0F, -0.136659280431156F, 0.0F, 0.0F));
        part13.addOrReplaceChild("sideconnectionleft", CubeListBuilder.create()
                .texOffs(0, 24).mirror(false).addBox(0.0F, -4.0F, 0.0F, 2F, 4F, 3F),
                PartPose.offsetAndRotation(4.0F, -10.0F, -1.0F, 0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 32, 32);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}

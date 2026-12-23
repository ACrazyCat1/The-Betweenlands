package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelPuffin<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelPuffin(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part15 = root.addOrReplaceChild("body1", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-2.5F, 0.0F, 0.0F, 5F, 4F, 5F),
                PartPose.offsetAndRotation(0.0F, 15.5F, -5.5F, 0.4553564018453205F, 0.0F, 0.0F));
        var part5 = part15.addOrReplaceChild("wingleft", CubeListBuilder.create()
                .texOffs(38, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(2.5F, 2.5F, 2.5F, -0.46949356878647464F, 0.0F, 0.0F));
        var part18 = part5.addOrReplaceChild("wingleft1", CubeListBuilder.create()
                .texOffs(38, 0).mirror(false).addBox(0.0F, -0.5F, -2.0F, 1F, 6F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.8726646259971648F, -0.13962634015954636F, 0.0F));
        part18.addOrReplaceChild("wingleft2", CubeListBuilder.create()
                .texOffs(38, 11).mirror(false).addBox(0.0F, 0.0F, -4.0F, 1F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 5.5F, 2.0F, -0.136659280431156F, 0.0F, 0.0F));
        var part6 = part15.addOrReplaceChild("wingright", CubeListBuilder.create()
                .texOffs(49, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(-2.5F, 2.5F, 2.5F, -0.46949356878647464F, 0.0F, 0.0F));
        var part13 = part6.addOrReplaceChild("wingright1", CubeListBuilder.create()
                .texOffs(49, 0).mirror(false).addBox(-1.0F, -0.5F, -2.0F, 1F, 6F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.8726646259971648F, 0.13962634015954636F, 0.0F));
        part13.addOrReplaceChild("wingright2", CubeListBuilder.create()
                .texOffs(49, 11).mirror(false).addBox(-1.0F, 0.0F, -4.0F, 1F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 5.5F, 2.0F, -0.136659280431156F, 0.0F, 0.0F));
        var part12 = part15.addOrReplaceChild("body2", CubeListBuilder.create()
                .texOffs(0, 10).mirror(false).addBox(-2.51F, 0.0F, 0.0F, 5F, 4F, 5F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.31869712141416456F, 0.0F, 0.0F));
        var part0 = part12.addOrReplaceChild("leg_left1", CubeListBuilder.create()
                .texOffs(21, 20).mirror(false).addBox(-0.5F, -0.3F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(1.5F, 3.5F, 0.5F, -0.7740535232594852F, -0.18203784098300857F, 0.18203784098300857F));
        part0.addOrReplaceChild("leg_left2", CubeListBuilder.create()
                .texOffs(18, 25).mirror(false).addBox(-1.0F, 0.0F, -3.0F, 2F, 0F, 3F),
                PartPose.offsetAndRotation(0.0F, 2.65F, 0.5F, 0.0F, 0.0F, 0.0F));
        var part2 = part12.addOrReplaceChild("leg_right1", CubeListBuilder.create()
                .texOffs(26, 20).mirror(false).addBox(-0.5F, -0.3F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-1.5F, 3.5F, 0.5F, -0.7740535232594852F, 0.18203784098300857F, -0.18203784098300857F));
        part2.addOrReplaceChild("leg_right2", CubeListBuilder.create()
                .texOffs(23, 25).mirror(false).addBox(-1.0F, 0.0F, -3.0F, 2F, 0F, 3F),
                PartPose.offsetAndRotation(0.0F, 2.65F, 0.5F, 0.0F, 0.0F, 0.0F));
        var part8 = part12.addOrReplaceChild("body3", CubeListBuilder.create()
                .texOffs(0, 20).mirror(false).addBox(-2.5F, 0.0F, 0.0F, 5F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.6373942428283291F, 0.0F, 0.0F));
        var part3 = part8.addOrReplaceChild("tailfeather_right1", CubeListBuilder.create()
                .texOffs(28, 10).mirror(false).addBox(-3.0F, 0.0F, 0.0F, 3F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 4.0F, 0.045553093477052F, 0.0F, 0.091106186954104F));
        part3.addOrReplaceChild("tailfeather_right2", CubeListBuilder.create()
                .texOffs(28, 15).mirror(false).addBox(-3.0F, 0.0F, 0.0F, 3F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.136659280431156F, 0.0F, 0.0F));
        part8.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(21, 0).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 4F, 5F, 4F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part20 = part8.addOrReplaceChild("tailfeather_left1", CubeListBuilder.create()
                .texOffs(21, 10).mirror(false).addBox(0.0F, 0.0F, 0.0F, 3F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 4.0F, 0.045553093477052F, 0.0F, -0.091106186954104F));
        part20.addOrReplaceChild("tailfeather_left2", CubeListBuilder.create()
                .texOffs(21, 15).mirror(false).addBox(0.0F, 0.0F, 0.0F, 3F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.136659280431156F, 0.0F, 0.0F));
        var part16 = part15.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(38, 17).mirror(false).addBox(-1.5F, -3.0F, 0.0F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.8651597102135892F, 0.0F, 0.0F));
        var part7 = part16.addOrReplaceChild("cutehead", CubeListBuilder.create()
                .texOffs(31, 24).mirror(false).addBox(-2.0F, -4.0F, -4.0F, 4F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 3.0F, 0.40980330836826856F, 0.0F, 0.0F));
        var part4 = part7.addOrReplaceChild("beak1a", CubeListBuilder.create()
                .texOffs(51, 17).mirror(false).addBox(-1.0F, 0.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -4.0F, -4.0F, 0.22759093446006054F, 0.0F, 0.0F));
        part4.addOrReplaceChild("beak1b", CubeListBuilder.create()
                .texOffs(51, 23).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, -0.22759093446006054F, 0.0F, 0.0F));
        part7.addOrReplaceChild("beak2", CubeListBuilder.create()
                .texOffs(51, 28).mirror(false).addBox(-1.0F, 0.0F, -2.8F, 2F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, -1.3F, -4.0F, 0.045553093477052F, 0.0F, 0.0F));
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

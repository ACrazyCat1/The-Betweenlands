package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelChiromawHatchling<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelChiromawHatchling(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part19 = root.addOrReplaceChild("chiromaw_base", CubeListBuilder.create()
                .texOffs(65, 0).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 13.0F, 0.0F, -1.1383037381507017F, 0.0F, 0.0F));
        var part2 = part19.addOrReplaceChild("wee_lil_tail1", CubeListBuilder.create()
                .texOffs(65, 37).mirror(false).addBox(-0.5F, -1.0F, 0.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.27314402793711257F, 0.0F, 0.0F));
        part2.addOrReplaceChild("wee_lil_tail2", CubeListBuilder.create()
                .texOffs(72, 37).mirror(false).addBox(-0.5F, -1.0F, 0.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.40980330836826856F, 0.0F, 0.0F));
        var part4 = part19.addOrReplaceChild("leg_left1", CubeListBuilder.create()
                .texOffs(90, 17).mirror(false).addBox(0.0F, -1.0F, -1.0F, 1F, 2F, 2F),
                PartPose.offsetAndRotation(1.5F, 1.0F, 1.0F, 0.36425021489121656F, -0.27314402793711257F, -0.36425021489121656F));
        part4.addOrReplaceChild("leg_left2", CubeListBuilder.create()
                .texOffs(90, 22).mirror(false).addBox(-0.01F, 0.0F, 0.0F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(0.0F, 1.0F, -1.0F, 0.40980330836826856F, 0.0F, 0.0F));
        var part15 = part19.addOrReplaceChild("chiromaw_body", CubeListBuilder.create()
                .texOffs(65, 6).mirror(false).addBox(-2.5F, 0.0F, -4.0F, 5F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.31869712141416456F, 0.0F, 0.0F));
        var part3 = part15.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(65, 14).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.22759093446006054F, 0.0F, 0.0F));
        var part8 = part3.addOrReplaceChild("head1", CubeListBuilder.create()
                .texOffs(65, 18).mirror(false).addBox(-2.5F, -2.0F, -5.0F, 5F, 4F, 5F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.40980330836826856F, 0.0F, 0.0F));
        part8.addOrReplaceChild("babytooth_left", CubeListBuilder.create()
                .texOffs(80, 32).mirror(false).addBox(0.0F, 0.0F, 0.0F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(1.5F, 2.0F, -5.0F, 0.0F, 0.0F, 0.0F));
        var part10 = part8.addOrReplaceChild("head2", CubeListBuilder.create()
                .texOffs(65, 28).mirror(false).addBox(-2.5F, 0.0F, -2.0F, 5F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part10.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(65, 32).mirror(false).addBox(-2.0F, 0.0F, -3.0F, 4F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.5918411493512771F, 0.0F, 0.0F));
        part8.addOrReplaceChild("egg3", CubeListBuilder.create()
                .texOffs(0, 49).mirror(false).addBox(-3.0F, -2.0F, -3.0F, 6F, 2F, 6F),
                PartPose.offsetAndRotation(0.0F, -0.5F, -2.5F, 0.0F, 0.091106186954104F, -0.136659280431156F));
        part8.addOrReplaceChild("babytooth_right", CubeListBuilder.create()
                .texOffs(80, 35).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(-1.5F, 2.0F, -5.0F, 0.0F, 0.0F, 0.0F));
        var part13 = part15.addOrReplaceChild("arm_left1", CubeListBuilder.create()
                .texOffs(90, 0).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(2.5F, 1.0F, -3.0F, 0.40980330836826856F, 1.0471975511965976F, -0.8651597102135892F));
        part13.addOrReplaceChild("wing_left1", CubeListBuilder.create()
                .texOffs(90, 11).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(0.5F, -0.5F, 0.5F, 0.0F, -0.9105382707654417F, 0.0F));
        var part7 = part13.addOrReplaceChild("arm_left2", CubeListBuilder.create()
                .texOffs(90, 4).mirror(false).addBox(-0.49F, 0.0F, -1.0F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(0.0F, 1.5F, 0.5F, -0.9105382707654417F, 0.0F, 0.0F));
        part7.addOrReplaceChild("wing_left2", CubeListBuilder.create()
                .texOffs(90, 6).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 3F, 3F),
                PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, 0.0F, -0.4553564018453205F, 0.0F));
        var part14 = part15.addOrReplaceChild("arm_right1", CubeListBuilder.create()
                .texOffs(97, 0).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(-2.5F, 1.0F, -3.0F, 0.40980330836826856F, -1.0471975511965976F, 0.8651597102135892F));
        var part0 = part14.addOrReplaceChild("arm_right2", CubeListBuilder.create()
                .texOffs(97, 4).mirror(false).addBox(-0.51F, 0.0F, -1.0F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(0.0F, 1.5F, 0.5F, -0.9105382707654417F, 0.0F, 0.0F));
        part0.addOrReplaceChild("wing_right2", CubeListBuilder.create()
                .texOffs(97, 6).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 3F, 3F),
                PartPose.offsetAndRotation(-0.5F, 0.0F, 0.0F, 0.0F, 0.4553564018453205F, 0.0F));
        part14.addOrReplaceChild("wing_right1", CubeListBuilder.create()
                .texOffs(97, 11).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(-0.5F, -0.5F, 0.5F, 0.0F, 0.9105382707654417F, 0.0F));
        var part18 = part19.addOrReplaceChild("leg_right1", CubeListBuilder.create()
                .texOffs(97, 17).mirror(false).addBox(-1.0F, -1.0F, -1.0F, 1F, 2F, 2F),
                PartPose.offsetAndRotation(-1.5F, 1.0F, 1.0F, 0.36425021489121656F, 0.27314402793711257F, 0.36425021489121656F));
        part18.addOrReplaceChild("leg_right2", CubeListBuilder.create()
                .texOffs(97, 22).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(0.0F, 1.0F, -1.0F, 0.40980330836826856F, 0.0F, 0.0F));
        var part24 = root.addOrReplaceChild("egg_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-5.0F, -2.0F, -5.0F, 10F, 2F, 10F),
                PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part23 = part24.addOrReplaceChild("egg1", CubeListBuilder.create()
                .texOffs(0, 13).mirror(false).addBox(-6.0F, -8.0F, -6.0F, 12F, 8F, 12F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part23.addOrReplaceChild("egg2", CubeListBuilder.create()
                .texOffs(0, 34).mirror(false).addBox(-5.0F, -4.0F, -5.0F, 10F, 4F, 10F),
                PartPose.offsetAndRotation(0.0F, -8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}

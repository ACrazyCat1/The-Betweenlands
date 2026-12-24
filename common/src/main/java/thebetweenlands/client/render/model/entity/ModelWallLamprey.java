package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelWallLamprey<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelWallLamprey(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part16 = root.addOrReplaceChild("body_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-4.0F, -6.0F, -4.0F, 8F, 8F, 8F),
                PartPose.offsetAndRotation(0.0F, 22.0F, 1.0F, -0.31869712141416456F, 0.0F, 0.0F));
        var part19 = part16.addOrReplaceChild("head_base", CubeListBuilder.create()
                .texOffs(0, 17).mirror(false).addBox(-4.0F, 0.0F, -3.0F, 8F, 8F, 3F),
                PartPose.offsetAndRotation(0.01F, -6.0F, -4.0F, 0.136659280431156F, 0.0F, 0.0F));
        part19.addOrReplaceChild("eye_right", CubeListBuilder.create()
                .texOffs(7, 53).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 1F, 2F, 2F),
                PartPose.offsetAndRotation(-4.0F, 3.0F, -3.0F, 0.0F, 0.091106186954104F, -0.136659280431156F));
        var part15 = part19.addOrReplaceChild("head_mid", CubeListBuilder.create()
                .texOffs(0, 29).mirror(false).addBox(-4.0F, 0.0F, -3.0F, 8F, 8F, 3F),
                PartPose.offsetAndRotation(0.01F, 0.0F, -3.0F, 0.136659280431156F, 0.0F, 0.0F));
        var part9 = part15.addOrReplaceChild("head_front", CubeListBuilder.create()
                .texOffs(0, 41).mirror(false).addBox(-4.0F, 0.0F, -3.0F, 8F, 8F, 3F),
                PartPose.offsetAndRotation(0.01F, 0.0F, -3.0F, 0.136659280431156F, 0.0F, 0.0F));
        var part3 = part9.addOrReplaceChild("mouthpart_top", CubeListBuilder.create()
                .texOffs(33, 0).mirror(false).addBox(-4.0F, -1.0F, -2.0F, 8F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.045553093477052F, 0.0F, 0.0F));
        part3.addOrReplaceChild("mouthpart_corner3", CubeListBuilder.create()
                .texOffs(33, 27).mirror(false).addBox(-1.0F, -1.0F, -2.0F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(-4.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part3.addOrReplaceChild("mouthpart_corner2", CubeListBuilder.create()
                .texOffs(42, 22).mirror(false).addBox(0.0F, 0.0F, -2.0F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(4.0F, 7.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part3.addOrReplaceChild("mouthpart_corner4", CubeListBuilder.create()
                .texOffs(42, 27).mirror(false).addBox(-1.0F, 0.0F, -2.0F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(-4.0F, 7.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part3.addOrReplaceChild("teeth1", CubeListBuilder.create()
                .texOffs(33, 32).mirror(false).addBox(-3.0F, 0.0F, 0.0F, 6F, 6F, 0F),
                PartPose.offsetAndRotation(0.0F, 1.0F, -0.5F, 0.0F, 0.0F, 0.0F));
        part3.addOrReplaceChild("mouthpart_left", CubeListBuilder.create()
                .texOffs(33, 12).mirror(false).addBox(0.0F, -3.0F, -2.0F, 2F, 6F, 3F),
                PartPose.offsetAndRotation(3.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part3.addOrReplaceChild("mouthpart_corner1", CubeListBuilder.create()
                .texOffs(33, 22).mirror(false).addBox(0.0F, -1.0F, -2.0F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(4.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part3.addOrReplaceChild("teeth2", CubeListBuilder.create()
                .texOffs(46, 32).mirror(false).addBox(-3.0F, 0.0F, 0.0F, 6F, 6F, 0F),
                PartPose.offsetAndRotation(0.0F, 1.0F, -1.0F, 0.0F, 0.0F, 0.0F));
        part3.addOrReplaceChild("teeth3", CubeListBuilder.create()
                .texOffs(33, 39).mirror(false).addBox(-3.0F, 0.0F, 0.0F, 6F, 6F, 0F),
                PartPose.offsetAndRotation(0.0F, 1.0F, -1.5F, 0.0F, 0.0F, 0.0F));
        part3.addOrReplaceChild("mouthpart_bottom", CubeListBuilder.create()
                .texOffs(33, 6).mirror(false).addBox(-4.0F, 0.0F, -2.0F, 8F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 7.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part3.addOrReplaceChild("mouthpart_right", CubeListBuilder.create()
                .texOffs(44, 12).mirror(false).addBox(-2.0F, -3.0F, -2.0F, 2F, 6F, 3F),
                PartPose.offsetAndRotation(-3.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part4 = part9.addOrReplaceChild("nostril_right1", CubeListBuilder.create()
                .texOffs(33, 50).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 1F, 0F, 2F),
                PartPose.offsetAndRotation(-4.0F, 0.0F, -2.0F, 0.0F, 0.0F, -0.9105382707654417F));
        var part20 = part4.addOrReplaceChild("nostril_right2", CubeListBuilder.create()
                .texOffs(36, 50).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 2F, 0F, 2F),
                PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, 0.0F, 0.136659280431156F, 0.0F));
        part20.addOrReplaceChild("nostril_right3", CubeListBuilder.create()
                .texOffs(40, 50).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 2F, 0F, 3F),
                PartPose.offsetAndRotation(-2.0F, 0.0F, 0.0F, 0.0F, 0.136659280431156F, 0.0F));
        part9.addOrReplaceChild("teeth4", CubeListBuilder.create()
                .texOffs(46, 39).mirror(false).addBox(-2.0F, -2.0F, -1.0F, 4F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 4.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        var part11 = part9.addOrReplaceChild("nostril_left1", CubeListBuilder.create()
                .texOffs(33, 46).mirror(false).addBox(0.0F, 0.0F, 0.0F, 1F, 0F, 2F),
                PartPose.offsetAndRotation(4.0F, 0.0F, -2.0F, 0.0F, 0.0F, 0.9105382707654417F));
        var part8 = part11.addOrReplaceChild("nostril_left2", CubeListBuilder.create()
                .texOffs(36, 46).mirror(false).addBox(0.0F, 0.0F, 0.0F, 2F, 0F, 2F),
                PartPose.offsetAndRotation(1.0F, 0.0F, 0.0F, 0.0F, -0.136659280431156F, 0.0F));
        part8.addOrReplaceChild("nostril_left3", CubeListBuilder.create()
                .texOffs(40, 46).mirror(false).addBox(0.0F, 0.0F, 0.0F, 2F, 0F, 3F),
                PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.0F, -0.136659280431156F, 0.0F));
        part15.addOrReplaceChild("fancyflap_right1", CubeListBuilder.create()
                .texOffs(38, 54).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 2F, 0F, 2F),
                PartPose.offsetAndRotation(-4.0F, 0.0F, -2.0F, 0.0F, 0.0F, -1.1838568316277536F));
        part15.addOrReplaceChild("fancyflap_left1", CubeListBuilder.create()
                .texOffs(33, 54).mirror(false).addBox(0.0F, 0.0F, 0.0F, 2F, 0F, 2F),
                PartPose.offsetAndRotation(4.0F, 0.0F, -2.0F, 0.0F, 0.0F, 1.1838568316277536F));
        part19.addOrReplaceChild("eye_left", CubeListBuilder.create()
                .texOffs(0, 53).mirror(false).addBox(0.0F, 0.0F, 0.0F, 1F, 2F, 2F),
                PartPose.offsetAndRotation(4.0F, 3.0F, -3.0F, 0.0F, -0.091106186954104F, 0.136659280431156F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}

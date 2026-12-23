package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelOlm<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelOlm(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part20 = root.addOrReplaceChild("body_main", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-1.0F, 0.0F, -4.0F, 2F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, 21.0F, 8.0F, 0.0F, 0.0F, 0.0F));
        var part0 = part20.addOrReplaceChild("leg_back_right1a", CubeListBuilder.create()
                .texOffs(20, 21).mirror(false).addBox(-2.0F, 0.0F, -1.0F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(-1.0F, 1.0F, -0.5F, 0.0F, -0.22759093446006054F, -0.4553564018453205F));
        part0.addOrReplaceChild("leg_back_right1b", CubeListBuilder.create()
                .texOffs(20, 24).mirror(false).addBox(-2.0F, 0.01F, -1.0F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(-2.0F, 0.0F, 0.0F, 0.0F, -0.36425021489121656F, 0.0F));
        var part10 = part20.addOrReplaceChild("body2", CubeListBuilder.create()
                .texOffs(0, 7).mirror(false).addBox(-1.0F, 0.0F, -4.0F, 2F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.0F, 0.0F, 0.0F));
        var part14 = part10.addOrReplaceChild("body3", CubeListBuilder.create()
                .texOffs(0, 14).mirror(false).addBox(-1.0F, 0.0F, -4.0F, 2F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.0F, 0.0F, 0.0F));
        var part11 = part14.addOrReplaceChild("body4", CubeListBuilder.create()
                .texOffs(0, 21).mirror(false).addBox(-1.0F, 0.0F, -4.0F, 2F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.0F, 0.0F, 0.0F));
        var part18 = part11.addOrReplaceChild("leg_front_right1a", CubeListBuilder.create()
                .texOffs(13, 21).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(-1.0F, 1.0F, -3.0F, 0.0F, 0.40980330836826856F, -0.5462880558742251F));
        part18.addOrReplaceChild("leg_front_right1b", CubeListBuilder.create()
                .texOffs(13, 24).mirror(false).addBox(-2.0F, 0.01F, -1.0F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(-2.0F, 0.0F, 1.0F, 0.0F, -0.9105382707654417F, 0.0F));
        var part22 = part11.addOrReplaceChild("leg_front_left1a", CubeListBuilder.create()
                .texOffs(13, 21).mirror(false).addBox(0.0F, 0.0F, 0.0F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(1.0F, 1.0F, -3.0F, 0.0F, -0.40980330836826856F, 0.5462880558742251F));
        part22.addOrReplaceChild("leg_front_left1b", CubeListBuilder.create()
                .texOffs(13, 24).mirror(false).addBox(0.0F, 0.01F, -1.0F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(2.0F, 0.0F, 1.0F, 0.0F, 0.9105382707654417F, 0.0F));
        var part25 = part11.addOrReplaceChild("head1", CubeListBuilder.create()
                .texOffs(0, 28).mirror(false).addBox(-1.5F, 0.0F, -2.0F, 3F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.18203784098300857F, 0.0F, 0.0F));
        var part1 = part25.addOrReplaceChild("head2", CubeListBuilder.create()
                .texOffs(11, 28).mirror(false).addBox(-1.0F, 0.0F, -2.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        part1.addOrReplaceChild("snout", CubeListBuilder.create()
                .texOffs(20, 29).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(0.01F, 0.0F, -2.0F, 0.8196066167365371F, 0.0F, 0.0F));
        part1.addOrReplaceChild("gills_top", CubeListBuilder.create()
                .texOffs(21, 9).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 0F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4553564018453205F, 0.0F, 0.0F));
        var part12 = part25.addOrReplaceChild("gills_left1a", CubeListBuilder.create()
                .texOffs(22, 10).mirror(false).addBox(0.0F, -2.0F, 0.0F, 0F, 2F, 1F),
                PartPose.offsetAndRotation(1.5F, 2.0F, 0.0F, 0.22759093446006054F, 0.18203784098300857F, 0.0F));
        part12.addOrReplaceChild("gills_left1b", CubeListBuilder.create()
                .texOffs(25, 10).mirror(false).addBox(0.0F, -2.0F, 0.0F, 0F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.0F, 0.136659280431156F, 0.0F));
        var part26 = part25.addOrReplaceChild("gills_right1a", CubeListBuilder.create()
                .texOffs(22, 13).mirror(false).addBox(0.0F, -2.0F, 0.0F, 0F, 2F, 1F),
                PartPose.offsetAndRotation(-1.5F, 2.0F, 0.0F, 0.22759093446006054F, -0.18203784098300857F, 0.0F));
        part26.addOrReplaceChild("gills_right1b", CubeListBuilder.create()
                .texOffs(25, 13).mirror(false).addBox(0.0F, -2.0F, 0.0F, 0F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.0F, -0.136659280431156F, 0.0F));
        var part13 = part20.addOrReplaceChild("leg_back_left1a", CubeListBuilder.create()
                .texOffs(20, 21).mirror(false).addBox(0.0F, 0.0F, -1.0F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(1.0F, 1.0F, -0.5F, 0.0F, 0.22759093446006054F, 0.4553564018453205F));
        part13.addOrReplaceChild("leg_back_left1b", CubeListBuilder.create()
                .texOffs(20, 24).mirror(false).addBox(0.0F, 0.01F, -1.0F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.0F, 0.36425021489121656F, 0.0F));
        var part21 = part20.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(13, 0).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.045553093477052F, 0.0F, 0.0F));
        var part7 = part21.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(13, 6).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, -0.045553093477052F, 0.0F, 0.0F));
        part7.addOrReplaceChild("tail2_fin", CubeListBuilder.create()
                .texOffs(22, -3).mirror(false).addBox(0.0F, -0.5F, 0.0F, 0F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part5 = part7.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(13, 12).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 1.0F, 3.0F, -0.045553093477052F, 0.0F, 0.0F));
        part5.addOrReplaceChild("tail3_fin", CubeListBuilder.create()
                .texOffs(22, -1).mirror(false).addBox(0.0F, -1.5F, 0.0F, 0F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part19 = part5.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(13, 17).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, -0.136659280431156F, 0.0F, 0.0F));
        part19.addOrReplaceChild("tail4_fin", CubeListBuilder.create()
                .texOffs(22, 2).mirror(false).addBox(0.0F, -1.5F, 0.0F, 0F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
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

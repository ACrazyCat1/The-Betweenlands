package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelJellyfish<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelJellyfish(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part18 = root.addOrReplaceChild("main", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part11 = part18.addOrReplaceChild("mesogloea_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-1.5F, -10.0F, -1.5F, 3F, 10F, 3F),
                PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part0 = part11.addOrReplaceChild("tentacles_right1a", CubeListBuilder.create()
                .texOffs(21, -3).mirror(false).addBox(0.0F, 0.0F, -1.5F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(-1.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.091106186954104F));
        var part16 = part0.addOrReplaceChild("tentacles_right1b", CubeListBuilder.create()
                .texOffs(21, 2).mirror(false).addBox(0.0F, 0.0F, -1.5F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, -0.136659280431156F));
        part16.addOrReplaceChild("tentacles_right1c", CubeListBuilder.create()
                .texOffs(21, 7).mirror(false).addBox(0.0F, 0.0F, -1.5F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, -0.0017453292519943296F, 0.091106186954104F));
        var part3 = part11.addOrReplaceChild("tentacles_left1a", CubeListBuilder.create()
                .texOffs(14, 12).mirror(false).addBox(0.0F, 0.0F, -1.5F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(1.5F, 0.0F, 0.0F, 0.0F, 0.0F, -0.091106186954104F));
        var part1 = part3.addOrReplaceChild("tentacles_left1b", CubeListBuilder.create()
                .texOffs(14, 17).mirror(false).addBox(0.0F, 0.0F, -1.5F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.136659280431156F));
        part1.addOrReplaceChild("tentacles_left1c", CubeListBuilder.create()
                .texOffs(14, 22).mirror(false).addBox(0.0F, 0.0F, -1.5F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, -0.091106186954104F));
        var part6 = part11.addOrReplaceChild("tentacles_front1a", CubeListBuilder.create()
                .texOffs(14, 0).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.5F, -0.091106186954104F, 0.0F, 0.0F));
        var part10 = part6.addOrReplaceChild("tentacles_front1b", CubeListBuilder.create()
                .texOffs(14, 5).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.136659280431156F, 0.0F, 0.0F));
        part10.addOrReplaceChild("tentacles_front_1c", CubeListBuilder.create()
                .texOffs(14, 10).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, -0.091106186954104F, 0.0F, 0.0F));
        var part9 = part11.addOrReplaceChild("tentacles_back1a", CubeListBuilder.create()
                .texOffs(21, 15).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 1.5F, 0.091106186954104F, 0.0F, 0.0F));
        var part14 = part9.addOrReplaceChild("tentacles_back1b", CubeListBuilder.create()
                .texOffs(21, 20).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, -0.136659280431156F, 0.0F, 0.0F));
        part14.addOrReplaceChild("tentacles_back1c", CubeListBuilder.create()
                .texOffs(21, 25).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.091106186954104F, 0.0F, 0.0F));
        var part15 = part11.addOrReplaceChild("mouth", CubeListBuilder.create()
                .texOffs(0, 14).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part15.addOrReplaceChild("oral_arm_right1a", CubeListBuilder.create()
                .texOffs(7, 16).mirror(false).addBox(0.0F, 0.0F, -1.5F, 0F, 5F, 3F),
                PartPose.offsetAndRotation(-1.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part15.addOrReplaceChild("oral_arm_left1a", CubeListBuilder.create()
                .texOffs(0, 22).mirror(false).addBox(0.0F, 0.0F, -1.5F, 0F, 5F, 3F),
                PartPose.offsetAndRotation(1.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part15.addOrReplaceChild("oral_arm_front1a", CubeListBuilder.create()
                .texOffs(0, 19).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 5F, 0F),
                PartPose.offsetAndRotation(0.0F, 2.0F, -1.0F, 0.0F, 0.0F, 0.0F));
        part15.addOrReplaceChild("oral_arm_back1a", CubeListBuilder.create()
                .texOffs(7, 25).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 5F, 0F),
                PartPose.offsetAndRotation(0.0F, 1.5F, 1.0F, 0.0F, 0.0F, 0.0F));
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

package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelJellyfishCave<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelJellyfishCave(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part19 = root.addOrReplaceChild("main", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part3 = part19.addOrReplaceChild("mouth", CubeListBuilder.create()
                .texOffs(0, 7).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part14 = part3.addOrReplaceChild("oral_arm1a", CubeListBuilder.create()
                .texOffs(17, 0).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.22759093446006054F, 0.7853981633974483F, 0.0F));
        var part5 = part14.addOrReplaceChild("oral_arm1b", CubeListBuilder.create()
                .texOffs(17, 4).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, -0.5009094953223726F, 0.0F, 0.0F));
        var part10 = part5.addOrReplaceChild("oral_arm1c", CubeListBuilder.create()
                .texOffs(17, 8).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.5009094953223726F, 0.0F, 0.0F));
        var part17 = part10.addOrReplaceChild("oral_arm1d", CubeListBuilder.create()
                .texOffs(17, 12).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, -0.31869712141416456F, 0.0F, 0.0F));
        part17.addOrReplaceChild("oral_arm1e", CubeListBuilder.create()
                .texOffs(17, 16).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.091106186954104F, 0.0F, 0.0F));
        var part9 = part19.addOrReplaceChild("mesoglea_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-2.0F, -2.0F, -2.0F, 4F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part0 = part9.addOrReplaceChild("tentacles_front1a", CubeListBuilder.create()
                .texOffs(0, 11).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 3F, 0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.5F, 0.091106186954104F, 0.0F, 0.0F));
        var part13 = part0.addOrReplaceChild("tentacles_front1b", CubeListBuilder.create()
                .texOffs(0, 14).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 3F, 0F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, -0.091106186954104F, 0.0F, 0.0F));
        part13.addOrReplaceChild("tentacles_front1c", CubeListBuilder.create()
                .texOffs(0, 17).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 3F, 0F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, -0.091106186954104F, 0.0F, 0.0F));
        var part1 = part9.addOrReplaceChild("tentacles_left1a", CubeListBuilder.create()
                .texOffs(0, 18).mirror(false).addBox(0.0F, 0.0F, -1.5F, 0F, 3F, 3F),
                PartPose.offsetAndRotation(1.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.091106186954104F));
        var part16 = part1.addOrReplaceChild("tentacles_left1b", CubeListBuilder.create()
                .texOffs(0, 21).mirror(false).addBox(0.0F, 0.0F, -1.5F, 0F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, -0.091106186954104F));
        part16.addOrReplaceChild("tentacles_left1c", CubeListBuilder.create()
                .texOffs(0, 24).mirror(false).addBox(0.0F, 0.0F, -1.5F, 0F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, -0.091106186954104F));
        var part11 = part19.addOrReplaceChild("tentacles_right1a", CubeListBuilder.create()
                .texOffs(7, 18).mirror(false).addBox(0.0F, 0.0F, -1.5F, 0F, 3F, 3F),
                PartPose.offsetAndRotation(-1.5F, 0.0F, 0.0F, 0.0F, 0.0F, -0.091106186954104F));
        var part8 = part11.addOrReplaceChild("tentacles_right1b", CubeListBuilder.create()
                .texOffs(7, 21).mirror(false).addBox(0.0F, 0.0F, -1.5F, 0F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.091106186954104F));
        part8.addOrReplaceChild("tentacles_right1c", CubeListBuilder.create()
                .texOffs(7, 24).mirror(false).addBox(0.0F, 0.0F, -1.5F, 0F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.091106186954104F));
        var part12 = part19.addOrReplaceChild("tentacles_back1a", CubeListBuilder.create()
                .texOffs(7, 11).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 3F, 0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 1.5F, -0.091106186954104F, 0.0F, 0.0F));
        var part18 = part12.addOrReplaceChild("tentacles_back1b", CubeListBuilder.create()
                .texOffs(7, 14).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 3F, 0F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.091106186954104F, 0.0F, 0.0F));
        part18.addOrReplaceChild("tentacles_back1c", CubeListBuilder.create()
                .texOffs(7, 17).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 3F, 0F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.091106186954104F, 0.0F, 0.0F));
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

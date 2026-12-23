package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelCaveFish<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelCaveFish(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part0 = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(12, 0).mirror(true).addBox(-1.0F, -1.5F, -0.5F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 14.1F, -3.8F, 0.8726646259971648F, 0.0F, 0.0F));
        part0.addOrReplaceChild("head_1", CubeListBuilder.create()
                .texOffs(21, 0).mirror(true).addBox(-1.0F, -0.8F, -1.0F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -0.5F, -0.4553564018453205F, 0.0F, 0.0F));
        var part7 = part0.addOrReplaceChild("eye_left", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-0.5F, -1.5F, -1.5F, 2F, 3F, 3F),
                PartPose.offsetAndRotation(1.0F, -0.5F, 2.0F, 0.0F, 0.17453292519943295F, -0.17453292519943295F));
        part7.addOrReplaceChild("eye_left_2", CubeListBuilder.create()
                .texOffs(0, 7).mirror(false).addBox(1.5F, -1.0F, -1.0F, 1F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part18 = part0.addOrReplaceChild("eye_right", CubeListBuilder.create()
                .texOffs(22, 3).mirror(false).addBox(-1.5F, -1.5F, -1.5F, 2F, 3F, 3F),
                PartPose.offsetAndRotation(-1.0F, -0.5F, 2.0F, 0.0F, -0.17453292519943295F, 0.17453292519943295F));
        part18.addOrReplaceChild("eye_right_2", CubeListBuilder.create()
                .texOffs(24, 10).mirror(false).addBox(-2.5F, -1.0F, -1.0F, 1F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part10 = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(11, 5).mirror(false).addBox(-1.0F, -2.0F, 0.0F, 2F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 14.0F, -4.0F, 0.0F, 0.0F, 0.0F));
        part10.addOrReplaceChild("ventral_fin_right", CubeListBuilder.create()
                .texOffs(0, 13).mirror(true).addBox(0.0F, -0.5F, -0.5F, 0F, 2F, 1F),
                PartPose.offsetAndRotation(1.0F, 1.0F, 2.0F, 0.6981317007977318F, 0.0F, -0.3490658503988659F));
        part10.addOrReplaceChild("ventral_fin_left", CubeListBuilder.create()
                .texOffs(8, 13).mirror(true).addBox(0.0F, -0.5F, -0.5F, 0F, 2F, 1F),
                PartPose.offsetAndRotation(-1.0F, 1.0F, 2.0F, 0.6981317007977318F, 0.0F, 0.3490658503988659F));
        var part8 = part10.addOrReplaceChild("body_2", CubeListBuilder.create()
                .texOffs(13, 17).mirror(true).addBox(-1.0F, -1.5F, 0.0F, 2F, 3F, 1F),
                PartPose.offsetAndRotation(0.0F, -0.53F, 2.7F, -0.14433872913993104F, 0.0F, 0.0F));
        var part6 = part8.addOrReplaceChild("body_3", CubeListBuilder.create()
                .texOffs(11, 12).mirror(false).addBox(-1.5F, -1.0F, -1.0F, 3F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.7853981633974483F, 0.0F, 0.0F));
        var part2 = part6.addOrReplaceChild("body_4", CubeListBuilder.create()
                .texOffs(13, 22).mirror(true).addBox(-0.5F, 0.0F, -1.0F, 1F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.3F, 1.0F, 0.6981317007977318F, 0.0F, 0.0F));
        part2.addOrReplaceChild("dorsal_fin_2", CubeListBuilder.create()
                .texOffs(7, 16).mirror(true).addBox(0.0F, 0.0F, 0.0F, 0F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.0F));
        var part14 = part2.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(13, 27).mirror(true).addBox(-0.5F, 0.0F, -1.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part14.addOrReplaceChild("tail_fin", CubeListBuilder.create()
                .texOffs(0, 14).mirror(true).addBox(0.0F, -0.5F, -3.0F, 0F, 5F, 5F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part2.addOrReplaceChild("anal_fin", CubeListBuilder.create()
                .texOffs(4, 16).mirror(true).addBox(0.0F, -0.5F, -1.0F, 0F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.7F, -1.0F, 0.0F, 0.0F, 0.0F));
        part10.addOrReplaceChild("pectoral_fin_right", CubeListBuilder.create()
                .texOffs(0, 10).mirror(true).addBox(0.0F, -0.5F, 0.0F, 0F, 1F, 2F),
                PartPose.offsetAndRotation(1.5F, -0.5F, 2.3F, 0.0F, 0.3490658503988659F, 0.0F));
        part10.addOrReplaceChild("dorsal_fin", CubeListBuilder.create()
                .texOffs(3, 12).mirror(true).addBox(0.0F, -2.0F, 0.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 1.8F, -0.4363323129985824F, 0.0F, 0.0F));
        part10.addOrReplaceChild("pectoral_fin_left", CubeListBuilder.create()
                .texOffs(6, 10).mirror(true).addBox(0.0F, -0.5F, 0.0F, 0F, 1F, 2F),
                PartPose.offsetAndRotation(-1.5F, -0.5F, 2.3F, 0.0F, -0.3490658503988659F, 0.0F));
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

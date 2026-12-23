package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelGreeblingVolarpadFloater<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelGreeblingVolarpadFloater(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part4 = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(71, 9).mirror(false).addBox(-2.0F, -4.0F, -1.5F, 4F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 19.5F, 1.3F, 0.0F, 0.0F, 0.33161255787892263F));
        var part5 = part4.addOrReplaceChild("chest", CubeListBuilder.create()
                .texOffs(71, 0).mirror(false).addBox(-2.5F, -3.5F, -2.0F, 5F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, -3.4F, 0.0F, 0.5462880558742251F, 0.0F, 0.0F));
        var part0 = part5.addOrReplaceChild("arm_left_upper", CubeListBuilder.create()
                .texOffs(96, 0).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(2.5F, -2.7F, 0.5F, -0.3565707661824416F, 0.045553093477052F, -0.36425021489121656F));
        part0.addOrReplaceChild("arm_left_lower", CubeListBuilder.create()
                .texOffs(101, 0).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, -0.6829473363053812F, 0.0F, 0.0F));
        var part2 = part5.addOrReplaceChild("head_main", CubeListBuilder.create()
                .texOffs(71, 17).mirror(false).addBox(-2.0F, -3.0F, -3.0F, 4F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, -3.8F, -0.5F, -0.5918411493512771F, 0.0F, 0.0F));
        part2.addOrReplaceChild("jaw_main", CubeListBuilder.create()
                .texOffs(71, 25).mirror(false).addBox(-1.5F, -0.0F, -2.0F, 3F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.5009094953223726F, 0.0F, 0.0F));
        part2.addOrReplaceChild("nose", CubeListBuilder.create()
                .texOffs(82, 25).mirror(false).addBox(-0.5F, -2.0F, -1.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, -0.22759093446006054F, 0.0F, 0.0F));
        part2.addOrReplaceChild("jaw_back", CubeListBuilder.create()
                .texOffs(88, 21).mirror(false).addBox(-2.0F, 0.0F, -1.0F, 4F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part2.addOrReplaceChild("ear_left", CubeListBuilder.create()
                .texOffs(87, 25).mirror(false).addBox(-1.0F, -2.0F, 0.0F, 5F, 3F, 0F),
                PartPose.offsetAndRotation(2.0F, -1.5F, -0.5F, -0.091106186954104F, -0.5918411493512771F, -0.5009094953223726F));
        part2.addOrReplaceChild("ear_right", CubeListBuilder.create()
                .texOffs(87, 29).mirror(false).addBox(-4.0F, -2.0F, 0.0F, 5F, 3F, 0F),
                PartPose.offsetAndRotation(-2.0F, -1.5F, -0.5F, -0.091106186954104F, 0.5918411493512771F, 0.5009094953223726F));
        var part14 = part5.addOrReplaceChild("arm_right_upper", CubeListBuilder.create()
                .texOffs(106, 0).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(-2.5F, -2.7F, 0.5F, 2.882760325519034F, -0.2937389131106456F, -0.6033603224144397F));
        part14.addOrReplaceChild("arm_right_lower", CubeListBuilder.create()
                .texOffs(111, 0).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, -0.2284635990860578F, 0.045553093477052F, -0.8134979643545569F));
        var part6 = part4.addOrReplaceChild("legleft1", CubeListBuilder.create()
                .texOffs(116, 0).mirror(false).addBox(-0.4F, -0.5F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(1.7F, -0.4F, 0.0F, -0.5462880558742251F, -0.06300638599699529F, -0.40980330836826856F));
        part6.addOrReplaceChild("leg_left_lower", CubeListBuilder.create()
                .texOffs(121, 0).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.6829473363053812F, -0.045553093477052F, 0.045553093477052F));
        var part8 = part4.addOrReplaceChild("legright1", CubeListBuilder.create()
                .texOffs(116, 5).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-1.7F, -0.4F, 0.0F, -0.1623156204354726F, -0.02426007660272119F, 0.2527236756887789F));
        part8.addOrReplaceChild("leg_right_lower", CubeListBuilder.create()
                .texOffs(121, 5).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.42114794850623166F, 0.0F, 0.0F));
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

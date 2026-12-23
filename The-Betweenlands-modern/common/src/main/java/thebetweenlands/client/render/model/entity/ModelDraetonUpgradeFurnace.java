package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelDraetonUpgradeFurnace<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelDraetonUpgradeFurnace(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part4 = root.addOrReplaceChild("furnace_mainrotation", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part14 = part4.addOrReplaceChild("furnace_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-2.0F, 0.0F, -4.0F, 8F, 4F, 8F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.045553093477052F));
        var part2 = part14.addOrReplaceChild("support2a", CubeListBuilder.create()
                .texOffs(33, 10).mirror(false).addBox(-4.0F, 0.0F, -1.0F, 4F, 2F, 2F),
                PartPose.offsetAndRotation(5.0F, 3.0F, -2.99F, 0.0F, 0.0F, -0.091106186954104F));
        part2.addOrReplaceChild("support2b", CubeListBuilder.create()
                .texOffs(33, 15).mirror(false).addBox(-5.0F, 0.0F, -1.0F, 5F, 2F, 2F),
                PartPose.offsetAndRotation(-4.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.40980330836826856F));
        var part3 = part14.addOrReplaceChild("furnace_topside1", CubeListBuilder.create()
                .texOffs(0, 13).mirror(false).addBox(-6.0F, -4.0F, 0.0F, 6F, 4F, 2F),
                PartPose.offsetAndRotation(6.0F, 0.0F, 1.99F, 0.0F, 0.0F, -0.091106186954104F));
        part3.addOrReplaceChild("connection1", CubeListBuilder.create()
                .texOffs(22, 13).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(-5.0F, -2.0F, 2.0F, 0.0F, -0.22759093446006054F, 0.0F));
        part3.addOrReplaceChild("cornerpiece1", CubeListBuilder.create()
                .texOffs(17, 13).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part14.addOrReplaceChild("burnhatch", CubeListBuilder.create()
                .texOffs(11, 22).mirror(false).addBox(-0.5F, -3.0F, -3.0F, 1F, 3F, 6F),
                PartPose.offsetAndRotation(6.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.091106186954104F));
        var part12 = part14.addOrReplaceChild("support1a", CubeListBuilder.create()
                .texOffs(33, 0).mirror(false).addBox(-4.0F, 0.0F, -1.0F, 4F, 2F, 2F),
                PartPose.offsetAndRotation(5.0F, 3.0F, 2.99F, 0.0F, 0.0F, -0.091106186954104F));
        part12.addOrReplaceChild("support1b", CubeListBuilder.create()
                .texOffs(33, 5).mirror(false).addBox(-5.0F, 0.0F, -1.0F, 5F, 2F, 2F),
                PartPose.offsetAndRotation(-4.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.40980330836826856F));
        var part15 = part14.addOrReplaceChild("furnace_topside2", CubeListBuilder.create()
                .texOffs(0, 20).mirror(false).addBox(-6.0F, -4.0F, -2.0F, 6F, 4F, 2F),
                PartPose.offsetAndRotation(6.0F, 0.0F, -1.99F, 0.0F, 0.0F, -0.091106186954104F));
        part15.addOrReplaceChild("connection2", CubeListBuilder.create()
                .texOffs(22, 17).mirror(false).addBox(-1.0F, -1.0F, -1.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(-5.0F, -2.0F, -2.0F, 0.0F, 0.22759093446006054F, 0.0F));
        var part10 = part15.addOrReplaceChild("furnace_top1", CubeListBuilder.create()
                .texOffs(34, 23).mirror(false).addBox(-6.0F, -2.0F, -3.0F, 6F, 2F, 6F),
                PartPose.offsetAndRotation(0.0F, -4.0F, 2.0F, 0.0F, 0.0F, 0.0F));
        part10.addOrReplaceChild("furnace_backplate", CubeListBuilder.create()
                .texOffs(0, 23).mirror(false).addBox(0.0F, 0.0F, -2.0F, 0F, 4F, 4F),
                PartPose.offsetAndRotation(-5.8F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part15.addOrReplaceChild("cornerpiece2", CubeListBuilder.create()
                .texOffs(17, 16).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part16 = part15.addOrReplaceChild("poker1", CubeListBuilder.create()
                .texOffs(27, 13).mirror(false).addBox(-0.5F, -2.0F, -1.0F, 1F, 6F, 1F),
                PartPose.offsetAndRotation(-3.0F, -1.5F, -2.0F, 0.0F, 0.31869712141416456F, 0.0F));
        part16.addOrReplaceChild("poker2", CubeListBuilder.create()
                .texOffs(27, 21).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, -0.31869712141416456F, 0.0F, 0.0F));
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

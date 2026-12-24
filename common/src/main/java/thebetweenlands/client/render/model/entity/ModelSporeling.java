package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelSporeling<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelSporeling(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-1.5F, 0F, -1.5F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0F, 18F, 0F, 0.1115358F, 0F, 0F));
        root.addOrReplaceChild("legleft1", CubeListBuilder.create()
                .texOffs(0, 7).mirror(false).addBox(0.04F, 2.2F, -1F, 1F, 2F, 2F),
                PartPose.offsetAndRotation(0F, 18F, 0F, -0.0371705F, 0F, -0.1487144F));
        root.addOrReplaceChild("legright1", CubeListBuilder.create()
                .texOffs(7, 7).mirror(false).addBox(-1F, 2.2F, -1F, 1F, 2F, 2F),
                PartPose.offsetAndRotation(0F, 18F, 0F, -0.0371705F, 0F, 0.1487195F));
        root.addOrReplaceChild("legleft2", CubeListBuilder.create()
                .texOffs(0, 12).mirror(false).addBox(-0.35F, -0.5F, -1F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(1F, 22F, 0F, 0.2602503F, 0F, 0F));
        root.addOrReplaceChild("legright2", CubeListBuilder.create()
                .texOffs(5, 12).mirror(false).addBox(-0.65F, -0.5F, -1F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-1F, 22F, 0F, 0.2602503F, 0F, 0F));
        root.addOrReplaceChild("roots", CubeListBuilder.create()
                .texOffs(0, 17).mirror(false).addBox(-1.5F, 3F, -0.5F, 3F, 2F, 2F),
                PartPose.offsetAndRotation(0F, 18F, 0F, 0.0743654F, 0F, 0F));
        root.addOrReplaceChild("armleft", CubeListBuilder.create()
                .texOffs(0, 22).mirror(false).addBox(0F, -0.5F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(1F, 20F, 0F, -0.1487144F, -0.0743572F, -0.5948578F));
        root.addOrReplaceChild("armright", CubeListBuilder.create()
                .texOffs(5, 22).mirror(false).addBox(-1F, -0.5F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-1F, 20F, 0F, -0.1487144F, 0.074351F, 0.5948606F));
        root.addOrReplaceChild("head1", CubeListBuilder.create()
                .texOffs(20, 0).mirror(false).addBox(-2.5F, -2F, -2.5F, 5F, 2F, 5F),
                PartPose.offsetAndRotation(0F, 18F, 0F, -0.5204929F, 0F, 0F));
        root.addOrReplaceChild("head2", CubeListBuilder.create()
                .texOffs(20, 8).mirror(false).addBox(-2F, -3F, -2F, 4F, 1F, 4F),
                PartPose.offsetAndRotation(0F, 18F, 0F, -0.5204921F, 0F, 0F));
        root.addOrReplaceChild("eyeleft", CubeListBuilder.create()
                .texOffs(20, 14).mirror(false).addBox(0.5F, -2F, -2.2F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0F, 18F, 0F, -0.1115358F, 0F, 0F));
        root.addOrReplaceChild("eyeright", CubeListBuilder.create()
                .texOffs(25, 14).mirror(false).addBox(-1.5F, -2F, -2.2F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0F, 18F, 0F, -0.1115358F, 0F, 0F));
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

package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelSmollSludge<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelSmollSludge(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part1 = root.addOrReplaceChild("sludge1", CubeListBuilder.create()
                .texOffs(0, 16).mirror(false).addBox(-4.5F, -3.5F, -4.5F, 9F, 7F, 9F),
                PartPose.offsetAndRotation(0.0F, 19.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part1.addOrReplaceChild("sludge3", CubeListBuilder.create()
                .texOffs(36, 15).mirror(false).addBox(-3.5F, 3.5F, -3.5F, 7F, 1F, 7F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part1.addOrReplaceChild("sludge2", CubeListBuilder.create()
                .texOffs(36, 24).mirror(false).addBox(-3.5F, -4.5F, -3.5F, 7F, 1F, 7F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part4 = root.addOrReplaceChild("skullbase", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-2.0F, -3.0F, -3.0F, 4F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, 20.5F, 0.0F, -0.5462880558742251F, 0.0F, -0.18203784098300857F));
        var part3 = part4.addOrReplaceChild("skull2", CubeListBuilder.create()
                .texOffs(0, 8).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part3.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(0, 11).mirror(false).addBox(-2.0F, 0.0F, -3.0F, 4F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.40980330836826856F, 0.0F, 0.091106186954104F));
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

package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelSludgeBall<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelSludgeBall(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        root.addOrReplaceChild("slime2", CubeListBuilder.create()
                .texOffs(40, 32).mirror(false).addBox(-7.0F, -9.0F, -7.0F, 14F, 2F, 14F),
                PartPose.offsetAndRotation(0.0F, 15.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("slime3", CubeListBuilder.create()
                .texOffs(40, 48).mirror(false).addBox(-7.0F, 7.0F, -7.0F, 14F, 2F, 14F),
                PartPose.offsetAndRotation(0.0F, 15.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("slime1", CubeListBuilder.create()
                .texOffs(40, 0).mirror(false).addBox(-9.0F, -7.0F, -9.0F, 18F, 14F, 18F),
                PartPose.offsetAndRotation(0.0F, 15.0F, 0.0F, 0.0F, 0.0F, 0.0F));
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

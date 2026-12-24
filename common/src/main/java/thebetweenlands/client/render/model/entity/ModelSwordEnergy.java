package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelSwordEnergy<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelSwordEnergy(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        root.addOrReplaceChild("jewel1", CubeListBuilder.create()
                .texOffs(0, 7).mirror(false).addBox(-4F, -4F, -4F, 8F, 8F, 8F),
                PartPose.offsetAndRotation(0F, 16F, 0F, 0F, 0.7853982F, 0F));
        root.addOrReplaceChild("jewel2", CubeListBuilder.create()
                .texOffs(0, 7).mirror(false).addBox(-4F, -4F, -4F, 8F, 8F, 8F),
                PartPose.offsetAndRotation(0F, 16F, 0F, 0.7853982F, 0F, 0F));
        root.addOrReplaceChild("jewel3", CubeListBuilder.create()
                .texOffs(0, 7).mirror(false).addBox(-4F, -4F, -4F, 8F, 8F, 8F),
                PartPose.offsetAndRotation(0F, 16F, 0F, 0F, 0F, 0.7853982F));
        return LayerDefinition.create(mesh, 32, 64);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}

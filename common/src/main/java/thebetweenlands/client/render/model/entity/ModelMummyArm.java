package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelMummyArm<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelMummyArm(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part1 = root.addOrReplaceChild("armleft", CubeListBuilder.create()
                .texOffs(19, 32).mirror(false).addBox(0.0F, -1.0F, -1.5F, 2F, 10F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.13735741213195374F, 0.7311184236604247F, -0.4316199240181977F));
        part1.addOrReplaceChild("armleft2", CubeListBuilder.create()
                .texOffs(28, 32).mirror(false).addBox(0.0F, 0.0F, -1.5F, 2F, 10F, 2F),
                PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -0.5918411493512771F, 0.0F, 0.0F));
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

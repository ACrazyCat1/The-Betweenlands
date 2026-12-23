package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelLeech<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelLeech(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        root.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(0, 11).mirror(false).addBox(0F, 0F, 0F, 2F, 2F, 1F),
                PartPose.offsetAndRotation(-1F, 22F, -7F, 0F, 0F, 0F));
        root.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0F, 0F, 0F, 3F, 3F, 2F),
                PartPose.offsetAndRotation(-1.5F, 21F, -6F, 0F, 0F, 0F));
        root.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0F, 0F, 0F, 4F, 4F, 7F),
                PartPose.offsetAndRotation(-2F, 20F, -4F, 0F, 0F, 0F));
        root.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0F, 0F, 0F, 3F, 3F, 2F),
                PartPose.offsetAndRotation(-1.5F, 21F, 3F, 0F, 0F, 0F));
        root.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0F, 0F, 0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(-1F, 22F, 5F, 0F, 0F, 0F));
        root.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(6, 11).mirror(false).addBox(0F, 0F, 0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(-0.5F, 23F, 7F, 0F, 0F, 0F));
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

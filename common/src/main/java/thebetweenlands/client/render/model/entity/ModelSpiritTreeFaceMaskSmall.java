package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelSpiritTreeFaceMaskSmall<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelSpiritTreeFaceMaskSmall(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part2 = root.addOrReplaceChild("head_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-5.0F, -4.0F, -2.0F, 10F, 8F, 2F),
                PartPose.offsetAndRotation(0.0F, 16.5F, 8.0F, 0.0F, 0.0F, 0.0F));
        var part0 = part2.addOrReplaceChild("nose1", CubeListBuilder.create()
                .texOffs(0, 18).mirror(false).addBox(-1.5F, -3.0F, -2.0F, 3F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 3.0F, -1.0F, 0.045553093477052F, 0.0F, 0.0F));
        part0.addOrReplaceChild("nose2", CubeListBuilder.create()
                .texOffs(0, 24).mirror(false).addBox(-1.5F, -6.0F, 0.0F, 3F, 6F, 3F),
                PartPose.offsetAndRotation(0.0F, -3.0F, -2.0F, -0.18203784098300857F, 0.0F, 0.0F));
        part2.addOrReplaceChild("head2", CubeListBuilder.create()
                .texOffs(0, 11).mirror(false).addBox(-3.0F, 0.0F, 0.0F, 6F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, 3.0F, -2.0F, 0.091106186954104F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}

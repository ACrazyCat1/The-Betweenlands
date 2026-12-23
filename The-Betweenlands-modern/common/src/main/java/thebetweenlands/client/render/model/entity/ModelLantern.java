package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelLantern<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelLantern(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part0 = root.addOrReplaceChild("root", CubeListBuilder.create()
                .texOffs(218, 11).mirror(false).addBox(-2.5F, 0.0F, -2.5F, 5F, 7F, 5F)
                .texOffs(239, 13).mirror(false).addBox(-1.5F, 2.0F, -1.5F, 3F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part0.addOrReplaceChild("lanternTop", CubeListBuilder.create()
                .texOffs(218, 24).mirror(false).addBox(-3.0F, -1.0F, -3.0F, 6F, 2F, 6F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 0.0F, 0.13F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 256, 128);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}

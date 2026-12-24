package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelChiromawEgg<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelChiromawEgg(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part1 = root.addOrReplaceChild("egg_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-5.0F, -2.0F, -5.0F, 10F, 2F, 10F),
                PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part0 = part1.addOrReplaceChild("egg1", CubeListBuilder.create()
                .texOffs(0, 13).mirror(false).addBox(-6.0F, -8.0F, -6.0F, 12F, 8F, 12F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part3 = part0.addOrReplaceChild("egg2", CubeListBuilder.create()
                .texOffs(0, 34).mirror(false).addBox(-5.0F, -4.0F, -5.0F, 10F, 4F, 10F),
                PartPose.offsetAndRotation(0.0F, -8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part3.addOrReplaceChild("egg3", CubeListBuilder.create()
                .texOffs(0, 49).mirror(false).addBox(-3.0F, -2.0F, -3.0F, 6F, 2F, 6F),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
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

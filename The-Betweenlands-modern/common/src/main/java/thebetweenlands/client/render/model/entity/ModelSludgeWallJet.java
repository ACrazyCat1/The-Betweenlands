package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelSludgeWallJet<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelSludgeWallJet(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part3 = root.addOrReplaceChild("main", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-4.0F, -4.0F, -3.0F, 8F, 8F, 7F),
                PartPose.offsetAndRotation(0.0F, 19.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part3.addOrReplaceChild("shield_right", CubeListBuilder.create()
                .texOffs(0, 16).mirror(false).addBox(-3.52F, -4.01F, -4.43F, 3F, 8F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.3490658503988659F, 0.0F));
        part3.addOrReplaceChild("shield_centre", CubeListBuilder.create()
                .texOffs(10, 16).mirror(false).addBox(-2.0F, -5.0F, -4.0F, 4F, 10F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part3.addOrReplaceChild("shield_left", CubeListBuilder.create()
                .texOffs(22, 16).mirror(false).addBox(0.52F, -4.01F, -4.43F, 3F, 8F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.3490658503988659F, 0.0F));
        return LayerDefinition.create(mesh, 32, 32);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}

package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelSplodeshroom<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelSplodeshroom(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part0 = root.addOrReplaceChild("hat_main", CubeListBuilder.create()
                .texOffs(26, 0).mirror(false).addBox(-4.0F, 0.0F, -3.5F, 7F, 8F, 7F),
                PartPose.offsetAndRotation(0.0F, 13.2F, 0.0F, 0.0F, 0.0F, 0.0F));
        part0.addOrReplaceChild("hat_mid_front", CubeListBuilder.create()
                .texOffs(15, 22).mirror(false).addBox(-1.0F, -1.0F, -2.5F, 1F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part0.addOrReplaceChild("hat_right", CubeListBuilder.create()
                .texOffs(22, 19).mirror(false).addBox(-3.0F, -1.0F, -2.5F, 2F, 4F, 5F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part0.addOrReplaceChild("hat_left", CubeListBuilder.create()
                .texOffs(0, 19).mirror(false).addBox(0.0F, -1.0F, -2.5F, 2F, 4F, 5F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part0.addOrReplaceChild("hat_mid_back", CubeListBuilder.create()
                .texOffs(37, 22).mirror(false).addBox(-1.0F, -1.0F, 0.5F, 1F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part3 = root.addOrReplaceChild("stem1", CubeListBuilder.create()
                .texOffs(13, 0).mirror(false).addBox(-1.5F, -4.0F, -1.5F, 3F, 5F, 3F),
                PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, -0.13665927946567535F));
        part3.addOrReplaceChild("stem2", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, -10.0F, -1.5F, 3F, 10F, 3F),
                PartPose.offsetAndRotation(-1.5F, -4.0F, 0.0F, 0.0F, 0.0F, 0.136659280431156F));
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

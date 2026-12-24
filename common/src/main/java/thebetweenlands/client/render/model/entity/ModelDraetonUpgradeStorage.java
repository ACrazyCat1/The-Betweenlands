package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelDraetonUpgradeStorage<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelDraetonUpgradeStorage(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part0 = root.addOrReplaceChild("storage_main", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, -2.0F, -4.0F, 6F, 4F, 8F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.18203784098300857F));
        part0.addOrReplaceChild("pouch1", CubeListBuilder.create()
                .texOffs(21, 13).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 5F, 2F),
                PartPose.offsetAndRotation(3.0F, 1.0F, 4.0F, -0.136659280431156F, 0.0F, 0.0F));
        part0.addOrReplaceChild("rope_top1", CubeListBuilder.create()
                .texOffs(0, 28).mirror(false).addBox(-7.0F, -1.0F, 0.0F, 7F, 1F, 0F),
                PartPose.offsetAndRotation(6.0F, 0.0F, 4.0F, 0.0F, 0.18203784098300857F, 0.0F));
        part0.addOrReplaceChild("storage_bottom", CubeListBuilder.create()
                .texOffs(0, 14).mirror(false).addBox(-6.0F, 0.0F, -4.0F, 6F, 5F, 8F),
                PartPose.offsetAndRotation(6.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.136659280431156F));
        part0.addOrReplaceChild("pouch2", CubeListBuilder.create()
                .texOffs(21, 0).mirror(false).addBox(-1.5F, 0.0F, -2.0F, 3F, 4F, 2F),
                PartPose.offsetAndRotation(3.0F, 1.0F, -4.0F, 0.091106186954104F, 0.0F, 0.0F));
        part0.addOrReplaceChild("storage_lid", CubeListBuilder.create()
                .texOffs(0, 13).mirror(false).addBox(0.0F, -1.0F, -4.0F, 6F, 1F, 8F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part0.addOrReplaceChild("rope_top2", CubeListBuilder.create()
                .texOffs(0, 30).mirror(false).addBox(-7.0F, -1.0F, 0.0F, 7F, 1F, 0F),
                PartPose.offsetAndRotation(6.0F, 0.0F, -4.0F, 0.0F, -0.18203784098300857F, 0.0F));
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

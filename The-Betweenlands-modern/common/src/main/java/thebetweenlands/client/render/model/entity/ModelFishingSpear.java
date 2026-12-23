package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelFishingSpear<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelFishingSpear(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part1 = root.addOrReplaceChild("shaft", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-0.5F, -12.0F, -0.5F, 1F, 16F, 1F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part1.addOrReplaceChild("fin_left", CubeListBuilder.create()
                .texOffs(5, 17).mirror(false).addBox(0.7F, 0.0F, 0.0F, 4F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 0.0F, 0.7853981633974483F, 0.0F));
        part1.addOrReplaceChild("fin_right", CubeListBuilder.create()
                .texOffs(5, 22).mirror(false).addBox(-4.7F, 0.0F, 0.0F, 4F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 0.0F, -0.7853981633974483F, 0.0F));
        var part5 = part1.addOrReplaceChild("shaft_tail_1", CubeListBuilder.create()
                .texOffs(0, 18).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 5F, 1F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part6 = part5.addOrReplaceChild("shaft_tail_2", CubeListBuilder.create()
                .texOffs(0, 25).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part6.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(5, 22).mirror(false).addBox(0.0F, 0.0F, -2.5F, 0F, 4F, 5F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part1.addOrReplaceChild("tip_binding", CubeListBuilder.create()
                .texOffs(5, 0).mirror(false).addBox(-1.0F, -11.0F, -1.0F, 2F, 5F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("bone_tip", CubeListBuilder.create()
                .texOffs(5, 4).mirror(false).addBox(0.0F, -16.0F, -2.0F, 0F, 8F, 4F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("urchin_tip", CubeListBuilder.create()
                .texOffs(14, 4).mirror(false).addBox(0.0F, -16.0F, -2.0F, 0F, 8F, 4F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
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

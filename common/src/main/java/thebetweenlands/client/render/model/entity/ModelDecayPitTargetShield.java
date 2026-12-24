package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelDecayPitTargetShield<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelDecayPitTargetShield(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part1 = root.addOrReplaceChild("base_mid", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-3.0F, -1.5F, -3.0F, 6F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part3 = part1.addOrReplaceChild("lowerplate_mid", CubeListBuilder.create()
                .texOffs(17, 21).mirror(false).addBox(-3.0F, 0.0F, 0.0F, 6F, 7F, 2F),
                PartPose.offsetAndRotation(0.0F, 1.5F, -2.5F, 0.22759093446006054F, 0.0F, 0.0F));
        part3.addOrReplaceChild("lowerplate_left", CubeListBuilder.create()
                .texOffs(17, 31).mirror(false).addBox(0.0F, 0.0F, 0.0F, 4F, 5F, 2F),
                PartPose.offsetAndRotation(3.0F, 0.0F, 0.0F, 0.0F, -0.18203784098300857F, 0.0F));
        part3.addOrReplaceChild("lowerplate_right", CubeListBuilder.create()
                .texOffs(17, 39).mirror(false).addBox(-4.0F, 0.0F, 0.0F, 4F, 5F, 2F),
                PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.18203784098300857F, 0.0F));
        part1.addOrReplaceChild("base_right", CubeListBuilder.create()
                .texOffs(0, 14).mirror(false).addBox(-5.0F, -1.49F, 0.0F, 5F, 3F, 3F),
                PartPose.offsetAndRotation(-3.0F, 0.0F, -3.0F, 0.0F, 0.18203784098300857F, 0.0F));
        part1.addOrReplaceChild("base_left", CubeListBuilder.create()
                .texOffs(0, 7).mirror(false).addBox(0.0F, -1.49F, 0.0F, 5F, 3F, 3F),
                PartPose.offsetAndRotation(3.0F, 0.0F, -3.0F, 0.0F, -0.18203784098300857F, 0.0F));
        var part7 = part1.addOrReplaceChild("upperplate_mid", CubeListBuilder.create()
                .texOffs(0, 21).mirror(false).addBox(-3.0F, -7.0F, 0.0F, 6F, 7F, 2F),
                PartPose.offsetAndRotation(0.0F, -1.5F, -2.5F, -0.18203784098300857F, 0.0F, 0.0F));
        part7.addOrReplaceChild("upperplate_left", CubeListBuilder.create()
                .texOffs(0, 31).mirror(false).addBox(0.0F, -5.0F, 0.0F, 4F, 5F, 2F),
                PartPose.offsetAndRotation(3.0F, 0.0F, 0.0F, 0.0F, -0.18203784098300857F, 0.0F));
        part7.addOrReplaceChild("upperplate_right", CubeListBuilder.create()
                .texOffs(0, 39).mirror(false).addBox(-4.0F, -5.0F, 0.0F, 4F, 5F, 2F),
                PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.18203784098300857F, 0.0F));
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

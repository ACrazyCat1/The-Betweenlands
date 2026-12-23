package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelSpiritTreeFaceSmall1<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelSpiritTreeFaceSmall1(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part2 = root.addOrReplaceChild("head_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-5.0F, -4.0F, -2.0F, 10F, 8F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part0 = part2.addOrReplaceChild("nose1", CubeListBuilder.create()
                .texOffs(0, 18).mirror(false).addBox(-1.5F, -3.0F, -2.0F, 3F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 3.0F, -1.0F, 0.045553093477052F, 0.0F, 0.0F));
        var part6 = part0.addOrReplaceChild("nose2", CubeListBuilder.create()
                .texOffs(0, 24).mirror(false).addBox(-1.5F, -6.0F, 0.0F, 3F, 6F, 3F),
                PartPose.offsetAndRotation(0.0F, -3.0F, -2.0F, -0.18203784098300857F, 0.0F, 0.0F));
        var part7 = part6.addOrReplaceChild("brow_left", CubeListBuilder.create()
                .texOffs(25, 0).mirror(false).addBox(0.0F, -3.0F, 0.0F, 5F, 3F, 3F),
                PartPose.offsetAndRotation(1.5F, -3.0F, 0.02F, 0.0F, 0.0F, -0.091106186954104F));
        var part4 = part7.addOrReplaceChild("brow_leftpiece_1", CubeListBuilder.create()
                .texOffs(25, 7).mirror(false).addBox(0.0F, -3.0F, 0.0F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(5.0F, 0.0F, -0.02F, 0.0F, 0.0F, -0.6373942428283291F));
        part4.addOrReplaceChild("sidethingy_1", CubeListBuilder.create()
                .texOffs(25, 14).mirror(false).addBox(-3.0F, -3.0F, 0.0F, 3F, 3F, 6F),
                PartPose.offsetAndRotation(2.98F, 0.0F, 3.0F, 0.18203784098300857F, 0.0F, 0.0F));
        var part8 = part6.addOrReplaceChild("brow_right", CubeListBuilder.create()
                .texOffs(42, 0).mirror(false).addBox(-5.0F, -3.0F, 0.0F, 5F, 3F, 3F),
                PartPose.offsetAndRotation(-1.5F, -3.0F, 0.02F, 0.0F, 0.0F, 0.091106186954104F));
        var part9 = part8.addOrReplaceChild("brow_rightpiece_1", CubeListBuilder.create()
                .texOffs(42, 7).mirror(false).addBox(-3.0F, -3.0F, 0.0F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(-5.0F, 0.0F, -0.02F, 0.0F, 0.0F, 0.6373942428283291F));
        part9.addOrReplaceChild("sidethingy_2", CubeListBuilder.create()
                .texOffs(44, 14).mirror(false).addBox(0.0F, -3.0F, 0.0F, 3F, 3F, 6F),
                PartPose.offsetAndRotation(-2.98F, 0.0F, 3.0F, 0.18203784098300857F, 0.0F, 0.0F));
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

package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelSmolSludgeWorm<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelSmolSludgeWorm(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part3 = root.addOrReplaceChild("head1", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-2.5F, -2.5F, -2.5F, 5F, 5F, 5F),
                PartPose.offsetAndRotation(0.0F, 21.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part3.addOrReplaceChild("jaw_bottom_right", CubeListBuilder.create()
                .texOffs(11, 18).mirror(false).addBox(-0.5F, 0.0F, -3.5F, 1F, 2F, 4F),
                PartPose.offsetAndRotation(-1.5F, 1.0F, -2.5F, 0.136659280431156F, 0.0F, 0.7740535232594852F));
        part3.addOrReplaceChild("mouth_left", CubeListBuilder.create()
                .texOffs(0, 11).mirror(false).addBox(-2.0F, -1.5F, -2.0F, 2F, 3F, 3F),
                PartPose.offsetAndRotation(2.0F, -0.5F, -2.5F, 0.0F, -0.36425021489121656F, -0.22759093446006054F));
        part3.addOrReplaceChild("jaw_bottom_left", CubeListBuilder.create()
                .texOffs(0, 18).mirror(false).addBox(-0.5F, 0.0F, -3.5F, 1F, 2F, 4F),
                PartPose.offsetAndRotation(1.5F, 1.0F, -2.5F, 0.136659280431156F, 0.0F, -0.7740535232594852F));
        part3.addOrReplaceChild("mouth_bottom", CubeListBuilder.create()
                .texOffs(13, 11).mirror(false).addBox(0.0F, -1.5F, -2.0F, 2F, 3F, 3F),
                PartPose.offsetAndRotation(-2.0F, -0.5F, -2.5F, 0.0F, 0.36425021489121656F, 0.22759093446006054F));
        root.addOrReplaceChild("body1", CubeListBuilder.create()
                .texOffs(0, 15).mirror(false).addBox(-2.5F, -2.5F, -2.5F, 5F, 5F, 5F),
                PartPose.offsetAndRotation(0.0F, 21.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part7 = root.addOrReplaceChild("butt", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-2.0F, -1.5F, -1.5F, 4F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, 21.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part8 = part7.addOrReplaceChild("pincer_thingy_i_guess_a", CubeListBuilder.create()
                .texOffs(0, 9).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, -0.2F, 2.5F, -0.22759093446006054F, 0.0F, 0.0F));
        part8.addOrReplaceChild("pincer_thingy_i_guess_b", CubeListBuilder.create()
                .texOffs(7, 9).mirror(false).addBox(-0.5F, -2.0F, 0.0F, 1F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 2.0F, 0.18203784098300857F, 0.0F, 0.0F));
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

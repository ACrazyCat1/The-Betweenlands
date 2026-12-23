package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelGreeblingCorpse<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelGreeblingCorpse(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part9 = root.addOrReplaceChild("body_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-2.0F, 0.0F, -3.0F, 3F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 23.5F, -2.0F, -1.4114477660878142F, 0.5462880558742251F, -0.045553093477052F));
        var part1 = part9.addOrReplaceChild("body1", CubeListBuilder.create()
                .texOffs(0, 8).mirror(false).addBox(-2.5F, -3.0F, -3.5F, 5F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.18203784098300857F, 0.0F, -0.18203784098300857F));
        var part3 = part1.addOrReplaceChild("arm_right1", CubeListBuilder.create()
                .texOffs(19, 10).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(-2.0F, -2.5F, -2.0F, 0.5918411493512771F, 0.091106186954104F, 0.8651597102135892F));
        part3.addOrReplaceChild("arm_right2", CubeListBuilder.create()
                .texOffs(24, 10).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.51F, 3.5F, 0.5F, -0.6829473363053812F, 0.0F, 0.0F));
        var part5 = part1.addOrReplaceChild("head1", CubeListBuilder.create()
                .texOffs(0, 17).mirror(false).addBox(-2.0F, -4.0F, -4.0F, 4F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, -2.5F, -1.0F, -0.36425021489121656F, 0.6373942428283291F, 0.22759093446006054F));
        part5.addOrReplaceChild("ear_left", CubeListBuilder.create()
                .texOffs(17, 22).mirror(false).addBox(-1.0F, -0.5F, 0.0F, 5F, 3F, 0F),
                PartPose.offsetAndRotation(1.0F, -3.5F, -1.0F, -0.091106186954104F, -0.5462880558742251F, -0.5009094953223726F));
        part5.addOrReplaceChild("nose", CubeListBuilder.create()
                .texOffs(17, 18).mirror(false).addBox(-0.5F, -2.0F, -1.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, -1.0F, -4.0F, -0.22759093446006054F, 0.0F, 0.0F));
        var part7 = part5.addOrReplaceChild("head2", CubeListBuilder.create()
                .texOffs(0, 25).mirror(false).addBox(-2.0F, -1.0F, -2.0F, 4F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part7.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(0, 29).mirror(false).addBox(-3.0F, 0.0F, -2.0F, 3F, 1F, 2F),
                PartPose.offsetAndRotation(1.5F, -1.0F, -2.0F, 0.6829473363053812F, 0.136659280431156F, 0.0F));
        part5.addOrReplaceChild("ear_right", CubeListBuilder.create()
                .texOffs(17, 26).mirror(false).addBox(-4.0F, -0.5F, 0.0F, 5F, 3F, 0F),
                PartPose.offsetAndRotation(-1.0F, -3.5F, -1.0F, -0.27314402793711257F, -0.6829473363053812F, 0.7740535232594852F));
        part9.addOrReplaceChild("ribcage", CubeListBuilder.create()
                .texOffs(17, 0).mirror(false).addBox(0.0F, 0.0F, -3.0F, 1F, 4F, 3F),
                PartPose.offsetAndRotation(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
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

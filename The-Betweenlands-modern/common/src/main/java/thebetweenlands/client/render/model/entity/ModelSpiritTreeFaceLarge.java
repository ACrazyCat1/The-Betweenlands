package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelSpiritTreeFaceLarge<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelSpiritTreeFaceLarge(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part14 = root.addOrReplaceChild("headbase", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-9.0F, -8.0F, -3.0F, 18F, 12F, 3F),
                PartPose.offsetAndRotation(0.0F, 8.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part14.addOrReplaceChild("cheekthingy_right", CubeListBuilder.create()
                .texOffs(9, 55).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 2F, 10F, 2F),
                PartPose.offsetAndRotation(-3.0F, 4.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        var part16 = part14.addOrReplaceChild("nose1", CubeListBuilder.create()
                .texOffs(0, 28).mirror(false).addBox(-3.0F, -5.0F, -2.0F, 6F, 5F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, -3.0F, 0.045553093477052F, 0.0F, 0.0F));
        var part11 = part16.addOrReplaceChild("nose2", CubeListBuilder.create()
                .texOffs(0, 37).mirror(false).addBox(-3.0F, -10.0F, 0.0F, 6F, 10F, 5F),
                PartPose.offsetAndRotation(0.0F, -5.0F, -2.0F, -0.18203784098300857F, 0.0F, 0.0F));
        part11.addOrReplaceChild("browpiece_mid", CubeListBuilder.create()
                .texOffs(43, 45).mirror(false).addBox(-4.0F, -5.0F, -2.0F, 8F, 5F, 4F),
                PartPose.offsetAndRotation(0.0F, -10.0F, 2.0F, 0.0F, 0.0F, 0.0F));
        var part10 = part11.addOrReplaceChild("brow_right", CubeListBuilder.create()
                .texOffs(78, 0).mirror(false).addBox(-12.0F, -5.0F, 0.0F, 12F, 5F, 5F),
                PartPose.offsetAndRotation(-3.0F, -5.0F, 0.02F, 0.0F, 0.0F, 0.22759093446006054F));
        var part8 = part10.addOrReplaceChild("brow_rightpiece_a", CubeListBuilder.create()
                .texOffs(78, 11).mirror(false).addBox(-6.0F, -5.0F, 0.0F, 6F, 5F, 5F),
                PartPose.offsetAndRotation(-12.0F, 0.0F, -0.02F, 0.0F, 0.0F, 0.5918411493512771F));
        part8.addOrReplaceChild("sidepiece_right_1", CubeListBuilder.create()
                .texOffs(82, 55).mirror(false).addBox(0.0F, -4.0F, 0.0F, 4F, 4F, 15F),
                PartPose.offsetAndRotation(-5.98F, 0.0F, 5.0F, 0.27314402793711257F, 0.0F, 0.0F));
        var part15 = part10.addOrReplaceChild("brow_rightpiece_b", CubeListBuilder.create()
                .texOffs(78, 22).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 5F, 5F, 5F),
                PartPose.offsetAndRotation(-11.0F, 0.0F, 0.0F, 0.36425021489121656F, 0.0F, 0.0F));
        var part9 = part15.addOrReplaceChild("brow_rightpiece_c", CubeListBuilder.create()
                .texOffs(78, 33).mirror(false).addBox(-5.0F, 0.0F, 0.0F, 5F, 6F, 5F),
                PartPose.offsetAndRotation(4.0F, 5.0F, -0.02F, 0.0F, 0.0F, 0.22759093446006054F));
        part9.addOrReplaceChild("sidepiece_right_2", CubeListBuilder.create()
                .texOffs(82, 75).mirror(false).addBox(0.0F, -4.0F, 0.0F, 4F, 4F, 5F),
                PartPose.offsetAndRotation(-5.0F, 5.98F, 5.0F, 0.0F, 0.31869712141416456F, 0.0F));
        part10.addOrReplaceChild("browpiece_right", CubeListBuilder.create()
                .texOffs(85, 45).mirror(false).addBox(-4.0F, -4.0F, -2.0F, 4F, 4F, 4F),
                PartPose.offsetAndRotation(-4.0F, -5.0F, 2.02F, 0.0F, 0.0F, -0.4553564018453205F));
        var part13 = part11.addOrReplaceChild("brow_left", CubeListBuilder.create()
                .texOffs(43, 0).mirror(false).addBox(0.0F, -5.0F, 0.0F, 12F, 5F, 5F),
                PartPose.offsetAndRotation(3.0F, -5.0F, 0.02F, 0.0F, 0.0F, -0.22759093446006054F));
        var part1 = part13.addOrReplaceChild("brow_leftpiece_b", CubeListBuilder.create()
                .texOffs(43, 22).mirror(false).addBox(-4.0F, 0.0F, 0.0F, 5F, 5F, 5F),
                PartPose.offsetAndRotation(11.0F, 0.0F, 0.0F, 0.36425021489121656F, 0.0F, 0.0F));
        var part7 = part1.addOrReplaceChild("brow_leftpiece_c", CubeListBuilder.create()
                .texOffs(43, 33).mirror(false).addBox(0.0F, 0.0F, 0.0F, 5F, 6F, 5F),
                PartPose.offsetAndRotation(-4.0F, 5.0F, -0.02F, 0.0F, 0.0F, -0.22759093446006054F));
        part7.addOrReplaceChild("sidepiece_left2", CubeListBuilder.create()
                .texOffs(43, 75).mirror(false).addBox(-4.0F, -4.0F, 0.0F, 4F, 4F, 5F),
                PartPose.offsetAndRotation(5.0F, 5.98F, 5.0F, 0.0F, -0.31869712141416456F, 0.0F));
        var part3 = part13.addOrReplaceChild("brow_leftpiece_a", CubeListBuilder.create()
                .texOffs(43, 11).mirror(false).addBox(0.0F, -5.0F, 0.0F, 6F, 5F, 5F),
                PartPose.offsetAndRotation(12.0F, 0.0F, -0.02F, 0.0F, 0.0F, -0.5918411493512771F));
        part3.addOrReplaceChild("sidepiece_left1", CubeListBuilder.create()
                .texOffs(43, 55).mirror(false).addBox(-4.0F, -4.0F, 0.0F, 4F, 4F, 15F),
                PartPose.offsetAndRotation(5.98F, 0.0F, 5.0F, 0.27314402793711257F, 0.0F, 0.0F));
        part13.addOrReplaceChild("browpiece_left", CubeListBuilder.create()
                .texOffs(68, 45).mirror(false).addBox(0.0F, -4.0F, -2.0F, 4F, 4F, 4F),
                PartPose.offsetAndRotation(4.0F, -5.0F, 2.02F, 0.0F, 0.0F, 0.4553564018453205F));
        part14.addOrReplaceChild("cheekthingy_rightupper", CubeListBuilder.create()
                .texOffs(9, 68).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 1F, 2F, 2F),
                PartPose.offsetAndRotation(-9.0F, -3.0F, -3.0F, 0.0F, 0.091106186954104F, 0.0F));
        part14.addOrReplaceChild("cheekthingy_left", CubeListBuilder.create()
                .texOffs(0, 55).mirror(false).addBox(0.0F, 0.0F, 0.0F, 2F, 10F, 2F),
                PartPose.offsetAndRotation(3.0F, 4.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        part14.addOrReplaceChild("cheekthingy_leftupper", CubeListBuilder.create()
                .texOffs(0, 68).mirror(false).addBox(0.0F, 0.0F, 0.0F, 1F, 2F, 2F),
                PartPose.offsetAndRotation(9.0F, -3.0F, -3.0F, 0.0F, -0.091106186954104F, 0.0F));
        part14.addOrReplaceChild("head_lower", CubeListBuilder.create()
                .texOffs(0, 16).mirror(false).addBox(-7.0F, 0.0F, 0.0F, 14F, 8F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, -3.0F, 0.091106186954104F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}
